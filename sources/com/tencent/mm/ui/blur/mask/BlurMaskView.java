package com.tencent.mm.ui.blur.mask;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import zw4.e;
import zw4.f;
import zw4.g;
import zw4.h;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/ui/blur/mask/BlurMaskView;", "Lcom/tencent/mm/ui/blur/mask/AbstractBlurMaskView;", "Landroid/graphics/RenderNode;", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class BlurMaskView extends AbstractBlurMaskView<RenderNode> {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlurMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.blur.mask.AbstractBlurMaskView
    public void b() {
        if (getBlurRenderer() != null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        setBlurRenderer(new g());
    }

    @Override // com.tencent.mm.ui.blur.mask.AbstractBlurMaskView
    public void c(Canvas canvas, l drawOrigin) {
        o.g(canvas, "canvas");
        o.g(drawOrigin, "drawOrigin");
        f blurRenderer = getBlurRenderer();
        o.d(blurRenderer);
        e blurBackground = getBlurBackground();
        o.d(blurBackground);
        g gVar = (g) blurRenderer;
        if (gVar.f447801a == null) {
            gVar.f447801a = new RenderNode("Blur");
        }
        RenderNode renderNode = gVar.f447801a;
        o.d(renderNode);
        Object renderCache = blurBackground.getRenderCache();
        o.d(renderCache);
        h viewPosition = getViewPosition();
        h viewPosition2 = blurBackground.getViewPosition();
        renderNode.setPosition(0, 0, viewPosition2.f447804c, viewPosition2.f447805d);
        int i16 = viewPosition.f447802a - viewPosition2.f447802a;
        int i17 = viewPosition.f447803b - viewPosition2.f447803b;
        float f16 = -i16;
        float f17 = -i17;
        renderNode.setPivotX((viewPosition.f447804c / 2.0f) - f16);
        renderNode.setPivotY((viewPosition.f447805d / 2.0f) - f17);
        renderNode.setTranslationX(f16);
        renderNode.setTranslationY(f17);
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        o.f(recordingCanvasBeginRecording, "beginRecording(...)");
        recordingCanvasBeginRecording.drawRenderNode((RenderNode) renderCache);
        float blurRadius = getBlurRadius();
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, Shader.TileMode.CLAMP);
        o.f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
        renderNode.setRenderEffect(renderEffectCreateBlurEffect);
        renderNode.endRecording();
        int overlayColor = getOverlayColor();
        canvas.drawRenderNode(renderNode);
        if (overlayColor != 0) {
            canvas.drawColor(overlayColor);
        }
        drawOrigin.invoke(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlurMaskView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0, 8, null);
        o.g(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BlurMaskView(Context context, AttributeSet attributeSet, int i16, int i17, int i18, i iVar) {
        attributeSet = (i18 & 2) != 0 ? null : attributeSet;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        o.g(context, "context");
        super(context, attributeSet, i16, i17);
    }
}
