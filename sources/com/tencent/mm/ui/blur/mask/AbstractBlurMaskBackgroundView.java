package com.tencent.mm.ui.blur.mask;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import zw4.a;
import zw4.e;
import zw4.h;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003J\b\u0010\u0005\u001a\u00020\u0004H\u0016R$\u0010\f\u001a\u0004\u0018\u00018\u00008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0016@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/ui/blur/mask/AbstractBlurMaskBackgroundView;", "CACHE", "Landroid/widget/FrameLayout;", "Lzw4/e;", "Lzw4/h;", "getViewPosition", "d", "Ljava/lang/Object;", "getRenderCache", "()Ljava/lang/Object;", "setRenderCache", "(Ljava/lang/Object;)V", "renderCache", "", "value", "e", "Z", "isCacheEnabled", "()Z", "setCacheEnabled", "(Z)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public abstract class AbstractBlurMaskBackgroundView<CACHE> extends FrameLayout implements e {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Object renderCache;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean isCacheEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractBlurMaskBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        o.g(context, "context");
    }

    public abstract void b();

    public abstract void c();

    public abstract void d(Canvas canvas, l lVar);

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (this.isCacheEnabled) {
            d(canvas, new a(this));
        } else {
            super.dispatchDraw(canvas);
        }
    }

    @Override // zw4.e
    public CACHE getRenderCache() {
        return (CACHE) this.renderCache;
    }

    @Override // zw4.e
    public h getViewPosition() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        return new h(iArr[0], iArr[1], getWidth(), getHeight());
    }

    public void setCacheEnabled(boolean z16) {
        this.isCacheEnabled = z16;
        if (z16) {
            b();
        } else {
            c();
        }
    }

    public void setRenderCache(CACHE cache) {
        this.renderCache = cache;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractBlurMaskBackgroundView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0, 8, null);
        o.g(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractBlurMaskBackgroundView(Context context, AttributeSet attributeSet, int i16, int i17, int i18, i iVar) {
        attributeSet = (i18 & 2) != 0 ? null : attributeSet;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        o.g(context, "context");
        super(context, attributeSet, i16, i17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBlurMaskBackgroundView(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        o.g(context, "context");
    }
}
