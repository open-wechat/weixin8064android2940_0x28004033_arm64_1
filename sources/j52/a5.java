package j52;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f276904d;

    /* renamed from: e, reason: collision with root package name */
    public int f276905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f276906f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f276907g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.q f276908h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(d5 d5Var, long j16, di5.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f276906f = d5Var;
        this.f276907g = j16;
        this.f276908h = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a5(this.f276906f, this.f276907g, this.f276908h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f276905e
            r3 = 3
            r4 = 2
            r6 = 1
            if (r2 == 0) goto L31
            if (r2 == r6) goto L2b
            if (r2 == r4) goto L22
            if (r2 != r3) goto L1a
            java.lang.Object r1 = r0.f276904d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r24)
            goto Ld5
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L22:
            java.lang.Object r2 = r0.f276904d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r24)
            goto Lb7
        L2b:
            kotlin.ResultKt.throwOnFailure(r24)
            r2 = r24
            goto L95
        L31:
            kotlin.ResultKt.throwOnFailure(r24)
            java.lang.String r8 = ""
            r9 = 0
            r10 = 0
            r12 = 0
            java.util.LinkedList r14 = new java.util.LinkedList
            r14.<init>()
            wq4.pd3 r2 = new wq4.pd3
            r2.<init>()
            r7 = 5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r15 = 0
            r2.set(r15, r7)
            wq4.nl1 r7 = new wq4.nl1
            r7.<init>()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r7.set(r15, r3)
            long r4 = r0.f276907g
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r7.set(r6, r4)
            byte[] r4 = r7.toByteArray()
            com.tencent.mm.protobuf.g r5 = new com.tencent.mm.protobuf.g
            r5.<init>(r4)
            r2.set(r6, r5)
            r14.add(r2)
            rb2.p0 r2 = new rb2.p0
            r7 = r2
            r7.<init>(r8, r9, r10, r12, r14)
            j52.d5 r4 = r0.f276906f
            android.app.Activity r17 = r4.getContext()
            r18 = 0
            r19 = 0
            r21 = 6
            r22 = 0
            r16 = r2
            qp2.j.r(r16, r17, r18, r19, r21, r22)
            r0.f276905e = r6
            r3 = 0
            java.lang.Object r2 = m82.g.c(r2, r3, r0, r6, r3)
            if (r2 != r1) goto L95
            return r1
        L95:
            m82.h r2 = (m82.h) r2
            boolean r4 = r2 instanceof m82.i
            if (r4 == 0) goto Lb7
            th5.l r4 = r2.f303344a
            if (r4 != 0) goto La3
            th5.l r4 = r23.getContext()
        La3:
            j52.z4 r5 = new j52.z4
            di5.q r6 = r0.f276908h
            r3 = 0
            r5.<init>(r2, r3, r6)
            r0.f276904d = r2
            r6 = 2
            r0.f276905e = r6
            java.lang.Object r4 = kotlinx.coroutines.l.g(r4, r5, r0)
            if (r4 != r1) goto Lb7
            return r1
        Lb7:
            boolean r4 = r2 instanceof m82.b
            if (r4 == 0) goto Ld5
            th5.l r4 = r2.f303344a
            if (r4 != 0) goto Lc3
            th5.l r4 = r23.getContext()
        Lc3:
            j52.y4 r5 = new j52.y4
            r3 = 0
            r5.<init>(r2, r3)
            r0.f276904d = r2
            r2 = 3
            r0.f276905e = r2
            java.lang.Object r2 = kotlinx.coroutines.l.g(r4, r5, r0)
            if (r2 != r1) goto Ld5
            return r1
        Ld5:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.a5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
