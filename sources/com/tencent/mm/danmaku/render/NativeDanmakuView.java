package com.tencent.mm.danmaku.render;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import uo.e;
import wo.h;
import wo.j;
import wo.k;

/* loaded from: classes14.dex */
public class NativeDanmakuView extends FrameLayout {

    /* renamed from: d */
    public j f61777d;

    /* renamed from: e */
    public e f61778e;

    /* renamed from: f */
    public Paint f61779f;

    public NativeDanmakuView(Context context) {
        super(context);
        this.f61778e = null;
        this.f61779f = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        e eVar = this.f61778e;
        if (!((eVar == null || eVar.f374550a == null) ? false : true)) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        if (this.f61779f == null) {
            Paint paint = new Paint(1);
            this.f61779f = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        e eVar2 = this.f61778e;
        canvas.drawBitmap(eVar2.f374550a, eVar2.f374551b, eVar2.f374552c, this.f61779f);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j jVar = this.f61777d;
        if (jVar != null) {
            ((k) jVar).c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.f61777d;
        if (jVar != null) {
            k kVar = (k) jVar;
            h hVar = kVar.f394069e;
            if (hVar != null) {
                ((to.j) hVar).m();
            }
            kVar.f394068d = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        j jVar = this.f61777d;
        if (jVar != null) {
            ((k) jVar).getClass();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        j jVar = this.f61777d;
        if (jVar != null) {
            ((k) jVar).c();
        }
    }

    public void setDrawMask(e eVar) {
        this.f61778e = eVar;
    }

    public NativeDanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61778e = null;
        this.f61779f = null;
    }

    public NativeDanmakuView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f61778e = null;
        this.f61779f = null;
    }
}
