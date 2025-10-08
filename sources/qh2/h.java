package qh2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.al2;
import wq4.xi1;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f337040d;

    /* renamed from: e, reason: collision with root package name */
    public int f337041e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f337042f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xi1 f337043g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(al2 al2Var, xi1 xi1Var, Continuation continuation) {
        super(2, continuation);
        this.f337042f = al2Var;
        this.f337043g = xi1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f337042f, this.f337043g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f337041e
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r0 = r8.f337040d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto La6
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f337040d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8a
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6b
        L2d:
            kotlin.ResultKt.throwOnFailure(r9)
            wq4.vu1 r9 = new wq4.vu1
            r9.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r6 = 11815(0x2e27, float:1.6556E-41)
            wq4.al2 r7 = r8.f337042f
            wq4.rq0 r1 = r1.b(r6, r7)
            r9.set(r4, r1)
            r1 = 4
            java.util.LinkedList r1 = r9.getList(r1)
            wq4.xi1 r6 = r8.f337043g
            r1.add(r6)
            md2.j4 r1 = md2.j4.f304079a
            wq4.lh1 r1 = md2.j4.d(r1, r5, r5, r2, r5)
            r9.set(r3, r1)
            java.lang.String r1 = "FinderLiveNewSquareStateReporter"
            java.lang.String r6 = " createCgi for enter"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r5)
            com.tencent.mm.modelbase.i r9 = r9.d()
            qp2.j r9 = (qp2.j) r9
            r8.f337041e = r4
            java.lang.Object r9 = m82.g.c(r9, r5, r8, r4, r5)
            if (r9 != r0) goto L6b
            return r0
        L6b:
            r1 = r9
            m82.h r1 = (m82.h) r1
            boolean r9 = r1 instanceof m82.i
            if (r9 == 0) goto L8a
            th5.l r9 = r1.f303344a
            if (r9 != 0) goto L7a
            th5.l r9 = r8.getContext()
        L7a:
            qh2.g r4 = new qh2.g
            r4.<init>(r1, r5)
            r8.f337040d = r1
            r8.f337041e = r3
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r4, r8)
            if (r9 != r0) goto L8a
            return r0
        L8a:
            boolean r9 = r1 instanceof m82.b
            if (r9 == 0) goto La6
            th5.l r9 = r1.f303344a
            if (r9 != 0) goto L96
            th5.l r9 = r8.getContext()
        L96:
            qh2.f r3 = new qh2.f
            r3.<init>(r1, r5)
            r8.f337040d = r1
            r8.f337041e = r2
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r3, r8)
            if (r9 != r0) goto La6
            return r0
        La6:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: qh2.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
