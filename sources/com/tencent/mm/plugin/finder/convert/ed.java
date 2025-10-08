package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class ed implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f97695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f97696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f97697f;

    public ed(MotionEvent motionEvent, FrameLayout frameLayout, od odVar) {
        this.f97695d = motionEvent;
        this.f97696e = frameLayout;
        this.f97697f = odVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MotionEvent motionEvent = this.f97695d;
        if (motionEvent != null) {
            FrameLayout frameLayout = this.f97696e;
            frameLayout.setTranslationX(0.0f);
            frameLayout.setTranslationY(0.0f);
            od odVar = this.f97697f;
            frameLayout.getLocationInWindow(odVar.F);
            float rawX = motionEvent.getRawX();
            int[] iArr = odVar.F;
            frameLayout.setTranslationX((rawX - iArr[0]) - (frameLayout.getWidth() / 2));
            frameLayout.setTranslationY((motionEvent.getRawY() - iArr[1]) - (frameLayout.getHeight() / 2));
        }
    }
}
