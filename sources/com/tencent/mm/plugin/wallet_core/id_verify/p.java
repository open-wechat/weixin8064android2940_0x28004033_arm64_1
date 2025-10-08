package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RequestFaceVerifyForPayEvent;
import com.tencent.mm.plugin.wallet_core.model.BindCardOrder;
import com.tencent.mm.ui.MMActivity;
import dl.kr;

/* loaded from: classes10.dex */
public class p extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f169436c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a aVar, MMActivity mMActivity, w95.b0 b0Var) {
        super(mMActivity, b0Var);
        this.f169436c = aVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        return this.f390010a.getString(R.string.l0h);
    }

    @Override // w95.g
    public void b(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "onActivityResult: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1 || i17 != -1 || intent == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString("token");
        a aVar = this.f169436c;
        aVar.f200444c.putString("realname_verify_process_face_token", string);
        aVar.o(this.f390010a, 0, aVar.f200444c);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        a aVar = this.f169436c;
        aVar.a("WalletVerifyCodeUI onNext", objArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "onNext, do bind verify!", null);
        rf4.z0 z0Var = (rf4.z0) objArr[1];
        if (!((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w() || "rename".equals(aVar.f200444c.getString("key_realname_scene"))) {
            z0Var.f345193a = "1";
        } else {
            z0Var.f345193a = "2";
        }
        this.f390011b.d(new jf4.w(z0Var, aVar.f200444c.getInt("entry_scene", -1), aVar.f200444c.getString("key_realname_sessionid")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof if4.a;
            a aVar = this.f169436c;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "verify code success!", null);
                aVar.f200444c.putString("kreq_token", ((if4.a) n1Var).f269780e);
                return true;
            }
            if (n1Var instanceof jf4.w) {
                aVar.F(this.f390011b);
                jf4.w wVar = (jf4.w) n1Var;
                BindCardOrder bindCardOrder = wVar.f279753d;
                if (bindCardOrder != null) {
                    aVar.f200444c.putParcelable("key_bindcard_value_result", bindCardOrder);
                }
                aVar.f200444c.putString("key_resetpwd", wVar.f279754e);
                boolean z17 = aVar.f200444c.getBoolean("realname_verify_process_need_face", false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "forward: %s", Boolean.valueOf(z17));
                MMActivity mMActivity = this.f390010a;
                if (z17) {
                    RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent = new RequestFaceVerifyForPayEvent();
                    kr krVar = requestFaceVerifyForPayEvent.f52041g;
                    krVar.f213443j = mMActivity;
                    krVar.f213434a = (int) aVar.f200444c.getLong("realname_verify_process_face_scene");
                    krVar.f213435b = aVar.f200444c.getString("realname_verify_process_face_package");
                    krVar.f213436c = aVar.f200444c.getString("realname_verify_process_face_package_sign");
                    krVar.f213441h = 1;
                    requestFaceVerifyForPayEvent.e();
                } else {
                    aVar.o(mMActivity, 0, aVar.f200444c);
                }
                return true;
            }
            if (n1Var instanceof pf4.l) {
                return true;
            }
        }
        return false;
    }
}
