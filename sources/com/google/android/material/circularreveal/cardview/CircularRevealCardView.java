package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import s9.d;
import s9.i;
import s9.j;

/* loaded from: classes12.dex */
public class CircularRevealCardView extends CardView implements j {

    /* renamed from: n, reason: collision with root package name */
    public final d f26121n;

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26121n = new d(this);
    }

    @Override // s9.j
    public void a() {
        this.f26121n.getClass();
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
        this.f26121n.getClass();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        d dVar = this.f26121n;
        if (dVar != null) {
            dVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f26121n.f354035e;
    }

    @Override // s9.j
    public int getCircularRevealScrimColor() {
        return this.f26121n.b();
    }

    @Override // s9.j
    public i getRevealInfo() {
        return this.f26121n.c();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        d dVar = this.f26121n;
        return dVar != null ? dVar.d() : super.isOpaque();
    }

    @Override // s9.j
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f26121n.e(drawable);
    }

    @Override // s9.j
    public void setCircularRevealScrimColor(int i16) {
        this.f26121n.f(i16);
    }

    @Override // s9.j
    public void setRevealInfo(i iVar) {
        this.f26121n.g(iVar);
    }
}
