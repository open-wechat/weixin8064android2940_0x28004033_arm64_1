package bg4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.io.IOException;
import tw4.e1;
import w95.b0;
import wq4.un4;
import wq4.wn4;

/* loaded from: classes10.dex */
public class j extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f15718c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f15718c = rVar;
    }

    @Override // w95.g
    public void b(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.OpenECardProcess", "reqCode: %s, resCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        Bundle bundle = new Bundle();
        bundle.putInt("key_process_result_code", 0);
        this.f15718c.f(this.f390010a, bundle);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        int iIntValue = ((Integer) objArr[0]).intValue();
        r rVar = this.f15718c;
        b0 b0Var = this.f390011b;
        if (iIntValue == 1) {
            m2.j("MicroMsg.OpenECardProcess", "onNext do ecard auth", null);
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            String str = (String) objArr[2];
            b0Var.c(1958);
            b0Var.a(new ag4.i(r.F(rVar), null, iIntValue2, str), true);
        } else {
            m2.j("MicroMsg.OpenECardProcess", "onNext do ecard open", null);
            int iIntValue3 = ((Integer) objArr[1]).intValue();
            b0Var.c(Exif.PARSE_EXIF_ERROR_CORRUPT);
            b0Var.a(new ag4.h(r.F(rVar), rVar.H(), iIntValue3), true);
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = n1Var instanceof ag4.i;
        b0 b0Var = this.f390011b;
        r rVar = this.f15718c;
        MMActivity mMActivity = this.f390010a;
        if (z16) {
            b0Var.i(1958);
            ag4.i iVar = (ag4.i) n1Var;
            if (i16 == 0 && i17 == 0) {
                un4 un4Var = iVar.f3197f;
                if (un4Var.f411795d == 0) {
                    Bundle bundle = new Bundle();
                    m2.j("MicroMsg.OpenECardProcess", "req_serial: %s", iVar.f3197f.f411798g);
                    rVar.f200444c.putString("key_req_serial", iVar.f3197f.f411798g);
                    m2.j("MicroMsg.OpenECardProcess", "authScene.token: %s, is_token_invalid: %s, is_reuse_existing_ecard: %s", null, Boolean.valueOf(iVar.f3197f.f411800i), Boolean.valueOf(iVar.f3197f.f411801m));
                    if (!x8.K0(null)) {
                        bundle.putBoolean("key_is_token_invalid", iVar.f3197f.f411800i);
                    }
                    if (iVar.f3197f.f411801m) {
                        bundle.putBoolean("key_is_reuse_existing_ecard", true);
                    }
                    bundle.putInt("key_ecard_proxy_action", 1);
                    rVar.o(mMActivity, 0, bundle);
                } else if (!ag4.f.c((WalletBaseUI) mMActivity, un4Var.f411799h)) {
                    int i18 = iVar.f3198g;
                    String str2 = iVar.f3199h;
                    un4 un4Var2 = iVar.f3197f;
                    if (!ag4.f.b((WalletBaseUI) mMActivity, iVar, i18, str2, un4Var2.f411795d, un4Var2.f411796e)) {
                        e1.F(mMActivity, ag4.f.a(mMActivity, iVar.f3197f.f411796e, iVar.f3199h, str), "", false, new f(this));
                    }
                }
            } else {
                m2.s("MicroMsg.OpenECardProcess", "net error: %s", iVar);
                e1.F(mMActivity, ag4.f.a(mMActivity, str), "", false, new g(this));
            }
            return true;
        }
        if (!(n1Var instanceof ag4.h)) {
            return false;
        }
        b0Var.i(Exif.PARSE_EXIF_ERROR_CORRUPT);
        ag4.h hVar = (ag4.h) n1Var;
        if (i16 == 0 && i17 == 0) {
            wn4 wn4Var = hVar.f3189f;
            if (wn4Var.f413563d == 0) {
                rVar.f200444c.putInt("key_select_card_action", 1);
                rVar.f200444c.putString("key_bind_card_no", hVar.f3190g);
                rVar.f200444c.putString("key_bind_mobile_no", hVar.f3191h);
                rVar.f200444c.putString("key_bind_bank_type", hVar.f3192i);
                Bundle bundle2 = new Bundle();
                if (hVar.f3189f.f413569m != null) {
                    m2.j("MicroMsg.OpenECardProcess", "no need verify sms", null);
                    bundle2.putBoolean("key_need_verify_sms", false);
                    try {
                        rVar.f200444c.putByteArray("key_open_card_finish_title", hVar.f3189f.f413569m.toByteArray());
                    } catch (IOException e16) {
                        m2.n("MicroMsg.OpenECardProcess", e16, "", new Object[0]);
                    }
                } else {
                    m2.j("MicroMsg.OpenECardProcess", "need verfiy sms", null);
                    bundle2.putBoolean("key_need_verify_sms", true);
                    bundle2.putString("key_open_card_bind_token", hVar.f3189f.f413566g);
                    bundle2.putString("key_open_card_verify_msg_desc", hVar.f3189f.f413567h);
                }
                bundle2.putInt("key_ecard_proxy_action", 2);
                rVar.o(mMActivity, 0, bundle2);
            } else if (!ag4.f.c((WalletBaseUI) mMActivity, wn4Var.f413568i)) {
                int i19 = hVar.f3193m;
                String str3 = hVar.f3194n;
                wn4 wn4Var2 = hVar.f3189f;
                if (!ag4.f.b((WalletBaseUI) mMActivity, hVar, i19, str3, wn4Var2.f413563d, wn4Var2.f413564e)) {
                    e1.F(mMActivity, ag4.f.a(mMActivity, hVar.f3189f.f413564e, hVar.f3194n, str), "", false, new h(this));
                }
            }
        } else {
            m2.s("MicroMsg.OpenECardProcess", "net error: %s", hVar);
            e1.F(mMActivity, ag4.f.a(mMActivity, str), "", false, new i(this));
        }
        return true;
    }
}
