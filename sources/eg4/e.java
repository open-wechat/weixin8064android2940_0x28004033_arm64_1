package eg4;

import android.app.Dialog;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import qb0.y;
import rg0.j1;
import tw4.e1;
import wq4.vu4;

/* loaded from: classes9.dex */
public class e implements u0, y {

    /* renamed from: d, reason: collision with root package name */
    public Context f221197d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f221198e = false;

    /* renamed from: f, reason: collision with root package name */
    public Dialog f221199f = null;

    /* renamed from: g, reason: collision with root package name */
    public n1 f221200g;

    public final void a(boolean z16) {
        if (!z16 && this.f221199f == null) {
            Context context = this.f221197d;
            this.f221199f = e1.N(context, null, 3, R.style.f49779i6, context.getString(R.string.ggc), true, true, new b(this));
        }
        j1.i();
        this.f221200g = new fg4.b(((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue());
        j1.d().g(this.f221200g);
        this.f221198e = z16;
    }

    public void b(Context context) {
        this.f221197d = context;
        this.f221199f = null;
        this.f221198e = false;
        this.f221200g = null;
        j1.d().a(2540, this);
        vu4 vu4Var = new vu4();
        String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().i(y2.USERINFO_WX_PAY_HK_WALLET_ADD_CONFIG_STRING_SYNC, null);
        if (x8.K0(str)) {
            m2.j("MicroMsg.HKOfflineLogic", "OfflineH5 get PayIBGQuickGetOverseaWalletConfig failed", null);
        } else {
            try {
                vu4Var.parseFrom(str.getBytes(StandardCharsets.ISO_8859_1));
            } catch (Exception e16) {
                m2.e("MicroMsg.HKOfflineLogic", "OfflineH5 parse PayIBGQuickGetOverseaWalletConfig fail, " + e16.getLocalizedMessage(), null);
            }
        }
        if (x8.K0(vu4Var.f412863f)) {
            m2.j("MicroMsg.HKOfflineLogic", "hk OfflineH5 has no cache", null);
            a(false);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j16 = jCurrentTimeMillis - vu4Var.f412865h;
        m2.j("MicroMsg.HKOfflineLogic", "hk currentTime \uff1a%s ,lastTime\uff1a%s,internalTime \uff1a%s", Long.valueOf(jCurrentTimeMillis), Long.valueOf(vu4Var.f412865h), Long.valueOf(j16));
        if (j16 <= 0 || j16 >= vu4Var.f412864g) {
            m2.j("MicroMsg.HKOfflineLogic", "hk OfflineH5 is expired", null);
            a(false);
            return;
        }
        m2.j("MicroMsg.HKOfflineLogic", "hk OfflineH5 dont expired\uff0curl\uff1a%s", vu4Var.f412863f);
        if (!x8.K0(vu4Var.f412863f)) {
            if (vu4Var.f412863f.equals("wxpay://bizmall/hk_offlinepay")) {
                m2.j("MicroMsg.HKOfflineLogic", "goto native hk offlinepay", null);
                ((mq4.p) n0.c(mq4.p.class)).startHKOfflinePrePay(this.f221197d, 2);
            } else {
                r1.a0(this.f221197d, vu4Var.f412863f, false);
            }
        }
        a(true);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String str2;
        m2.j("MicroMsg.HKOfflineLogic", "on Scene End\uff1aerrType %s , errCode\uff1a%s\uff0cerrMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        Dialog dialog = this.f221199f;
        if (dialog != null && dialog.isShowing()) {
            this.f221199f.dismiss();
            this.f221199f = null;
        }
        if ((n1Var instanceof fg4.b) && n1Var.equals(this.f221200g)) {
            if (i16 == 0 && i17 == 0) {
                vu4 vu4Var = ((fg4.b) n1Var).f229216f;
                if (vu4Var == null) {
                    vu4Var = new vu4();
                }
                if (vu4Var.f412861d == 0) {
                    m2.j("MicroMsg.HKOfflineLogic", "NetScenePayIBGQuickGetOverseaWallet on SceneEnd ok\uff0cpay_wallet_wxapp_h5_url\uff1a%s, cache_time\uff1a%s", vu4Var.f412863f, Integer.valueOf(vu4Var.f412864g));
                    if (!this.f221198e && !x8.K0(vu4Var.f412863f)) {
                        if (vu4Var.f412863f.equals("wxpay://bizmall/hk_offlinepay")) {
                            m2.j("MicroMsg.HKOfflineLogic", "goto native hk offlinepay", null);
                            ((mq4.p) n0.c(mq4.p.class)).startHKOfflinePrePay(this.f221197d, 2);
                        } else {
                            m2.j("MicroMsg.HKOfflineLogic", "on Scene End jump h5 ", null);
                            r1.a0(this.f221197d, vu4Var.f412863f, false);
                        }
                    }
                    vu4Var.f412865h = System.currentTimeMillis() / 1000;
                    try {
                        str2 = new String(vu4Var.toByteArray(), StandardCharsets.ISO_8859_1);
                    } catch (IOException e16) {
                        m2.e("MicroMsg.HKOfflineLogic", "save config exp, " + e16.getLocalizedMessage(), null);
                        str2 = " ";
                    }
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).aa().j(y2.USERINFO_WX_PAY_HK_WALLET_ADD_CONFIG_STRING_SYNC, str2);
                } else {
                    m2.j("MicroMsg.HKOfflineLogic", "NetScenePayIBGQuickGetOverseaWallet on SceneEnd failed show dialog ", null);
                    if (!this.f221198e) {
                        String strM0 = x8.m0(this.f221197d);
                        if (!x8.K0(strM0) && strM0.equals("LauncherUI")) {
                            Context context = this.f221197d;
                            e1.D(context, vu4Var.f412862e, "", context.getString(R.string.l_e), false, new c(this));
                        }
                    }
                }
            } else {
                m2.j("MicroMsg.HKOfflineLogic", "NetScenePayIBGQuickGetOverseaWallet on SceneEnd faile show error dialog ", null);
                if (!this.f221198e) {
                    String strM02 = x8.m0(this.f221197d);
                    if (!x8.K0(strM02) && strM02.equals("LauncherUI")) {
                        Context context2 = this.f221197d;
                        e1.D(context2, str, "", context2.getString(R.string.l_e), false, new d(this));
                    }
                }
            }
        }
        j1.d().s(2540, this);
        this.f221200g = null;
    }
}
