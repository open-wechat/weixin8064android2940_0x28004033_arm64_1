package u74;

import b94.e2;
import f74.v4;
import gf5.kb0;
import oh5.f0;
import vj.ka;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e2 f370828d;

    /* renamed from: e */
    public final /* synthetic */ boolean f370829e;

    /* renamed from: f */
    public final /* synthetic */ kb0 f370830f;

    /* renamed from: g */
    public final /* synthetic */ long f370831g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(e2 e2Var, boolean z16, kb0 kb0Var, long j16) {
        super(0);
        this.f370828d = e2Var;
        this.f370829e = z16;
        this.f370830f = kb0Var;
        this.f370831g = j16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        e2 e2Var = this.f370828d;
        if (v4.b(e2Var) == ka.f383154i) {
            ((do5.n) e2Var).Z0();
        }
        if (this.f370829e) {
            z74.b.f442414b.b(this.f370830f, 13);
            ((do5.n) e2Var).G0();
        } else if (this.f370831g < 6000) {
            ((do5.n) e2Var).G0();
        } else {
            ((do5.n) e2Var).c1(0L);
        }
        return f0.f319900a;
    }
}
