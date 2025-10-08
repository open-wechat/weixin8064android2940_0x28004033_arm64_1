package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import s9.d;
import s9.i;
import s9.j;

/* loaded from: classes12.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements j {
    public final d D;

    public CircularRevealCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.D = new d(this);
    }

    @Override // s9.j
    public void a() {
        this.D.getClass();
    }

    @Override // s9.c
    public void b(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // s9.c
    public boolean c() {
        return super.isOpaque();
    }

    @Override // s9.j
    public void d() {
        this.D.getClass();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        d dVar = this.D;
        if (dVar != null) {
            dVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.D.f354035e;
    }

    @Override // s9.j
    public int getCircularRevealScrimColor() {
        return this.D.b();
    }

    @Override // s9.j
    public i getRevealInfo() {
        return this.D.c();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        d dVar = this.D;
        return dVar != null ? dVar.d() : super.isOpaque();
    }

    @Override // s9.j
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.D.e(drawable);
    }

    @Override // s9.j
    public void setCircularRevealScrimColor(int i16) {
        this.D.f(i16);
    }

    @Override // s9.j
    public void setRevealInfo(i iVar) {
        this.D.g(iVar);
    }
}
