package g05;

import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class k extends h {

    /* renamed from: b, reason: collision with root package name */
    public p f234774b;

    /* renamed from: c, reason: collision with root package name */
    public di5.l f234775c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l stateTransform) {
        super(stateTransform);
        o.g(stateTransform, "stateTransform");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g05.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlinx.coroutines.flow.h2 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof g05.i
            if (r0 == 0) goto L13
            r0 = r6
            g05.i r0 = (g05.i) r0
            int r1 = r0.f234771f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f234771f = r1
            goto L18
        L13:
            g05.i r0 = new g05.i
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f234769d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f234771f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2b:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            g05.l r6 = r4.f234768a
            java.util.LinkedList r6 = r6.f234776a
            java.util.Iterator r6 = r6.iterator()
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L6a
            java.lang.Object r6 = r6.next()
            d05.s0 r6 = (d05.s0) r6
            oh5.g r6 = r6.f207368d
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            kotlinx.coroutines.flow.h2 r6 = (kotlinx.coroutines.flow.h2) r6
            kotlinx.coroutines.flow.m2 r6 = kotlinx.coroutines.flow.l.a(r6)
            g05.j r2 = new g05.j
            r2.<init>(r4, r5)
            r0.f234771f = r3
            kotlinx.coroutines.flow.j2 r6 = (kotlinx.coroutines.flow.j2) r6
            java.lang.Object r5 = r6.a(r2, r0)
            if (r5 != r1) goto L64
            return r1
        L64:
            oh5.d r5 = new oh5.d
            r5.<init>()
            throw r5
        L6a:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g05.k.b(kotlinx.coroutines.flow.h2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
