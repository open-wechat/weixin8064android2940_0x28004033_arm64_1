package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\u000b\u00a2\u0006\u0004\b$\u0010%R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\"\u0010\u001e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/ui/FrostedContentView;", "Lcom/tencent/mm/ui/LayoutListenerView;", "", "value", "f", "Z", "getFrostedEnabled", "()Z", "setFrostedEnabled", "(Z)V", "frostedEnabled", "", "g", "I", "getBlurRadius", "()I", "setBlurRadius", "(I)V", "blurRadius", "h", "getFrostedColor", "setFrostedColor", "frostedColor", "i", "getTopBlurAreaHeight", "setTopBlurAreaHeight", "topBlurAreaHeight", "m", "getBottomBlurAreaHeight", "setBottomBlurAreaHeight", "bottomBlurAreaHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FrostedContentView extends LayoutListenerView {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f185132u = 0;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean frostedEnabled;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int blurRadius;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int frostedColor;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int topBlurAreaHeight;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int bottomBlurAreaHeight;

    /* renamed from: n, reason: collision with root package name */
    public RenderNode f185138n;

    /* renamed from: o, reason: collision with root package name */
    public RenderNode f185139o;

    /* renamed from: p, reason: collision with root package name */
    public RenderNode f185140p;

    /* renamed from: q, reason: collision with root package name */
    public int f185141q;

    /* renamed from: r, reason: collision with root package name */
    public int f185142r;

    /* renamed from: s, reason: collision with root package name */
    public int f185143s;

    /* renamed from: t, reason: collision with root package name */
    public int f185144t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrostedContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void a(boolean z16, int i16) {
        setFrostedEnabled(z16);
        this.blurRadius = 50;
        this.frostedColor = is4.a.d(getContext(), R.color.agj);
        this.topBlurAreaHeight = 0;
        if (i16 <= 0) {
            i16 = ((int) (is4.a.f(getContext(), R.dimen.f36442b2) * is4.a.m(getContext()))) + nk.c(getContext());
        }
        this.bottomBlurAreaHeight = i16;
        postInvalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (Build.VERSION.SDK_INT < 31 || !this.frostedEnabled || !canvas.isHardwareAccelerated()) {
            this.f185138n = null;
            this.f185139o = null;
            this.f185140p = null;
            super.dispatchDraw(canvas);
            return;
        }
        if (this.f185138n == null || this.f185139o == null || this.f185140p == null || getMeasuredWidth() != this.f185141q || getMeasuredHeight() != this.f185142r || this.topBlurAreaHeight != this.f185143s || this.bottomBlurAreaHeight != this.f185144t) {
            this.f185141q = getMeasuredWidth();
            this.f185142r = getMeasuredHeight();
            this.f185143s = this.topBlurAreaHeight;
            this.f185144t = this.bottomBlurAreaHeight;
            this.f185140p = new RenderNode("content");
            this.f185138n = new RenderNode("topBlur");
            this.f185139o = new RenderNode("bottomBlur");
        }
        RenderNode renderNode = this.f185140p;
        if (renderNode == null) {
            super.dispatchDraw(canvas);
            return;
        }
        RenderNode renderNode2 = this.f185138n;
        if (renderNode2 == null) {
            super.dispatchDraw(canvas);
            return;
        }
        RenderNode renderNode3 = this.f185139o;
        if (renderNode3 == null) {
            super.dispatchDraw(canvas);
            return;
        }
        renderNode.setPosition(0, 0, getMeasuredWidth(), getMeasuredHeight());
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        kotlin.jvm.internal.o.f(recordingCanvasBeginRecording, "beginRecording(...)");
        super.dispatchDraw(recordingCanvasBeginRecording);
        int measuredWidth = getMeasuredWidth();
        int i16 = this.topBlurAreaHeight;
        int measuredHeight = getMeasuredHeight() - this.bottomBlurAreaHeight;
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        recordingCanvasBeginRecording.save();
        recordingCanvasBeginRecording.clipRect(0, 0, measuredWidth, i16);
        recordingCanvasBeginRecording.drawColor(this.frostedColor);
        recordingCanvasBeginRecording.restore();
        recordingCanvasBeginRecording.save();
        recordingCanvasBeginRecording.clipRect(0, measuredHeight, measuredWidth2, measuredHeight2);
        recordingCanvasBeginRecording.drawColor(this.frostedColor);
        recordingCanvasBeginRecording.restore();
        renderNode.endRecording();
        canvas.drawRenderNode(renderNode);
        int i17 = this.blurRadius;
        if (i17 > 0) {
            if (this.topBlurAreaHeight > 0) {
                renderNode2.setRenderEffect(RenderEffect.createBlurEffect(i17, i17, Shader.TileMode.CLAMP));
                renderNode2.setPosition(0, 0, measuredWidth, i16);
                RecordingCanvas recordingCanvasBeginRecording2 = renderNode2.beginRecording();
                kotlin.jvm.internal.o.f(recordingCanvasBeginRecording2, "beginRecording(...)");
                float f16 = 0.0f - 0;
                recordingCanvasBeginRecording2.translate(f16, f16);
                recordingCanvasBeginRecording2.drawRenderNode(renderNode);
                renderNode2.endRecording();
                canvas.drawRenderNode(renderNode2);
            }
            if (this.bottomBlurAreaHeight > 0) {
                int i18 = this.blurRadius;
                renderNode3.setRenderEffect(RenderEffect.createBlurEffect(i18, i18, Shader.TileMode.CLAMP));
                renderNode3.setPosition(0, measuredHeight, measuredWidth2, measuredHeight2);
                RecordingCanvas recordingCanvasBeginRecording3 = renderNode3.beginRecording();
                kotlin.jvm.internal.o.f(recordingCanvasBeginRecording3, "beginRecording(...)");
                recordingCanvasBeginRecording3.translate(0.0f - 0, 0.0f - measuredHeight);
                recordingCanvasBeginRecording3.drawRenderNode(renderNode);
                renderNode3.endRecording();
                canvas.drawRenderNode(renderNode3);
            }
        }
    }

    public final int getBlurRadius() {
        return this.blurRadius;
    }

    public final int getBottomBlurAreaHeight() {
        return this.bottomBlurAreaHeight;
    }

    public final int getFrostedColor() {
        return this.frostedColor;
    }

    public final boolean getFrostedEnabled() {
        return this.frostedEnabled;
    }

    public final int getTopBlurAreaHeight() {
        return this.topBlurAreaHeight;
    }

    @Override // com.tencent.mm.ui.LayoutListenerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f185138n = null;
        this.f185139o = null;
        this.f185140p = null;
        super.onDetachedFromWindow();
    }

    public final void setBlurRadius(int i16) {
        this.blurRadius = i16;
    }

    public final void setBottomBlurAreaHeight(int i16) {
        this.bottomBlurAreaHeight = i16;
    }

    public final void setFrostedColor(int i16) {
        this.frostedColor = i16;
    }

    public final void setFrostedEnabled(boolean z16) {
        if (this.frostedEnabled != z16) {
            if (!z16 || Build.VERSION.SDK_INT >= 31) {
                this.frostedEnabled = z16;
                if (!z16) {
                    this.f185138n = null;
                    this.f185139o = null;
                    this.f185140p = null;
                }
                postInvalidate();
            }
        }
    }

    public final void setTopBlurAreaHeight(int i16) {
        this.topBlurAreaHeight = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrostedContentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
