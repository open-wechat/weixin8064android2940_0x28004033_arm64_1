package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class rk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wk f431636e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(wk wkVar, Continuation continuation) {
        super(2, continuation);
        this.f431636e = wkVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rk(this.f431636e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((rk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f431635d
            r2 = 1
            y62.wk r3 = r6.f431636e
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            android.widget.FrameLayout r7 = r3.f432082s
            r1 = 0
            r4 = -1
            if (r7 == 0) goto L29
            com.tencent.mm.view.MMPAGView r5 = r3.f432083t
            int r7 = r7.indexOfChild(r5)
            if (r7 != r4) goto L29
            r1 = r2
        L29:
            if (r1 == 0) goto L5c
            android.widget.FrameLayout$LayoutParams r7 = new android.widget.FrameLayout$LayoutParams
            r7.<init>(r4, r4)
            com.tencent.mm.view.MMPAGView r1 = r3.f432083t
            if (r1 != 0) goto L35
            goto L38
        L35:
            r1.setLayoutParams(r7)
        L38:
            com.tencent.mm.view.MMPAGView r7 = r3.f432083t
            if (r7 == 0) goto L4b
            hd2.t r1 = hd2.t.f260675a
            hd2.h r4 = hd2.h.f260637q
            r6.f431635d = r2
            java.lang.Object r7 = r1.d(r4, r7, r6)
            if (r7 != r0) goto L49
            return r0
        L49:
            oh5.f0 r7 = (oh5.f0) r7
        L4b:
            android.widget.FrameLayout r7 = r3.f432082s
            if (r7 == 0) goto L54
            com.tencent.mm.view.MMPAGView r0 = r3.f432083t
            r7.addView(r0)
        L54:
            android.widget.FrameLayout r7 = r3.f432082s
            if (r7 != 0) goto L59
            goto L5c
        L59:
            r7.setClickable(r2)
        L5c:
            com.tencent.mm.view.MMPAGView r7 = r3.f432083t
            if (r7 != 0) goto L61
            goto L66
        L61:
            r0 = 0
            r7.setProgress(r0)
        L66:
            com.tencent.mm.view.MMPAGView r7 = r3.f432083t
            if (r7 == 0) goto L6d
            r7.d()
        L6d:
            com.tencent.mm.view.MMPAGView r7 = r3.f432083t
            if (r7 == 0) goto L74
            r7.g()
        L74:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.rk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
