package hf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import jf4.e0;
import rf4.y0;
import tw4.e1;
import w95.b0;

/* loaded from: classes10.dex */
public class f extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public Authen f261281c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f261282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f261282d = jVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        j jVar = this.f261282d;
        jVar.a("onNext", objArr);
        m2.j("MicroMsg.BindCardProcess", "onNext, do bind bank card!", null);
        Authen authen = (Authen) objArr[0];
        this.f261281c = authen;
        authen.f169523d = jVar.G();
        this.f390011b.d(new if4.a(this.f261281c, "", ""), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof if4.a;
            MMActivity mMActivity = this.f390010a;
            j jVar = this.f261282d;
            if (z16) {
                if4.a aVar = (if4.a) n1Var;
                if (aVar.f269781f == null) {
                    jVar.f200444c.putString("kreq_token", aVar.f269780e);
                    if (jVar.t(mMActivity, jVar.f200444c)) {
                        m2.j("MicroMsg.BindCardProcess", "need update bankcardlist", null);
                        this.f390011b.a(new e0(null, 12), false);
                    } else {
                        m2.j("MicroMsg.BindCardProcess", "not need update bankcardlist", null);
                        jVar.o(mMActivity, 0, jVar.f200444c);
                    }
                } else {
                    m2.j("MicroMsg.BindCardProcess", "NetSceneTenpayBindBankcard show juveniles dialog", null);
                    MMActivity mMActivity2 = this.f390010a;
                    y0 y0Var = aVar.f269781f;
                    e1.z(mMActivity2, y0Var.f345184a, "", y0Var.f345186c, y0Var.f345185b, new d(this), new e(this));
                }
                return true;
            }
            if (n1Var instanceof e0) {
                m2.j("MicroMsg.BindCardProcess", "update bankcardlist success!", null);
                jVar.o(mMActivity, 0, jVar.f200444c);
                return true;
            }
        }
        return false;
    }
}
