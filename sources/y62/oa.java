package y62;

import kotlin.coroutines.Continuation;
import wq4.zz1;

/* loaded from: classes.dex */
public final class oa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ta f431403e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zz1 f431404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa(ta taVar, zz1 zz1Var, Continuation continuation) {
        super(2, continuation);
        this.f431403e = taVar;
        this.f431404f = zz1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new oa(this.f431403e, this.f431404f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((oa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f431402d
            wq4.zz1 r2 = r6.f431404f
            r3 = 0
            y62.ta r4 = r6.f431403e
            r5 = 1
            if (r1 == 0) goto L1a
            if (r1 != r5) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L36
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            qb2.dd r7 = r4.C3()
            if (r7 == 0) goto L39
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r1 = r4.getStore()
            tb2.e r1 = r1.getLiveRoomData()
            r6.f431402d = r5
            qb2.e4 r7 = (qb2.e4) r7
            java.lang.Object r7 = r7.i0(r1, r2, r6)
            if (r7 != r0) goto L36
            return r0
        L36:
            wq4.yz1 r7 = (wq4.yz1) r7
            goto L3a
        L39:
            r7 = r3
        L3a:
            if (r7 == 0) goto L5a
            wq4.py1 r7 = r4.f431775r
            oh5.g r0 = r4.f431778u
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r2)
            wq4.py1 r0 = (wq4.py1) r0
            if (r0 == 0) goto L53
            if (r0 != r7) goto L53
            goto L54
        L53:
            r5 = 0
        L54:
            if (r5 == 0) goto L5a
            r4.f431775r = r3
            r4.f431776s = r3
        L5a:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.oa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
