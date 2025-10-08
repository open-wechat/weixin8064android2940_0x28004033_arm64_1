package com.tencent.mm.ui.tools;

import android.view.View;

/* loaded from: classes13.dex */
public class g4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f197134d = true;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMGestureGallery f197135e;

    public g4(MMGestureGallery mMGestureGallery) {
        this.f197135e = mMGestureGallery;
    }

    public final void a() {
        b();
        d5 d5Var = this.f197135e.f196839m;
        d5Var.f197080b = 0L;
        d5Var.sendEmptyMessageDelayed(2, 500L);
    }

    public final void b() {
        this.f197135e.f196839m.removeMessages(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0406  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r17, android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 1449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.g4.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
