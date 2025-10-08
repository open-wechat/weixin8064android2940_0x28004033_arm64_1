package i72;

import nt0.kc;
import zd2.d4;

/* loaded from: classes3.dex */
public final class o3 {

    /* renamed from: a, reason: collision with root package name */
    public l92.a f267875a;

    /* renamed from: b, reason: collision with root package name */
    public final String f267876b;

    /* renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.q2 f267877c;

    /* renamed from: d, reason: collision with root package name */
    public w3 f267878d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f267879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p3 f267880f;

    public o3(p3 p3Var, l92.a data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f267880f = p3Var;
        this.f267875a = data;
        this.f267876b = "MicUserCounter_" + this.f267875a.b() + '_' + hashCode();
    }

    public final void a() {
        vh0.p pVar;
        long jE = this.f267875a.f296807b.f296841k - kc.e();
        String str = this.f267876b;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onBind time duration: " + jE, null);
        if (jE > 0) {
            p3 p3Var = this.f267880f;
            ei0.v0 v0VarD3 = p3Var.f267890a.D3();
            long j16 = v0VarD3 != null && (pVar = v0VarD3.D) != null && pVar.h() ? 0L : ((d4) p3Var.f267890a.business(d4.class)).U / 1000;
            int i16 = (int) (jE + j16);
            com.tencent.mm.sdk.platformtools.m2.j(str, "startCountDown duration: " + jE + " delayOffest: " + j16 + " timeLeft: " + i16, null);
            w3 w3Var = this.f267878d;
            if (w3Var != null) {
                ((gb2.z) w3Var).a(i16);
            }
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            f0Var.f292775d = i16;
            kotlinx.coroutines.q2 q2Var = this.f267877c;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            m3 m3Var = p3Var.f267890a;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            this.f267877c = ld2.u.d(m3Var, kotlinx.coroutines.internal.b0.f293133a, null, new n3(f0Var, this, null), 2, null);
        }
    }
}
