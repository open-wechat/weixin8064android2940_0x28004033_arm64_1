package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import s9.d;
import s9.i;
import s9.j;

/* loaded from: classes12.dex */
public class CircularRevealRelativeLayout extends RelativeLayout implements j {

    /* renamed from: d, reason: collision with root package name */
    public final d f26120d;

    public CircularRevealRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26120d = new d(this);
    }

    @Override // s9.j
    public void a() {
        this.f26120d.getClass();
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
        this.f26120d.getClass();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        d dVar = this.f26120d;
        if (dVar != null) {
            dVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f26120d.f354035e;
    }

    @Override // s9.j
    public int getCircularRevealScrimColor() {
        return this.f26120d.b();
    }

    @Override // s9.j
    public i getRevealInfo() {
        return this.f26120d.c();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        d dVar = this.f26120d;
        return dVar != null ? dVar.d() : super.isOpaque();
    }

    @Override // s9.j
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f26120d.e(drawable);
    }

    @Override // s9.j
    public void setCircularRevealScrimColor(int i16) {
        this.f26120d.f(i16);
    }

    @Override // s9.j
    public void setRevealInfo(i iVar) {
        this.f26120d.g(iVar);
    }
}
