package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public class ScanMaskView extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f149996d;

    public ScanMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Path();
        this.f149996d = 300;
    }

    public int getMaskAnimDuration() {
        return this.f149996d;
    }

    public Rect getMaskRect() {
        return null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void setMaskAnimaListener(j1 j1Var) {
    }

    public void setMaskColorRsid(int i16) {
    }

    public void setMastAnimaDuration(int i16) {
        this.f149996d = i16;
    }
}
