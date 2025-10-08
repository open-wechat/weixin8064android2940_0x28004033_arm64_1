package aa2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f2008d;

    /* renamed from: e, reason: collision with root package name */
    public int f2009e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f2010f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f2011g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f2010f = nVar;
        this.f2011g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f2010f, this.f2011g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f2009e
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r13.f2008d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lac
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L21:
            java.lang.Object r1 = r13.f2008d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L90
        L29:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L6f
        L2d:
            kotlin.ResultKt.throwOnFailure(r14)
            wq4.fr1 r14 = new wq4.fr1
            r14.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r6 = 8334(0x208e, float:1.1678E-41)
            wq4.rq0 r1 = r1.a(r6)
            r14.set(r5, r1)
            r1 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r14.set(r4, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r14.set(r3, r1)
            com.tencent.mm.modelbase.i r14 = r14.d()
            qp2.j r14 = (qp2.j) r14
            aa2.n r1 = r13.f2010f
            android.content.Context r7 = r1.f111497e
            r8 = 0
            r9 = 0
            r11 = 6
            r12 = 0
            r6 = r14
            qp2.j.r(r6, r7, r8, r9, r11, r12)
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            r13.f2009e = r5
            java.lang.Object r14 = m82.g.a(r14, r1, r13)
            if (r14 != r0) goto L6f
            return r0
        L6f:
            r1 = r14
            m82.h r1 = (m82.h) r1
            boolean r14 = r1 instanceof m82.i
            if (r14 == 0) goto L90
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto L7e
            th5.l r14 = r13.getContext()
        L7e:
            aa2.b r5 = new aa2.b
            di5.a r6 = r13.f2011g
            r5.<init>(r1, r2, r6)
            r13.f2008d = r1
            r13.f2009e = r4
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r5, r13)
            if (r14 != r0) goto L90
            return r0
        L90:
            boolean r14 = r1 instanceof m82.b
            if (r14 == 0) goto Lac
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto L9c
            th5.l r14 = r13.getContext()
        L9c:
            aa2.a r4 = new aa2.a
            r4.<init>(r1, r2)
            r13.f2008d = r1
            r13.f2009e = r3
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r4, r13)
            if (r14 != r0) goto Lac
            return r0
        Lac:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: aa2.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
