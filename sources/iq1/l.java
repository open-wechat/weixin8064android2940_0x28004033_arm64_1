package iq1;

import androidx.lifecycle.y;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import oh5.n;

/* loaded from: classes9.dex */
public abstract class l {

    /* renamed from: a */
    public final String f272016a;

    /* renamed from: b */
    public m f272017b;

    /* renamed from: c */
    public final oh5.g f272018c;

    /* renamed from: d */
    public final oh5.g f272019d;

    /* renamed from: e */
    public final oh5.g f272020e;

    /* renamed from: f */
    public q2 f272021f;

    public l(di5.a initLoader, q2 q2Var, y yVar, o0 coroutineDispatcher, int i16, kotlin.jvm.internal.i iVar) {
        q2Var = (i16 & 2) != 0 ? null : q2Var;
        yVar = (i16 & 4) != 0 ? null : yVar;
        coroutineDispatcher = (i16 & 8) != 0 ? p1.f293216c : coroutineDispatcher;
        o.g(initLoader, "initLoader");
        o.g(coroutineDispatcher, "coroutineDispatcher");
        this.f272016a = "FutureTask";
        this.f272018c = oh5.h.a(new e(this));
        this.f272019d = oh5.h.a(new k(this));
        this.f272020e = oh5.h.a(new j(q2Var, coroutineDispatcher));
        kotlinx.coroutines.l.d(y0.b(), null, null, new a(yVar, this, null), 3, null);
        this.f272021f = kotlinx.coroutines.l.d(d(), null, null, new c(this, initLoader, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object h(iq1.l r13, kotlin.coroutines.Continuation r14) {
        /*
            boolean r0 = r14 instanceof iq1.f
            if (r0 == 0) goto L13
            r0 = r14
            iq1.f r0 = (iq1.f) r0
            int r1 = r0.f272002g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f272002g = r1
            goto L18
        L13:
            iq1.f r0 = new iq1.f
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.f272000e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f272002g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lb5
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L36:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L8b
        L3a:
            java.lang.Object r13 = r0.f271999d
            iq1.l r13 = (iq1.l) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L50
        L42:
            kotlin.ResultKt.throwOnFailure(r14)
            r0.f271999d = r13
            r0.f272002g = r5
            java.lang.Object r14 = r13.l(r0)
            if (r14 != r1) goto L50
            return r1
        L50:
            java.lang.String r14 = r13.f()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "preload key:"
            r2.<init>(r6)
            java.lang.Object r6 = r13.c()
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r14, r2, r6)
            jq1.d r14 = r13.e()
            jq1.f r14 = (jq1.f) r14
            kotlinx.coroutines.e1 r14 = r14.f282110d
            r2 = 0
            if (r14 == 0) goto L7d
            boolean r7 = r14.a()
            if (r7 != r5) goto L7d
            goto L7e
        L7d:
            r5 = r2
        L7e:
            if (r5 == 0) goto L8c
            r0.f271999d = r6
            r0.f272002g = r4
            java.lang.Object r14 = r14.f(r0)
            if (r14 != r1) goto L8b
            return r1
        L8b:
            return r14
        L8c:
            kotlinx.coroutines.x0 r7 = r13.d()
            r8 = 0
            r9 = 0
            iq1.g r10 = new iq1.g
            r10.<init>(r13, r6)
            r11 = 3
            r12 = 0
            kotlinx.coroutines.e1 r14 = kotlinx.coroutines.l.b(r7, r8, r9, r10, r11, r12)
            jq1.d r13 = r13.e()
            jq1.f r13 = (jq1.f) r13
            r13.getClass()
            r13.f282110d = r14
            r0.f271999d = r6
            r0.f272002g = r3
            kotlinx.coroutines.f1 r14 = (kotlinx.coroutines.f1) r14
            java.lang.Object r14 = r14.f(r0)
            if (r14 != r1) goto Lb5
            return r1
        Lb5:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: iq1.l.h(iq1.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object j(l lVar, boolean z16, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: run");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return lVar.i(z16, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object k(iq1.l r5, boolean r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof iq1.h
            if (r0 == 0) goto L13
            r0 = r7
            iq1.h r0 = (iq1.h) r0
            int r1 = r0.f272009h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f272009h = r1
            goto L18
        L13:
            iq1.h r0 = new iq1.h
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f272007f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f272009h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            boolean r6 = r0.f272006e
            java.lang.Object r5 = r0.f272005d
            iq1.l r5 = (iq1.l) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f272005d = r5
            r0.f272006e = r6
            r0.f272009h = r4
            java.lang.Object r7 = r5.l(r0)
            if (r7 != r1) goto L4c
            return r1
        L4c:
            kotlinx.coroutines.x0 r7 = r5.d()
            th5.l r7 = r7.getF7257e()
            iq1.i r2 = new iq1.i
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.f272005d = r4
            r0.f272009h = r3
            java.lang.Object r7 = kotlinx.coroutines.l.g(r7, r2, r0)
            if (r7 != r1) goto L65
            return r1
        L65:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: iq1.l.k(iq1.l, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public jq1.d a() {
        return new jq1.f(c());
    }

    public final m b() {
        m mVar = this.f272017b;
        if (mVar != null) {
            return mVar;
        }
        o.o("future");
        throw null;
    }

    public Object c() {
        return ((n) this.f272018c).getValue();
    }

    public final x0 d() {
        return (x0) this.f272020e.getValue();
    }

    public final jq1.d e() {
        return (jq1.d) ((n) this.f272019d).getValue();
    }

    public String f() {
        return this.f272016a;
    }

    public void g(Object cgiBack) {
        o.g(cgiBack, "cgiBack");
    }

    public Object i(boolean z16, Continuation continuation) {
        return k(this, z16, continuation);
    }

    public final Object l(Continuation continuation) {
        Object objS;
        q2 q2Var = this.f272021f;
        return (q2Var == null || (objS = ((b3) q2Var).S(continuation)) != uh5.a.f373049d) ? f0.f319900a : objS;
    }
}
