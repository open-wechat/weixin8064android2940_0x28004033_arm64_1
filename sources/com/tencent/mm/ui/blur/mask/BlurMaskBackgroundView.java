package com.tencent.mm.ui.blur.mask;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.util.AttributeSet;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import zw4.h;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/ui/blur/mask/BlurMaskBackgroundView;", "Lcom/tencent/mm/ui/blur/mask/AbstractBlurMaskBackgroundView;", "Landroid/graphics/RenderNode;", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class BlurMaskBackgroundView extends AbstractBlurMaskBackgroundView<RenderNode> {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlurMaskBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.ui.blur.mask.AbstractBlurMaskBackgroundView
    public void b() {
        if (getRenderCache() != null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        setRenderCache(new RenderNode("BlurMaskBackground"));
    }

    @Override // com.tencent.mm.ui.blur.mask.AbstractBlurMaskBackgroundView
    public void c() {
        if (Build.VERSION.SDK_INT >= 29) {
            RenderNode renderCache = getRenderCache();
            if (renderCache != null) {
                renderCache.discardDisplayList();
            }
            setRenderCache(null);
        }
    }

    @Override // com.tencent.mm.ui.blur.mask.AbstractBlurMaskBackgroundView
    public void d(Canvas canvas, l drawOrigin) {
        o.g(canvas, "canvas");
        o.g(drawOrigin, "drawOrigin");
        if (!this.isCacheEnabled || !canvas.isHardwareAccelerated() || Build.VERSION.SDK_INT < 31) {
            drawOrigin.invoke(canvas);
            return;
        }
        if (getRenderCache() == null) {
            setRenderCache(new RenderNode("BlurMaskBackground"));
        }
        RenderNode renderCache = getRenderCache();
        o.d(renderCache);
        RenderNode renderNode = renderCache;
        h viewPosition = getViewPosition();
        renderNode.setPosition(0, 0, viewPosition.f447804c, viewPosition.f447805d);
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        o.f(recordingCanvasBeginRecording, "beginRecording(...)");
        drawOrigin.invoke(recordingCanvasBeginRecording);
        renderNode.endRecording();
        canvas.drawRenderNode(renderNode);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlurMaskBackgroundView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0, 8, null);
        o.g(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BlurMaskBackgroundView(Context context, AttributeSet attributeSet, int i16, int i17, int i18, i iVar) {
        attributeSet = (i18 & 2) != 0 ? null : attributeSet;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        o.g(context, "context");
        super(context, attributeSet, i16, i17);
    }
}
