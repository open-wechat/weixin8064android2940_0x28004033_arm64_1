package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b3 extends vh5.l implements di5.q {

    /* renamed from: d */
    public int f292858d;

    /* renamed from: e */
    public /* synthetic */ Object f292859e;

    /* renamed from: f */
    public /* synthetic */ int f292860f;

    /* renamed from: g */
    public final /* synthetic */ d3 f292861g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(d3 d3Var, Continuation continuation) {
        super(3, continuation);
        this.f292861g = d3Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        b3 b3Var = new b3(this.f292861g, (Continuation) obj3);
        b3Var.f292859e = (k) obj;
        b3Var.f292860f = iIntValue;
        return b3Var.invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008f A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f292858d
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            kotlinx.coroutines.flow.d3 r7 = r10.f292861g
            if (r1 == 0) goto L3c
            if (r1 == r6) goto L38
            if (r1 == r5) goto L30
            if (r1 == r4) goto L28
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            goto L38
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            java.lang.Object r1 = r10.f292859e
            kotlinx.coroutines.flow.k r1 = (kotlinx.coroutines.flow.k) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L82
        L28:
            java.lang.Object r1 = r10.f292859e
            kotlinx.coroutines.flow.k r1 = (kotlinx.coroutines.flow.k) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L75
        L30:
            java.lang.Object r1 = r10.f292859e
            kotlinx.coroutines.flow.k r1 = (kotlinx.coroutines.flow.k) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L60
        L38:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L90
        L3c:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.f292859e
            r1 = r11
            kotlinx.coroutines.flow.k r1 = (kotlinx.coroutines.flow.k) r1
            int r11 = r10.f292860f
            if (r11 <= 0) goto L53
            kotlinx.coroutines.flow.s2 r11 = kotlinx.coroutines.flow.s2.START
            r10.f292858d = r6
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto L90
            return r0
        L53:
            long r8 = r7.f292882b
            r10.f292859e = r1
            r10.f292858d = r5
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r8, r10)
            if (r11 != r0) goto L60
            return r0
        L60:
            long r5 = r7.f292883c
            r8 = 0
            int r11 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r11 <= 0) goto L82
            kotlinx.coroutines.flow.s2 r11 = kotlinx.coroutines.flow.s2.STOP
            r10.f292859e = r1
            r10.f292858d = r4
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto L75
            return r0
        L75:
            long r4 = r7.f292883c
            r10.f292859e = r1
            r10.f292858d = r3
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r4, r10)
            if (r11 != r0) goto L82
            return r0
        L82:
            kotlinx.coroutines.flow.s2 r11 = kotlinx.coroutines.flow.s2.STOP_AND_RESET_REPLAY_CACHE
            r3 = 0
            r10.f292859e = r3
            r10.f292858d = r2
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto L90
            return r0
        L90:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.b3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
