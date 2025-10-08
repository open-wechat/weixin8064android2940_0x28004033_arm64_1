package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class o extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public Authen f169429c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f169430d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a aVar, MMActivity mMActivity, w95.b0 b0Var) {
        super(mMActivity, b0Var);
        this.f169430d = aVar;
    }

    @Override // w95.g
    public void b(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "onActivityResult: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 1 || i17 != -1 || intent == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString("token");
        a aVar = this.f169430d;
        aVar.f200444c.putString("realname_verify_process_face_token", string);
        aVar.o(this.f390010a, 0, aVar.f200444c);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        a aVar = this.f169430d;
        aVar.a("onNext", objArr);
        Authen authen = (Authen) objArr[0];
        this.f169429c = authen;
        authen.f169523d = aVar.G();
        this.f390011b.d(new if4.a(this.f169429c, "", aVar.f200444c.getString("key_realname_sessionid")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof if4.a;
            MMActivity mMActivity = this.f390010a;
            a aVar = this.f169430d;
            if (z16) {
                if4.a aVar2 = (if4.a) n1Var;
                if (aVar2.f269781f == null) {
                    aVar.f200444c.putString("kreq_token", aVar2.f269780e);
                    if (aVar.t(mMActivity, aVar.f200444c)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "need update bankcardlist", null);
                        this.f390011b.a(new jf4.e0(null, 12), true);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "not need update bankcardlist", null);
                        aVar.o(mMActivity, 0, aVar.f200444c);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "NetSceneTenpayBindBankcard show juveniles dialog", null);
                    MMActivity mMActivity2 = this.f390010a;
                    rf4.y0 y0Var = aVar2.f269781f;
                    tw4.e1.z(mMActivity2, y0Var.f345184a, "", y0Var.f345186c, y0Var.f345185b, new m(this), new n(this));
                }
                return true;
            }
            if (n1Var instanceof jf4.e0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "update bankcardlist success!", null);
                aVar.o(mMActivity, 0, aVar.f200444c);
                return true;
            }
        }
        return false;
    }
}
