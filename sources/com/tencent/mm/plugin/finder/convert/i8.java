package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.widget.LinearLayout;

/* loaded from: classes2.dex */
public final class i8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f97993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f97994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f97995f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f97996g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f97997h;

    public i8(MotionEvent motionEvent, LinearLayout linearLayout, od odVar, int i16, int i17) {
        this.f97993d = motionEvent;
        this.f97994e = linearLayout;
        this.f97995f = odVar;
        this.f97996g = i16;
        this.f97997h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MotionEvent motionEvent = this.f97993d;
        if (motionEvent != null) {
            LinearLayout linearLayout = this.f97994e;
            linearLayout.setTranslationX(0.0f);
            linearLayout.setTranslationY(0.0f);
            od odVar = this.f97995f;
            linearLayout.getLocationInWindow(odVar.F);
            float rawX = motionEvent.getRawX();
            int[] iArr = odVar.F;
            linearLayout.setTranslationX(((rawX - iArr[0]) - (linearLayout.getWidth() / 2)) + this.f97996g);
            linearLayout.setTranslationY(((motionEvent.getRawY() - iArr[1]) - (linearLayout.getHeight() / 2)) + this.f97997h);
        }
    }
}
