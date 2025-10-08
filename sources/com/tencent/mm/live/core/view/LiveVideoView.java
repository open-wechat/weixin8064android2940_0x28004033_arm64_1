package com.tencent.mm.live.core.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.rtmp.ui.TXCloudVideoView;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\"\u0010\f\u001a\u00020\n2\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bJ\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\tH\u0016R\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/live/core/view/LiveVideoView;", "Lcom/tencent/rtmp/ui/TXCloudVideoView;", "", "getSurfaceFormat", "Landroid/view/TextureView;", "getVideoView", "Landroid/view/SurfaceView;", "getSurfaceView", "Lkotlin/Function2;", "", "Loh5/f0;", "callback", "setPreviewTouchListener", "alpha", "setAlpha", "Lcom/tencent/mm/live/core/view/DebugCanvasView;", "f", "Lcom/tencent/mm/live/core/view/DebugCanvasView;", "getDebugCanvasView", "()Lcom/tencent/mm/live/core/view/DebugCanvasView;", "setDebugCanvasView", "(Lcom/tencent/mm/live/core/view/DebugCanvasView;)V", "debugCanvasView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class LiveVideoView extends TXCloudVideoView {

    /* renamed from: d */
    public long f64621d;

    /* renamed from: e */
    public p f64622e;

    /* renamed from: f, reason: from kotlin metadata */
    public DebugCanvasView debugCanvasView;

    /* renamed from: g */
    public SurfaceView f64624g;

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveVideoView(Context context) {
        o.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        o.f(applicationContext, "getApplicationContext(...)");
        this(applicationContext, null);
    }

    private final int getSurfaceFormat() {
        return (getContext().getResources().getConfiguration().orientation != 2 || oj.A() || oj.Q()) ? -3 : -1;
    }

    public final SurfaceView a(boolean z16) {
        View view;
        StringBuilder sb6 = new StringBuilder("[useSurfaceView] hasSurfaceView=");
        sb6.append(this.f64624g != null);
        sb6.append(" isTransparent=");
        sb6.append(z16);
        m2.j("LiveVideoView", sb6.toString(), null);
        SurfaceView finderLiveSurfaceView = this.f64624g;
        if (finderLiveSurfaceView == null) {
            finderLiveSurfaceView = new FinderLiveSurfaceView(getContext());
            if (z16) {
                if (Build.VERSION.SDK_INT >= 26) {
                    finderLiveSurfaceView.getHolder().setFormat(getSurfaceFormat());
                }
                finderLiveSurfaceView.setAlpha(0.0f);
            } else {
                finderLiveSurfaceView.setAlpha(1.0f);
            }
        }
        removeView(getVideoView());
        if (!o.b(finderLiveSurfaceView, this.f64624g) && (view = this.f64624g) != null) {
            removeView(view);
        }
        if (indexOfChild(finderLiveSurfaceView) < 0) {
            ViewGroup.LayoutParams layoutParams = finderLiveSurfaceView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            addView(finderLiveSurfaceView, layoutParams);
        }
        this.f64624g = finderLiveSurfaceView;
        setAlpha(1.0f);
        return finderLiveSurfaceView;
    }

    @Override // com.tencent.rtmp.ui.TXCloudVideoView
    public void addVideoView(TextureView textureView) {
        StringBuilder sb6 = new StringBuilder("addVideoView(");
        sb6.append(hashCode());
        sb6.append(") TextureView:");
        sb6.append(textureView != null ? textureView.hashCode() : 0);
        m2.j("LiveVideoView", sb6.toString(), null);
        super.addVideoView(textureView);
    }

    public final DebugCanvasView getDebugCanvasView() {
        return this.debugCanvasView;
    }

    @Override // com.tencent.rtmp.ui.TXCloudVideoView
    /* renamed from: getSurfaceView, reason: from getter */
    public SurfaceView getF64624g() {
        return this.f64624g;
    }

    @Override // com.tencent.rtmp.ui.TXCloudVideoView
    public TextureView getVideoView() {
        if (this.f64624g != null) {
            return null;
        }
        return super.getVideoView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        m2.j("LiveVideoView", "onAttachedToWindow(" + hashCode() + ")!", null);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m2.j("LiveVideoView", "onDetachedFromWindow(" + hashCode() + ")!", null);
        super.onDetachedFromWindow();
    }

    @Override // com.tencent.rtmp.ui.TXCloudVideoView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p pVar;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.f64622e == null) {
            return zOnTouchEvent;
        }
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f64621d = System.currentTimeMillis();
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            if (this.f64621d > 0 && System.currentTimeMillis() - this.f64621d <= ViewConfiguration.getTapTimeout() && (pVar = this.f64622e) != null) {
                pVar.invoke(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
            }
            this.f64621d = -1L;
        }
        return true;
    }

    @Override // com.tencent.rtmp.ui.TXCloudVideoView
    public void removeVideoView() {
        m2.j("LiveVideoView", "removeVideoView(" + hashCode() + ")!", null);
        super.removeVideoView();
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        StringBuilder sb6 = new StringBuilder("setAlpha(");
        sb6.append(hashCode());
        sb6.append(") alpha:");
        sb6.append(f16);
        sb6.append(" isUseSurfaceView=");
        sb6.append(this.f64624g != null);
        m2.j("LiveVideoView", sb6.toString(), null);
        if (this.f64624g != null) {
            super.setAlpha(1.0f);
        } else {
            super.setAlpha(f16);
        }
    }

    public final void setDebugCanvasView(DebugCanvasView debugCanvasView) {
        o.g(debugCanvasView, "<set-?>");
        this.debugCanvasView = debugCanvasView;
    }

    public final void setPreviewTouchListener(p pVar) {
        this.f64622e = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVideoView(Context context, AttributeSet attributeSet) {
        super(context.getApplicationContext(), attributeSet);
        o.g(context, "context");
        this.f64621d = -1L;
        this.debugCanvasView = new DebugCanvasView(getContext());
        this.f64624g = super.getF64624g();
    }
}
