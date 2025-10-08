package cp0;

import com.tencent.maas.base.MJID;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q6 f204944e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJID f204945f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(q6 q6Var, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f204944e = q6Var;
        this.f204945f = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n6(this.f204944e, this.f204945f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f204943d
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            cp0.q6 r6 = r7.f204944e
            if (r1 == 0) goto L2c
            if (r1 == r5) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            kotlin.ResultKt.throwOnFailure(r8)
            goto L65
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L58
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3e
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.q2 r8 = r6.H
            if (r8 == 0) goto L3e
            r7.f204943d = r5
            kotlinx.coroutines.b3 r8 = (kotlinx.coroutines.b3) r8
            java.lang.Object r8 = r8.S(r7)
            if (r8 != r0) goto L3e
            return r0
        L3e:
            rq0.y8 r8 = r6.G3()
            r7.f204943d = r4
            java.lang.Object r8 = r8.j4(r7)
            if (r8 != r0) goto L4b
            return r0
        L4b:
            rq0.y8 r8 = r6.G3()
            r7.f204943d = r3
            java.lang.Object r8 = r8.U3(r7)
            if (r8 != r0) goto L58
            return r0
        L58:
            cp0.t6 r8 = cp0.t6.f205049e
            r7.f204943d = r2
            com.tencent.maas.base.MJID r1 = r7.f204945f
            java.lang.Object r8 = cp0.q6.f4(r6, r1, r8, r7)
            if (r8 != r0) goto L65
            return r0
        L65:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineCursor r8 = r6.i4()
            r8.a()
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.n6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
