package kp0;

import cp0.i1;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f293405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f293406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f293407f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.j0 f293408g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f293409h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(i1 i1Var, String str, pq0.j0 j0Var, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f293406e = i1Var;
        this.f293407f = str;
        this.f293408g = j0Var;
        this.f293409h = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f293406e, this.f293407f, this.f293408g, this.f293409h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f293405d
            cp0.i1 r2 = r4.f293406e
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2f
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            kotlin.ResultKt.throwOnFailure(r5)
            oh5.g r5 = r2.D
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            kp0.y r5 = (kp0.y) r5
            r4.f293405d = r3
            java.lang.String r1 = r4.f293407f
            java.lang.Object r5 = r5.c(r1, r4)
            if (r5 != r0) goto L2f
            return r0
        L2f:
            pq0.j0 r5 = r4.f293408g
            java.lang.String r5 = r5.o()
            if (r5 == 0) goto L73
            oh5.g r0 = r2.D
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            kp0.y r0 = (kp0.y) r0
            r0.getClass()
            androidx.lifecycle.g0 r0 = r0.f293469c
            java.lang.Object r0 = r0.getValue()
            kp0.h0 r0 = (kp0.h0) r0
            r1 = 0
            if (r0 == 0) goto L71
            java.util.List r0 = r0.f293402a
            if (r0 == 0) goto L71
            java.util.Iterator r0 = r0.iterator()
        L57:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r0.next()
            r3 = r2
            kp0.r r3 = (kp0.r) r3
            com.tencent.maas.material.MJMaterialInfo r3 = r3.f293442a
            java.lang.String r3 = r3.f29674b
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 == 0) goto L57
            r1 = r2
        L6f:
            kp0.r r1 = (kp0.r) r1
        L71:
            if (r1 != 0) goto L75
        L73:
            kp0.r r1 = kp0.r.f293441d
        L75:
            kp0.f0 r5 = r4.f293409h
            r5.setInitTransitionInfo(r1)
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kp0.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
