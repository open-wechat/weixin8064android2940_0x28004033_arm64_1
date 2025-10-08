package com.tencent.mm.memory.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.memory.l;
import com.tencent.mm.memory.r;
import qn0.a;

/* loaded from: classes4.dex */
public class PictureView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public l f64974d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f64975e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f64976f;

    public PictureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64974d = null;
        this.f64975e = false;
        this.f64976f = new a(this);
    }

    public static void a(PictureView pictureView) {
        l lVar = pictureView.f64974d;
        if (lVar != null) {
            lVar.b();
        }
        pictureView.f64974d = null;
        super.setImageDrawable(null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f64976f);
        if (this.f64975e) {
            return;
        }
        this.f64975e = true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f64975e) {
            this.f64975e = false;
            Runnable runnable = this.f64976f;
            removeCallbacks(runnable);
            postDelayed(runnable, 500L);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        removeCallbacks(this.f64976f);
        if (this.f64975e) {
            return;
        }
        this.f64975e = true;
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f64975e) {
            this.f64975e = false;
            Runnable runnable = this.f64976f;
            removeCallbacks(runnable);
            postDelayed(runnable, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        removeCallbacks(this.f64976f);
        if (drawable == 0 || drawable.equals(this.f64974d)) {
            return;
        }
        l lVar = this.f64974d;
        if (lVar != null) {
            lVar.b();
        }
        boolean z16 = drawable instanceof l;
        if (z16) {
            this.f64974d = (l) drawable;
        } else {
            this.f64974d = null;
        }
        if (z16) {
            ((l) drawable).a();
        }
        super.setImageDrawable(drawable);
    }

    public void setReleasableBitmap(r rVar) {
        if (rVar == null || rVar.equals(this.f64974d)) {
            return;
        }
        setImageBitmap(rVar.f64962d);
        this.f64974d = rVar;
        rVar.a();
    }

    public PictureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64974d = null;
        this.f64975e = false;
        this.f64976f = new a(this);
    }
}
