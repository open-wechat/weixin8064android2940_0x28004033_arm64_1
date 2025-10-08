package ep0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f222598d;

    /* renamed from: e */
    public final /* synthetic */ g0 f222599e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f222600f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g0 g0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f222599e = g0Var;
        this.f222600f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f222599e, this.f222600f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0065 A[RETURN] */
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
            int r1 = r14.f222598d
            java.lang.String r2 = "<get-playbackControlUIC>(...)"
            r3 = 3
            r4 = 2
            r5 = 1
            ep0.g0 r6 = r14.f222599e
            if (r1 == 0) goto L27
            if (r1 == r5) goto L23
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r15)
            goto L66
        L17:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1f:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L4d
        L23:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L37
        L27:
            kotlin.ResultKt.throwOnFailure(r15)
            rq0.y8 r15 = r6.G3()
            r14.f222598d = r5
            java.lang.Object r15 = r15.U3(r14)
            if (r15 != r0) goto L37
            return r0
        L37:
            rq0.y8 r7 = r6.G3()
            kotlin.jvm.internal.o.f(r7, r2)
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 7
            r13 = 0
            r14.f222598d = r4
            r11 = r14
            java.lang.Object r15 = rq0.y8.T3(r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L4d
            return r0
        L4d:
            rq0.y8 r15 = r6.G3()
            kotlin.jvm.internal.o.f(r15, r2)
            com.tencent.maas.model.time.MJTime r1 = r6.H
            r6 = 0
            r15.h4(r1, r5, r6)
            r14.f222598d = r3
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r15 = kotlinx.coroutines.j1.b(r1, r14)
            if (r15 != r0) goto L66
            return r0
        L66:
            di5.a r15 = r14.f222600f
            if (r15 == 0) goto L6d
            r15.invoke()
        L6d:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: ep0.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
