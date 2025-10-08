package j72;

import android.view.View;
import kotlin.coroutines.Continuation;
import wq4.ta4;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f278198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f278199f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ta4 f278200g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ws1 f278201h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f278202i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(boolean z16, v0 v0Var, ta4 ta4Var, ws1 ws1Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f278198e = z16;
        this.f278199f = v0Var;
        this.f278200g = ta4Var;
        this.f278201h = ws1Var;
        this.f278202i = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f278198e, this.f278199f, this.f278200g, this.f278201h, this.f278202i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws org.json.JSONException {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f278197d
            r2 = 3
            r3 = 2
            r4 = 1
            wq4.ws1 r5 = r7.f278201h
            j72.v0 r6 = r7.f278199f
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3a
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.f278198e
            if (r8 == 0) goto L2f
            goto L40
        L2f:
            r7.f278197d = r4
            wq4.ta4 r8 = r7.f278200g
            java.lang.Object r8 = j72.v0.b(r6, r8, r7)
            if (r8 != r0) goto L3a
            return r0
        L3a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r4 = r8.booleanValue()
        L40:
            if (r4 == 0) goto L5c
            r7.f278197d = r3
            java.lang.Object r8 = j72.v0.a(r6, r5, r7)
            if (r8 != r0) goto L4b
            return r0
        L4b:
            android.view.View r8 = r7.f278202i
            r6.k(r8, r5)
            r6.j(r8, r5)
            r7.f278197d = r2
            java.lang.Object r8 = j72.v0.e(r6, r8, r5, r7)
            if (r8 != r0) goto L5c
            return r0
        L5c:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
