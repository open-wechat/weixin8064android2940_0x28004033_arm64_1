package ls0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f300062d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f300063e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f300064f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f300065g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTime f300066h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f300067i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f300068m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f300069n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(di5.l lVar, a0 a0Var, MJTime mJTime, MJTimeRange mJTimeRange, boolean z16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f300064f = lVar;
        this.f300065g = a0Var;
        this.f300066h = mJTime;
        this.f300067i = mJTimeRange;
        this.f300068m = z16;
        this.f300069n = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f300064f, this.f300065g, this.f300066h, this.f300067i, this.f300068m, this.f300069n, continuation);
        vVar.f300063e = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f300062d
            r3 = 0
            ls0.a0 r4 = r0.f300065g
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L29
            if (r2 == r6) goto L1f
            if (r2 != r5) goto L17
            kotlin.ResultKt.throwOnFailure(r18)
            r2 = r18
            goto L7b
        L17:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1f:
            java.lang.Object r2 = r0.f300063e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            kotlin.ResultKt.throwOnFailure(r18)
            r6 = r18
            goto L4b
        L29:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.f300063e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            r8 = 0
            r9 = 0
            ls0.u r10 = new ls0.u
            r10.<init>(r4, r3)
            r11 = 3
            r12 = 0
            r7 = r2
            kotlinx.coroutines.e1 r7 = kotlinx.coroutines.l.b(r7, r8, r9, r10, r11, r12)
            r0.f300063e = r2
            r0.f300062d = r6
            kotlinx.coroutines.f1 r7 = (kotlinx.coroutines.f1) r7
            java.lang.Object r6 = r7.f(r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r7 = r2
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r2 = r6.booleanValue()
            if (r2 == 0) goto L82
            r8 = 0
            r9 = 0
            ls0.t r2 = new ls0.t
            ls0.a0 r11 = r0.f300065g
            com.tencent.maas.model.time.MJTime r12 = r0.f300066h
            com.tencent.maas.model.time.MJTimeRange r13 = r0.f300067i
            boolean r14 = r0.f300068m
            int r15 = r0.f300069n
            r16 = 0
            r10 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r11 = 3
            r12 = 0
            kotlinx.coroutines.e1 r2 = kotlinx.coroutines.l.b(r7, r8, r9, r10, r11, r12)
            r0.f300063e = r3
            r0.f300062d = r5
            kotlinx.coroutines.f1 r2 = (kotlinx.coroutines.f1) r2
            java.lang.Object r2 = r2.f(r0)
            if (r2 != r1) goto L7b
            return r1
        L7b:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            goto L83
        L82:
            r1 = 0
        L83:
            di5.l r2 = r0.f300064f
            if (r2 == 0) goto L8e
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.invoke(r1)
        L8e:
            java.lang.String r1 = r4.f299419c
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
