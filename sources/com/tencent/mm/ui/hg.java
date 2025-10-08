package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.R;
import java.io.IOException;
import wq4.vu4;

/* loaded from: classes9.dex */
public class hg extends com.tencent.mm.ui.tools.jb implements com.tencent.mm.modelbase.u0 {

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f195710x = {2, 1, 10, 20};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f195711y = {2, 1, 10};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f195712z = {2, 1, 10};

    /* renamed from: q, reason: collision with root package name */
    public final LayoutInflater f195713q;

    /* renamed from: r, reason: collision with root package name */
    public cg f195714r;

    /* renamed from: s, reason: collision with root package name */
    public SparseArray f195715s;

    /* renamed from: t, reason: collision with root package name */
    public final Context f195716t;

    /* renamed from: u, reason: collision with root package name */
    public final MainTabUI f195717u;

    /* renamed from: v, reason: collision with root package name */
    public final wf f195718v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f195719w;

    public hg(AppCompatActivity appCompatActivity, MainTabUI mainTabUI) {
        super(appCompatActivity);
        this.f195718v = null;
        this.f195716t = appCompatActivity;
        this.f195717u = mainTabUI;
        this.f195713q = LayoutInflater.from(appCompatActivity);
        this.f197191n = false;
        this.f197192o = R.style.f49678fi;
        if (wf.f197841h == null) {
            wf.f197841h = new wf();
        }
        this.f195718v = wf.f197841h;
    }

    public static fg f(int i16) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (i16 == 22) {
            ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        } else if (i16 != 24) {
            if (i16 == 2147483646) {
                return new fg(2147483646, "TIT", "", R.raw.ofm_card_icon, 0);
            }
            switch (i16) {
                case 1:
                    return HomeUI.Z.booleanValue() ? new fg(1, context.getString(R.string.gum), "", R.raw.ofm_add_green_icon, R.color.aaq) : new fg(1, context.getString(R.string.gum), "", R.raw.ofm_add_icon, 0);
                case 2:
                    return HomeUI.f185149a0.booleanValue() ? new fg(2, context.getString(R.string.guq), "", R.raw.ofm_group_chat_green_icon, R.color.aaq) : new fg(2, context.getString(R.string.guq), "", R.raw.ofm_group_chat_icon, 0);
                case 3:
                    return new fg(3, context.getString(R.string.gus), "", R.raw.camera, 0);
                case 4:
                    return 1 == com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("VOIPCallType"), 0) ? new fg(4, context.getString(R.string.guv), "", R.raw.ofm_video_icon, 0) : new fg(4, context.getString(R.string.gun), "", R.raw.ofm_audio_icon, 0);
                case 5:
                    return new fg(5, context.getString(R.string.itn), "", R.raw.ofm_pic_icon, 0);
                case 6:
                    return new fg(6, context.getString(R.string.iss), "", R.raw.ofm_favourite_icon, 0);
                case 7:
                    return new fg(7, context.getString(R.string.isu), "", R.raw.ofm_card_icon, 0);
                case 8:
                    return new fg(8, context.getString(R.string.byb), "", R.raw.ofm_emostore_icon, 0);
                case 9:
                    return new fg(9, context.getString(R.string.its), "", R.raw.ofm_myqrcode_icon, 0);
                case 10:
                    return new fg(10, context.getString(R.string.cfs), "", R.raw.ofm_qrcode_icon, 0);
                case 11:
                    return new fg(11, context.getString(R.string.j_b), "", R.raw.ofm_moment_icon, 0);
                case 12:
                    return new fg(12, context.getString(R.string.fow), "", R.raw.ofm_gamecenter_icon, 0);
                case 13:
                    return new fg(13, context.getString(R.string.j39), "", R.raw.ofm_shake_icon, 0);
                case 14:
                    return new fg(14, context.getString(R.string.h6j), "", R.raw.ofm_nearby_icon, 0);
                default:
                    switch (i16) {
                        case 16:
                            return new fg(16, context.getString(R.string.ior), "", R.raw.ofm_webwechat_icon, 0);
                        case 17:
                            return new fg(17, context.getString(R.string.gt9), "", R.raw.ofm_groupmessage_icon, 0);
                        case 18:
                            return new fg(18, context.getString(R.string.cfu), "", R.raw.ofm_radar_icon, 0);
                        case 19:
                            return new fg(19, context.getString(R.string.cfx), "", R.raw.actionbar_facefriend_icon, 0);
                        case 20:
                            if (((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue() <= 1) {
                                return new fg(20, context.getString(R.string.f45899fv), "", R.raw.receipt_payment_icon, 0, "plus_receiveorpay");
                            }
                        default:
                            return null;
                    }
            }
        } else if (((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue() == 8) {
            return new fg(24, context.getString(R.string.hkz), "", R.raw.receipt_payment_icon, 0);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.tools.jb
    public BaseAdapter b() {
        if (this.f195714r == null) {
            this.f195714r = new cg(this, null);
        }
        return this.f195714r;
    }

    @Override // com.tencent.mm.ui.tools.jb
    public boolean d() throws Resources.NotFoundException {
        boolean z16;
        wf wfVar = this.f195718v;
        int i16 = 0;
        wfVar.a(false);
        SparseArray sparseArray = wfVar.f197846e;
        if (sparseArray.size() != 0) {
            this.f195715s = sparseArray;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "dyna plus config is null, we use default one", null);
            SparseArray sparseArray2 = this.f195715s;
            if (sparseArray2 != null) {
                sparseArray2.clear();
            } else {
                this.f195715s = new SparseArray();
            }
            int i17 = 0;
            for (int i18 : com.tencent.mm.sdk.platformtools.i9.HomeMoreFeedback.h() ? f195712z : com.tencent.mm.sdk.platformtools.x8.P0(this.f195716t) ? f195711y : f195710x) {
                fg fgVarF = f(i18);
                eg egVar = new eg(fgVarF);
                if (fgVarF != null) {
                    this.f195715s.put(i17, egVar);
                }
                i17++;
            }
        }
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_open_pay_entry_default_logic, false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "clicfg_android_open_pay_entry_default_logic is false", null);
        } else if (this.f195715s == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "menuDataMap is null", null);
        } else if (nt0.b2.X()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "wechat user, ignore", null);
        } else {
            int iIntValue = ((Integer) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
            if (iIntValue > 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "walletRegion is " + iIntValue + ", not chain mainland wallet, ignore", null);
            } else {
                int i19 = 0;
                while (true) {
                    if (i19 >= this.f195715s.size()) {
                        z16 = false;
                        break;
                    }
                    fg fgVar = ((eg) this.f195715s.get(i19)).f195442b;
                    if (fgVar != null && fgVar.f195489c == 20) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "has offline pay entry in menuDataMap", null);
                        z16 = true;
                        break;
                    }
                    i19++;
                }
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "offline pay entry not in menuDataMap, manual add it", null);
                    ql3.f.INSTANCE.kvStat(34167, "1");
                    fg fgVarF2 = f(20);
                    eg egVar2 = new eg(fgVarF2);
                    if (fgVarF2 != null) {
                        SparseArray sparseArray3 = this.f195715s;
                        sparseArray3.put(sparseArray3.size(), egVar2);
                    }
                }
            }
        }
        try {
            if (((Boolean) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_SUBMENU_SHOW_TIT_BOOLEAN, Boolean.FALSE)).booleanValue()) {
                while (i16 < this.f195715s.size() && ((eg) this.f195715s.get(i16)).f195442b.f195489c != 2147483646) {
                    i16++;
                }
                if (i16 == this.f195715s.size()) {
                    fg fgVarF3 = f(2147483646);
                    eg egVar3 = new eg(fgVarF3);
                    if (fgVarF3 != null) {
                        SparseArray sparseArray4 = this.f195715s;
                        sparseArray4.put(sparseArray4.size(), egVar3);
                    }
                }
            }
        } catch (Exception unused) {
        }
        cg cgVar = this.f195714r;
        if (cgVar != null) {
            cgVar.notifyDataSetChanged();
        }
        super.d();
        return true;
    }

    public final void e(boolean z16) {
        qb0.b0 b0Var = (qb0.b0) bv4.n0.c(qb0.b0.class);
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        ((pb0.a3) b0Var).getClass();
        rg0.j1.n().f345592b.g(new fg4.b(iIntValue));
        this.f195719w = z16;
    }

    public final boolean g() {
        String strM0 = com.tencent.mm.sdk.platformtools.x8.m0(this.f195716t);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strM0) || !strM0.equals("LauncherUI")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "LauncherUI is not on ActivityTask Top\uff1a%s", strM0);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "LauncherUI is on ActivityTask Top ", null);
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x00b4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0799  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onItemClick(android.widget.AdapterView r18, android.view.View r19, int r20, long r21) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.hg.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "on Scene End\uff1aerrType %s , errCode\uff1a%s\uff0cerrMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var.getType() == 2540) {
            Context context = this.f195716t;
            if (i16 == 0 && i17 == 0) {
                vu4 vu4Var = (vu4) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                if (vu4Var.f412861d == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "NetScenePayIBGQuickGetOverseaWallet on SceneEnd ok\uff0cpay_wallet_wxapp_h5_url\uff1a%s, cache_time\uff1a%s", vu4Var.f412863f, Integer.valueOf(vu4Var.f412864g));
                    if (!this.f195719w && g() && !com.tencent.mm.sdk.platformtools.x8.K0(vu4Var.f412863f)) {
                        if (vu4Var.f412863f.equals("wxpay://bizmall/hk_offlinepay")) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "goto native hk offlinepay", null);
                            ((mq4.p) bv4.n0.c(mq4.p.class)).startHKOfflinePrePay(context, 2);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "on Scene End jump h5 ", null);
                            qb0.g0.Ic(context, vu4Var.f412863f, false);
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    vu4Var.f412865h = jCurrentTimeMillis;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "on Scene End currentTime \uff1a%s ", Long.valueOf(jCurrentTimeMillis));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "OfflineH5 setConfig", null);
                    try {
                        str2 = new String(vu4Var.toByteArray(), KindaConfigCacheStg.SAVE_CHARSET);
                        try {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "OfflineH5 setConfig success", null);
                        } catch (IOException e16) {
                            e = e16;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PlusSubMenuHelper", "save config exp, " + e.getLocalizedMessage(), null);
                            qb0.b0 b0Var = (qb0.b0) bv4.n0.c(qb0.b0.class);
                            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WX_PAY_HK_WALLET_ADD_CONFIG_STRING_SYNC;
                            ((pb0.a3) b0Var).getClass();
                            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2Var, str2);
                            ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
                            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().g(true);
                            rg0.j1.d().s(2540, this);
                        }
                    } catch (IOException e17) {
                        e = e17;
                        str2 = " ";
                    }
                    qb0.b0 b0Var2 = (qb0.b0) bv4.n0.c(qb0.b0.class);
                    com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_WX_PAY_HK_WALLET_ADD_CONFIG_STRING_SYNC;
                    ((pb0.a3) b0Var2).getClass();
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2Var2, str2);
                    ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().g(true);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "NetScenePayIBGQuickGetOverseaWallet on SceneEnd failed show dialog ", null);
                    if (!this.f195719w && g()) {
                        tw4.e1.D(context, vu4Var.f412862e, "", context.getString(R.string.l_e), false, new ag(this));
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusSubMenuHelper", "NetScenePayIBGQuickGetOverseaWallet on SceneEnd faile show error dialog ", null);
                if (!this.f195719w && g()) {
                    tw4.e1.D(context, str, "", context.getString(R.string.l_e), false, new bg(this));
                }
            }
            rg0.j1.d().s(2540, this);
        }
    }
}
