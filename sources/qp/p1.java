package qp;

import com.tencent.mm.sdk.platformtools.r4;
import wm4.p3;
import wm4.v2;

/* loaded from: classes6.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f338662d = new p1();

    public p1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        v2 v2Var = (v2) ((lc0.s) bv4.n0.c(lc0.s.class));
        r4 r4VarFa = v2Var.fa();
        p3 p3Var = p3.f393888a;
        r4VarFa.remove("local_run_score");
        v2Var.fa().remove("local_cpu_score");
        v2Var.fa().remove("lcoal_gpu_score");
        return oh5.f0.f319900a;
    }
}
