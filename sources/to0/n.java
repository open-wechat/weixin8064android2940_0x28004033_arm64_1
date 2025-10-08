package to0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f366131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f366132e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u uVar, Continuation continuation) {
        super(2, continuation);
        this.f366132e = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f366132e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f366131d
            java.lang.String r2 = "<get-playbackControlUIC>(...)"
            r3 = 2
            r4 = 1
            to0.u r5 = r13.f366132e
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4f
        L14:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1c:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L39
        L20:
            kotlin.ResultKt.throwOnFailure(r14)
            rq0.y8 r6 = r5.G3()
            kotlin.jvm.internal.o.f(r6, r2)
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 7
            r12 = 0
            r13.f366131d = r4
            r10 = r13
            java.lang.Object r14 = rq0.y8.T3(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L39
            return r0
        L39:
            rq0.y8 r6 = r5.G3()
            kotlin.jvm.internal.o.f(r6, r2)
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 7
            r12 = 0
            r13.f366131d = r3
            r10 = r13
            java.lang.Object r14 = rq0.y8.T3(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L4f
            return r0
        L4f:
            int r14 = r5.f366144J
            int r14 = r14 + (-1)
            r5.f366144J = r14
            if (r14 != 0) goto L67
            android.view.ViewGroup r14 = to0.u.f4(r5)
            r0 = 1065353216(0x3f800000, float:1.0)
            r14.setScaleX(r0)
            android.view.ViewGroup r14 = to0.u.f4(r5)
            r14.setScaleY(r0)
        L67:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: to0.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
