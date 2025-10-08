package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s3 extends vh5.k implements di5.p {

    /* renamed from: e */
    public int f418951e;

    /* renamed from: f */
    public /* synthetic */ Object f418952f;

    /* renamed from: g */
    public final /* synthetic */ di5.q f418953g;

    /* renamed from: h */
    public final /* synthetic */ kotlinx.coroutines.x0 f418954h;

    /* renamed from: i */
    public final /* synthetic */ h2 f418955i;

    /* renamed from: m */
    public final /* synthetic */ di5.l f418956m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(di5.q qVar, kotlinx.coroutines.x0 x0Var, h2 h2Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f418953g = qVar;
        this.f418954h = x0Var;
        this.f418955i = h2Var;
        this.f418956m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s3 s3Var = new s3(this.f418953g, this.f418954h, this.f418955i, this.f418956m, continuation);
        s3Var.f418952f = obj;
        return s3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s3) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f418951e
            r2 = 2
            x0.h2 r3 = r14.f418955i
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L23
            if (r1 == r5) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5e
        L13:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1b:
            java.lang.Object r1 = r14.f418952f
            l2.c r1 = (l2.c) r1
            kotlin.ResultKt.throwOnFailure(r15)
            goto L3a
        L23:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.f418952f
            r1 = r15
            l2.c r1 = (l2.c) r1
            r14.f418952f = r1
            r14.f418951e = r5
            di5.q r15 = x0.d4.f418702a
            l2.n r15 = l2.n.Main
            java.lang.Object r15 = x0.d4.b(r1, r15, r5, r14)
            if (r15 != r0) goto L3a
            return r0
        L3a:
            l2.s r15 = (l2.s) r15
            r15.a()
            di5.q r6 = x0.d4.f418702a
            di5.q r7 = r14.f418953g
            if (r7 == r6) goto L53
            kotlinx.coroutines.x0 r8 = r14.f418954h
            r9 = 0
            r10 = 0
            x0.r3 r11 = new x0.r3
            r11.<init>(r7, r3, r15, r4)
            r12 = 3
            r13 = 0
            kotlinx.coroutines.l.d(r8, r9, r10, r11, r12, r13)
        L53:
            r14.f418952f = r4
            r14.f418951e = r2
            java.lang.Object r15 = x0.d4.e(r1, r14)
            if (r15 != r0) goto L5e
            return r0
        L5e:
            l2.s r15 = (l2.s) r15
            if (r15 != 0) goto L6a
            r3.f418766f = r5
            kotlinx.coroutines.sync.d r15 = r3.f418767g
            kotlinx.coroutines.sync.c.b(r15, r4, r5, r4)
            goto L82
        L6a:
            r15.a()
            r3.f418765e = r5
            kotlinx.coroutines.sync.d r0 = r3.f418767g
            kotlinx.coroutines.sync.c.b(r0, r4, r5, r4)
            di5.l r0 = r14.f418956m
            if (r0 == 0) goto L82
            z1.e r1 = new z1.e
            long r2 = r15.f295239c
            r1.<init>(r2)
            r0.invoke(r1)
        L82:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.s3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
