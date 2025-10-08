package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eB#\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u00a2\u0006\u0004\b\u001d\u0010 R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCommentRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "", "c2", "I", "getCropTopLength", "()I", "setCropTopLength", "(I)V", "cropTopLength", "d2", "getFadeLength", "setFadeLength", "fadeLength", "Landroid/graphics/Paint;", "e2", "Loh5/g;", "getPaint", "()Landroid/graphics/Paint;", "paint", "Landroid/graphics/Rect;", "f2", "getGradientRectTop", "()Landroid/graphics/Rect;", "gradientRectTop", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCommentRecyclerView extends WxRecyclerView {

    /* renamed from: g2, reason: collision with root package name */
    public static final int[] f109489g2 = {0, -16777216};

    /* renamed from: c2, reason: collision with root package name and from kotlin metadata */
    public int cropTopLength;

    /* renamed from: d2, reason: collision with root package name and from kotlin metadata */
    public int fadeLength;

    /* renamed from: e2, reason: collision with root package name and from kotlin metadata */
    public final oh5.g paint;

    /* renamed from: f2, reason: collision with root package name and from kotlin metadata */
    public final oh5.g gradientRectTop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCommentRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.cropTopLength = -1;
        this.fadeLength = -1;
        this.paint = oh5.h.a(u5.f110309d);
        this.gradientRectTop = oh5.h.a(t5.f110291d);
    }

    private final Rect getGradientRectTop() {
        return (Rect) this.gradientRectTop.getValue();
    }

    private final Paint getPaint() {
        return (Paint) this.paint.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (this.cropTopLength <= 0 || this.fadeLength <= 0) {
            super.dispatchDraw(canvas);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop() + this.cropTopLength;
        int width = getWidth() - getPaddingRight();
        int i16 = this.fadeLength + paddingTop;
        getGradientRectTop().set(paddingLeft, paddingTop, width, i16);
        float f16 = paddingLeft;
        getPaint().setShader(new LinearGradient(f16, paddingTop, f16, i16, f109489g2, (float[]) null, Shader.TileMode.CLAMP));
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.dispatchDraw(canvas);
        canvas.drawRect(getGradientRectTop(), getPaint());
        canvas.restoreToCount(iSaveLayer);
    }

    public final int getCropTopLength() {
        return this.cropTopLength;
    }

    public final int getFadeLength() {
        return this.fadeLength;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas c16) {
        kotlin.jvm.internal.o.g(c16, "c");
        super.onDraw(c16);
        if (this.cropTopLength > 0) {
            c16.clipRect(new Rect(0, this.cropTopLength, getWidth(), getHeight()));
        }
    }

    public final void setCropTopLength(int i16) {
        this.cropTopLength = i16;
    }

    public final void setFadeLength(int i16) {
        this.fadeLength = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCommentRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.cropTopLength = -1;
        this.fadeLength = -1;
        this.paint = oh5.h.a(u5.f110309d);
        this.gradientRectTop = oh5.h.a(t5.f110291d);
    }
}
