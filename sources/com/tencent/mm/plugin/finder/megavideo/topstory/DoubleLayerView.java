package com.tencent.mm.plugin.finder.megavideo.topstory;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import we2.a;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/megavideo/topstory/DoubleLayerView;", "Landroid/view/View;", "Landroid/graphics/Matrix;", "e", "Loh5/g;", "getDefaultMatrix", "()Landroid/graphics/Matrix;", "defaultMatrix", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class DoubleLayerView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final String f113952d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g defaultMatrix;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f113954f;

    /* renamed from: g, reason: collision with root package name */
    public Matrix f113955g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f113956h;

    /* renamed from: i, reason: collision with root package name */
    public Matrix f113957i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleLayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        o.g(attributeSet, "attributeSet");
        this.f113952d = "DoubleLayerView";
        this.defaultMatrix = h.a(a.f391273d);
    }

    private final Matrix getDefaultMatrix() {
        return (Matrix) ((n) this.defaultMatrix).getValue();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.f113954f;
        if (bitmap != null) {
            Matrix defaultMatrix = this.f113955g;
            if (defaultMatrix == null) {
                defaultMatrix = getDefaultMatrix();
            }
            canvas.drawBitmap(bitmap, defaultMatrix, null);
        }
        Bitmap bitmap2 = this.f113956h;
        if (bitmap2 != null) {
            Matrix defaultMatrix2 = this.f113957i;
            if (defaultMatrix2 == null) {
                defaultMatrix2 = getDefaultMatrix();
            }
            canvas.drawBitmap(bitmap2, defaultMatrix2, null);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }
}
