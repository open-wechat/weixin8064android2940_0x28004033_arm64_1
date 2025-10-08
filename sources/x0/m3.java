package x0;

import j1.d5;

/* loaded from: classes12.dex */
public final class m3 {

    /* renamed from: a */
    public final y1 f418867a;

    /* renamed from: b */
    public final boolean f418868b;

    /* renamed from: c */
    public final d5 f418869c;

    /* renamed from: d */
    public final f3 f418870d;

    /* renamed from: e */
    public final q1 f418871e;

    /* renamed from: f */
    public final c2 f418872f;

    public m3(y1 orientation, boolean z16, d5 nestedScrollDispatcher, f3 scrollableState, q1 flingBehavior, c2 c2Var) {
        kotlin.jvm.internal.o.g(orientation, "orientation");
        kotlin.jvm.internal.o.g(nestedScrollDispatcher, "nestedScrollDispatcher");
        kotlin.jvm.internal.o.g(scrollableState, "scrollableState");
        kotlin.jvm.internal.o.g(flingBehavior, "flingBehavior");
        this.f418867a = orientation;
        this.f418868b = z16;
        this.f418869c = nestedScrollDispatcher;
        this.f418870d = scrollableState;
        this.f418871e = flingBehavior;
        this.f418872f = c2Var;
    }

    public final long a(p2 dispatchScroll, long j16, z1.e eVar, int i16) {
        kotlin.jvm.internal.o.g(dispatchScroll, "$this$dispatchScroll");
        c2 c2Var = this.f418872f;
        long jE = z1.e.e(j16, c2Var != null ? c2Var.a(j16, eVar, i16) : z1.e.f441007b);
        k2.e eVar2 = (k2.e) this.f418869c.getValue();
        k2.a aVar = eVar2.f285725c;
        long jE2 = z1.e.e(jE, aVar != null ? aVar.d(jE, i16) : z1.e.f441007b);
        boolean z16 = this.f418868b;
        long jE3 = e(dispatchScroll.a(d(z16 ? z1.e.g(jE2, -1.0f) : jE2)));
        long jG = z16 ? z1.e.g(jE3, -1.0f) : jE3;
        long jE4 = z1.e.e(jE2, jG);
        long jB = eVar2.b(jG, jE4, i16);
        if (c2Var != null) {
            c2Var.d(jE2, z1.e.e(jE4, jB), eVar, i16);
        }
        return jE4;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(long r13, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof x0.h3
            if (r0 == 0) goto L13
            r0 = r15
            x0.h3 r0 = (x0.h3) r0
            int r1 = r0.f418771g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f418771g = r1
            goto L18
        L13:
            x0.h3 r0 = new x0.h3
            r0.<init>(r12, r15)
        L18:
            r4 = r0
            java.lang.Object r15 = r4.f418769e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f418771g
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r13 = r4.f418768d
            kotlin.jvm.internal.g0 r13 = (kotlin.jvm.internal.g0) r13
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5b
        L2c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L34:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlin.jvm.internal.g0 r15 = new kotlin.jvm.internal.g0
            r15.<init>()
            r15.f292780d = r13
            x0.f3 r1 = r12.f418870d
            r3 = 0
            x0.k3 r11 = new x0.k3
            r10 = 0
            r5 = r11
            r6 = r12
            r7 = r15
            r8 = r13
            r5.<init>(r6, r7, r8, r10)
            r5 = 1
            r6 = 0
            r4.f418768d = r15
            r4.f418771g = r2
            r2 = r3
            r3 = r11
            java.lang.Object r13 = x0.e3.a(r1, r2, r3, r4, r5, r6)
            if (r13 != r0) goto L5a
            return r0
        L5a:
            r13 = r15
        L5b:
            long r13 = r13.f292780d
            i3.w r15 = new i3.w
            r15.<init>(r13)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.m3.b(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(float r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.m3.c(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final float d(long j16) {
        return this.f418867a == y1.Horizontal ? z1.e.c(j16) : z1.e.d(j16);
    }

    public final long e(float f16) {
        if (!(f16 == 0.0f)) {
            return this.f418867a == y1.Horizontal ? z1.f.a(f16, 0.0f) : z1.f.a(0.0f, f16);
        }
        int i16 = z1.e.f441010e;
        return z1.e.f441007b;
    }

    public final long f(float f16) {
        return this.f418867a == y1.Horizontal ? i3.x.a(f16, 0.0f) : i3.x.a(0.0f, f16);
    }
}
