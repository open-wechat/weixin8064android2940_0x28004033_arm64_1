package h1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public class x2 {

    /* renamed from: a */
    public final v0.o f257876a;

    /* renamed from: b */
    public final di5.l f257877b;

    /* renamed from: c */
    public final j1.u2 f257878c;

    /* renamed from: d */
    public final j1.u2 f257879d;

    /* renamed from: e */
    public final j1.u2 f257880e;

    /* renamed from: f */
    public final j1.u2 f257881f;

    /* renamed from: g */
    public final j1.u2 f257882g;

    /* renamed from: h */
    public final j1.u2 f257883h;

    /* renamed from: i */
    public final j1.u2 f257884i;

    /* renamed from: j */
    public final kotlinx.coroutines.flow.j f257885j;

    /* renamed from: k */
    public float f257886k;

    /* renamed from: l */
    public float f257887l;

    /* renamed from: m */
    public final j1.u2 f257888m;

    /* renamed from: n */
    public final j1.u2 f257889n;

    /* renamed from: o */
    public final j1.u2 f257890o;

    /* renamed from: p */
    public final x0.n1 f257891p;

    public x2(Object obj, v0.o animationSpec, di5.l confirmStateChange) {
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        kotlin.jvm.internal.o.g(confirmStateChange, "confirmStateChange");
        this.f257876a = animationSpec;
        this.f257877b = confirmStateChange;
        this.f257878c = j1.r4.c(obj, null, 2, null);
        this.f257879d = j1.r4.c(Boolean.FALSE, null, 2, null);
        Float fValueOf = Float.valueOf(0.0f);
        this.f257880e = j1.r4.c(fValueOf, null, 2, null);
        this.f257881f = j1.r4.c(fValueOf, null, 2, null);
        this.f257882g = j1.r4.c(fValueOf, null, 2, null);
        this.f257883h = j1.r4.c(null, null, 2, null);
        this.f257884i = j1.r4.c(ph5.q0.f327432d, null, 2, null);
        this.f257885j = kotlinx.coroutines.flow.l.q(new v2(j1.r4.f(new p2(this))), 1);
        this.f257886k = Float.NEGATIVE_INFINITY;
        this.f257887l = Float.POSITIVE_INFINITY;
        this.f257888m = j1.r4.c(w2.f257817d, null, 2, null);
        this.f257889n = j1.r4.c(fValueOf, null, 2, null);
        this.f257890o = j1.r4.c(null, null, 2, null);
        this.f257891p = new x0.k(new o2(this));
    }

    public static Object b(x2 x2Var, Object obj, v0.o oVar, Continuation continuation, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i16 & 2) != 0) {
            oVar = x2Var.f257876a;
        }
        Object objA = ((kotlinx.coroutines.flow.y0) x2Var.f257885j).a(new n2(obj, x2Var, oVar), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    public final Object a(float f16, v0.o oVar, Continuation continuation) {
        x0.n1 n1Var = this.f257891p;
        l2 l2Var = new l2(this, f16, oVar, null);
        w0.k2 k2Var = w0.k2.Default;
        x0.k kVar = (x0.k) n1Var;
        kVar.getClass();
        Object objF = kotlinx.coroutines.y0.f(new x0.i(kVar, k2Var, l2Var, null), continuation);
        uh5.a aVar = uh5.a.f373049d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (objF != aVar) {
            objF = f0Var;
        }
        return objF == aVar ? objF : f0Var;
    }

    public final Object c() {
        return this.f257878c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x023f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0240  */
    /* JADX WARN: Type inference failed for: r13v17, types: [float] */
    /* JADX WARN: Type inference failed for: r13v64, types: [float] */
    /* JADX WARN: Type inference failed for: r13v66, types: [float] */
    /* JADX WARN: Type inference failed for: r13v71 */
    /* JADX WARN: Type inference failed for: r13v72 */
    /* JADX WARN: Type inference failed for: r13v73 */
    /* JADX WARN: Type inference failed for: r13v74 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.util.Map r13, java.util.Map r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.x2.d(java.util.Map, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(Object obj) {
        ((j1.p4) this.f257878c).setValue(obj);
    }
}
