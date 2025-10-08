package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ul extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431916d;

    /* renamed from: e, reason: collision with root package name */
    public int f431917e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xl f431918f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul(xl xlVar, Continuation continuation) {
        super(2, continuation);
        this.f431918f = xlVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ul(this.f431918f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ul) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r22 = this;
            r0 = r22
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f431917e
            r3 = 3
            r4 = 2
            r5 = 0
            y62.xl r6 = r0.f431918f
            r7 = 1
            if (r2 == 0) goto L34
            if (r2 == r7) goto L2e
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r1 = r0.f431916d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r23)
            goto Lc9
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            java.lang.Object r2 = r0.f431916d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r23)
            goto Lac
        L2e:
            kotlin.ResultKt.throwOnFailure(r23)
            r2 = r23
            goto L8e
        L34:
            kotlin.ResultKt.throwOnFailure(r23)
            wq4.sv1 r2 = r6.f432179o
            r8 = 0
            if (r2 == 0) goto L44
            int r2 = r2.getInteger(r4)
            if (r2 != r7) goto L44
            r2 = r7
            goto L45
        L44:
            r2 = r8
        L45:
            if (r2 == 0) goto L4e
            wq4.sv1 r1 = r6.f432179o
            y62.xl.P3(r6, r1)
            goto Lc9
        L4e:
            r9 = 0
            r10 = 0
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r2 = r6.business(r2)
            zd2.v0 r2 = (zd2.v0) r2
            java.lang.String r11 = r2.f444185n
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r8)
            r2.add(r3)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r7)
            r2.add(r3)
            r20 = 1019(0x3fb, float:1.428E-42)
            r21 = 0
            g32.w0 r3 = new g32.w0
            r8 = r3
            r19 = r2
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0.f431917e = r7
            java.lang.Object r2 = m82.g.c(r3, r5, r0, r7, r5)
            if (r2 != r1) goto L8e
            return r1
        L8e:
            m82.h r2 = (m82.h) r2
            boolean r3 = r2 instanceof m82.i
            if (r3 == 0) goto Lac
            th5.l r3 = r2.f303344a
            if (r3 != 0) goto L9c
            th5.l r3 = r22.getContext()
        L9c:
            y62.tl r7 = new y62.tl
            r7.<init>(r2, r5, r6)
            r0.f431916d = r2
            r0.f431917e = r4
            java.lang.Object r3 = kotlinx.coroutines.l.g(r3, r7, r0)
            if (r3 != r1) goto Lac
            return r1
        Lac:
            boolean r3 = r2 instanceof m82.b
            if (r3 == 0) goto Lc9
            th5.l r3 = r2.f303344a
            if (r3 != 0) goto Lb8
            th5.l r3 = r22.getContext()
        Lb8:
            y62.sl r4 = new y62.sl
            r4.<init>(r2, r5, r6)
            r0.f431916d = r2
            r2 = 3
            r0.f431917e = r2
            java.lang.Object r2 = kotlinx.coroutines.l.g(r3, r4, r0)
            if (r2 != r1) goto Lc9
            return r1
        Lc9:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ul.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
