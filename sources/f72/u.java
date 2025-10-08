package f72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226332d;

    /* renamed from: e */
    public int f226333e;

    /* renamed from: f */
    public final /* synthetic */ v f226334f;

    /* renamed from: g */
    public final /* synthetic */ long f226335g;

    /* renamed from: h */
    public final /* synthetic */ int f226336h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226334f = vVar;
        this.f226335g = j16;
        this.f226336h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f226334f, this.f226335g, this.f226336h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x008d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f226333e
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 == r4) goto L28
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r12.f226332d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto La8
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.f226332d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L83
        L28:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5b
        L2c:
            kotlin.ResultKt.throwOnFailure(r13)
            i62.u r13 = new i62.u
            f72.v r1 = r12.f226334f
            y62.k r5 = r1.f226338a
            java.lang.Class<zd2.x0> r6 = zd2.x0.class
            androidx.lifecycle.c1 r5 = r5.business(r6)
            zd2.x0 r5 = (zd2.x0) r5
            long r7 = r5.f444313m
            y62.k r1 = r1.f226338a
            androidx.lifecycle.c1 r1 = r1.business(r6)
            zd2.x0 r1 = (zd2.x0) r1
            wq4.jp1 r1 = r1.f444317q
            r5 = 0
            long r5 = r1.getLong(r5)
            r13.<init>(r7, r5)
            r12.f226333e = r4
            r1 = 0
            java.lang.Object r13 = m82.g.c(r13, r1, r12, r4, r1)
            if (r13 != r0) goto L5b
            return r0
        L5b:
            r1 = r13
            m82.h r1 = (m82.h) r1
            f72.v r7 = r12.f226334f
            long r8 = r12.f226335g
            int r10 = r12.f226336h
            boolean r13 = r1 instanceof m82.i
            if (r13 == 0) goto L83
            th5.l r13 = r1.f303344a
            if (r13 != 0) goto L70
            th5.l r13 = r12.getContext()
        L70:
            f72.t r11 = new f72.t
            r6 = 0
            r4 = r11
            r5 = r1
            r4.<init>(r5, r6, r7, r8, r10)
            r12.f226332d = r1
            r12.f226333e = r3
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r11, r12)
            if (r13 != r0) goto L83
            return r0
        L83:
            f72.v r6 = r12.f226334f
            long r7 = r12.f226335g
            int r9 = r12.f226336h
            boolean r13 = r1 instanceof m82.b
            if (r13 == 0) goto La8
            th5.l r13 = r1.f303344a
            if (r13 != 0) goto L95
            th5.l r13 = r12.getContext()
        L95:
            f72.s r10 = new f72.s
            r5 = 0
            r3 = r10
            r4 = r1
            r3.<init>(r4, r5, r6, r7, r9)
            r12.f226332d = r1
            r12.f226333e = r2
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r10, r12)
            if (r13 != r0) goto La8
            return r0
        La8:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: f72.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
