package th1;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f364455d;

    /* renamed from: e */
    public /* synthetic */ Object f364456e;

    /* renamed from: f */
    public final /* synthetic */ g1 f364457f;

    /* renamed from: g */
    public final /* synthetic */ o1 f364458g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(g1 g1Var, o1 o1Var, Continuation continuation) {
        super(2, continuation);
        this.f364457f = g1Var;
        this.f364458g = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f1 f1Var = new f1(this.f364457f, this.f364458g, continuation);
        f1Var.f364456e = obj;
        return f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:32:0x0023, B:39:0x0042], limit reached: 23 */
    /* JADX WARN: Path cross not found for [B:39:0x0042, B:32:0x0023], limit reached: 23 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0033 -> B:37:0x0036). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f364455d
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r7.f364456e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            goto L36
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.f364456e
            kotlinx.coroutines.x0 r8 = (kotlinx.coroutines.x0) r8
            r1 = r8
            r8 = r7
        L23:
            boolean r3 = kotlinx.coroutines.y0.h(r1)
            if (r3 == 0) goto L57
            r8.f364456e = r1
            r8.f364455d = r2
            r3 = 200(0xc8, double:9.9E-322)
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r3, r8)
            if (r3 != r0) goto L36
            return r0
        L36:
            th1.g1 r3 = r8.f364457f
            java.lang.String r4 = r3.f364464e
            java.lang.String r5 = r3.f364463d
            boolean r5 = kotlin.jvm.internal.o.b(r5, r4)
            if (r5 != 0) goto L23
            boolean r5 = kotlinx.coroutines.y0.h(r1)
            if (r5 == 0) goto L57
            r3.f364463d = r4
            th1.o1 r3 = r8.f364458g
            th1.h1 r3 = r3.f364513d
            if (r3 == 0) goto L23
            int[] r5 = th1.o1.f364512h
            r6 = 0
            r3.s(r4, r5, r6)
            goto L23
        L57:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: th1.f1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
