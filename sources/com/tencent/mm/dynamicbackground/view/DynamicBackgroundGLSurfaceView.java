package com.tencent.mm.dynamicbackground.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kp.h;
import lp.f;
import lp.i;
import lp.k;
import lp.s;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u001d\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView;", "Lcom/tencent/mm/dynamicbackground/view/GameGLSurfaceView;", "", "show", "Loh5/f0;", "setShowGradientView", "Landroid/view/View;", "gradientColorBackgroundView", "setGradientBackgroundView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "lp/f", "lp/g", "dynamicbg_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class DynamicBackgroundGLSurfaceView extends GameGLSurfaceView {

    /* renamed from: t, reason: collision with root package name */
    public final f f61782t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicBackgroundGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.h(context, "context");
        setEGLContextClientVersion(2);
        setEGLConfigChooser(new k(this, 8, 8, 8, 8, 16, 8));
        setPreserveEGLContextOnPause(true);
        f fVar = new f(context);
        this.f61782t = fVar;
        setRenderer(fVar);
        s sVar = new s(this.f61785e);
        this.f61786f = sVar;
        sVar.f298990e = new i(this);
        sVar.start();
        getHolder().setFormat(-3);
        fVar.f298964i = this;
    }

    public void c() {
        h.b("MicroMsg.GameGLSurfaceView", "onResume", new Object[0]);
        s sVar = this.f61786f;
        if (sVar.f298991f.isAlive()) {
            sVar.f298992g.sendEmptyMessage(3);
        }
    }

    @Override // com.tencent.mm.dynamicbackground.view.GameGLSurfaceView, android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo onAttachedToWindow", new Object[0]);
    }

    @Override // com.tencent.mm.dynamicbackground.view.GameGLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo onDetachedFromWindow", new Object[0]);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int i16) {
        o.h(changedView, "changedView");
        super.onVisibilityChanged(changedView, i16);
        h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo onVisibilityChanged: %d", Integer.valueOf(i16));
    }

    public final void setGradientBackgroundView(View gradientColorBackgroundView) {
        o.h(gradientColorBackgroundView, "gradientColorBackgroundView");
        f fVar = this.f61782t;
        if (fVar != null) {
            fVar.f298960e = gradientColorBackgroundView;
        }
    }

    public final void setShowGradientView(boolean z16) {
        f fVar = this.f61782t;
        if (fVar != null) {
            fVar.f298961f = z16;
            if (z16) {
                return;
            }
            fVar.f298963h = false;
        }
    }

    @Override // com.tencent.mm.dynamicbackground.view.GameGLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        super.surfaceCreated(surfaceHolder);
        h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo surfaceCreated", new Object[0]);
    }

    @Override // com.tencent.mm.dynamicbackground.view.GameGLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        super.surfaceDestroyed(surfaceHolder);
        h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo surfaceDestroyed", new Object[0]);
        f fVar = this.f61782t;
        if (fVar != null) {
            fVar.f298962g = false;
        }
    }
}
