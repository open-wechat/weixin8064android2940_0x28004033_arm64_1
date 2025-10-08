package com.tencent.mm.ui.blur.mask;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import zw4.b;
import zw4.c;
import zw4.d;
import zw4.e;
import zw4.f;
import zw4.g;
import zw4.h;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\"\u0010\u000e\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR0\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rR:\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*\u00a8\u0006,"}, d2 = {"Lcom/tencent/mm/ui/blur/mask/AbstractBlurMaskView;", "CACHE", "Landroid/widget/FrameLayout;", "Lzw4/d;", "Landroid/graphics/Canvas;", "Lzw4/h;", "getViewPosition", "", "d", "I", "getBlurRadius", "()I", "setBlurRadius", "(I)V", "blurRadius", "Lzw4/f;", "Landroid/graphics/RenderNode;", "e", "Lzw4/f;", "getBlurRenderer", "()Lzw4/f;", "setBlurRenderer", "(Lzw4/f;)V", "blurRenderer", "", "value", "f", "Z", "isBlurEnabled", "()Z", "setBlurEnabled", "(Z)V", "g", "getOverlayColor", "setOverlayColor", "overlayColor", "Lzw4/e;", "h", "Lzw4/e;", "getBlurBackground", "()Lzw4/e;", "setBlurBackground", "(Lzw4/e;)V", "blurBackground", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public abstract class AbstractBlurMaskView<CACHE> extends FrameLayout implements d {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int blurRadius;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public f blurRenderer;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean isBlurEnabled;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int overlayColor;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public e blurBackground;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractBlurMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        o.g(context, "context");
    }

    public abstract void b();

    public abstract void c(Canvas canvas, l lVar);

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (this.isBlurEnabled && this.blurRenderer != null && getBlurBackground() != null) {
            e blurBackground = getBlurBackground();
            o.d(blurBackground);
            if (((AbstractBlurMaskBackgroundView) blurBackground).isCacheEnabled) {
                c(canvas, new c(this));
                return;
            }
        }
        super.draw(canvas);
    }

    public e getBlurBackground() {
        return this.blurBackground;
    }

    @Override // zw4.d
    public int getBlurRadius() {
        return this.blurRadius;
    }

    public final f getBlurRenderer() {
        return this.blurRenderer;
    }

    @Override // zw4.d
    public int getOverlayColor() {
        return this.overlayColor;
    }

    @Override // zw4.d
    public h getViewPosition() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        return new h(iArr[0], iArr[1], getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBlurEnabled(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBlurEnabled(false);
    }

    public void setBlurBackground(e eVar) {
        this.blurBackground = eVar;
        invalidate();
    }

    public void setBlurEnabled(boolean z16) {
        this.isBlurEnabled = z16;
        if (z16) {
            b();
            return;
        }
        f fVar = this.blurRenderer;
        if (fVar != null) {
            g gVar = (g) fVar;
            RenderNode renderNode = gVar.f447801a;
            if (renderNode != null) {
                renderNode.discardDisplayList();
            }
            gVar.f447801a = null;
        }
        this.blurRenderer = null;
    }

    public void setBlurRadius(int i16) {
        this.blurRadius = i16;
    }

    public final void setBlurRenderer(f fVar) {
        this.blurRenderer = fVar;
    }

    public void setOverlayColor(int i16) {
        this.overlayColor = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractBlurMaskView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0, 8, null);
        o.g(context, "context");
    }

    public /* synthetic */ AbstractBlurMaskView(Context context, AttributeSet attributeSet, int i16, int i17, int i18, i iVar) {
        this(context, (i18 & 2) != 0 ? null : attributeSet, (i18 & 4) != 0 ? 0 : i16, (i18 & 8) != 0 ? 0 : i17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBlurMaskView(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        o.g(context, "context");
        this.blurRadius = 50;
        this.isBlurEnabled = true;
        setWillNotDraw(false);
        setClipToOutline(true);
        setOutlineProvider(new b(this));
    }
}
