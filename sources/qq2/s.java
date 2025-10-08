package qq2;

import bv4.n0;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingDestroyFlutterImmediately;
import pa0.f2;
import v55.c1;
import vj.j8;

/* loaded from: classes11.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f339080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(h0 h0Var) {
        super(0);
        this.f339080d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        j8 j8Var = (j8) n0.c(j8.class);
        vj.q qVar = new vj.q(c1.f378898a.g(new RepairerConfigTingDestroyFlutterImmediately()) == 1 ? 1000L : 300000L, 300000L, 0L, 4, null);
        r rVar = new r(this.f339080d);
        ((f2) j8Var).getClass();
        return new ta0.k(qVar, "MegaVideo", rVar);
    }
}
