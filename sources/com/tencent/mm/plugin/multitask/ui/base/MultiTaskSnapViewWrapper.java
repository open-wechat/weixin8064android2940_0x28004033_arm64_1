package com.tencent.mm.plugin.multitask.ui.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.ui.nk;
import j93.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019B#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u0018\u0010\u001cJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\u000b\u001a\u00020\nH\u0016R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/plugin/multitask/ui/base/MultiTaskSnapViewWrapper;", "Landroid/widget/FrameLayout;", "Lj93/a;", "Landroid/graphics/Bitmap;", "bitmap", "Loh5/f0;", "setBitmap", "", "isFullScreen", "setFullScreen", "Landroid/view/View;", "getView", "Lcom/tencent/mm/plugin/multitask/ui/base/MultiTaskSnapView;", "d", "Lcom/tencent/mm/plugin/multitask/ui/base/MultiTaskSnapView;", "getSnapView", "()Lcom/tencent/mm/plugin/multitask/ui/base/MultiTaskSnapView;", "setSnapView", "(Lcom/tencent/mm/plugin/multitask/ui/base/MultiTaskSnapView;)V", "snapView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class MultiTaskSnapViewWrapper extends FrameLayout implements a {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public MultiTaskSnapView snapView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTaskSnapViewWrapper(Context context) {
        super(context);
        o.g(context, "context");
        a();
    }

    public final void a() {
        MultiTaskSnapView multiTaskSnapView = new MultiTaskSnapView(getContext());
        this.snapView = multiTaskSnapView;
        addView(multiTaskSnapView);
        MultiTaskSnapView multiTaskSnapView2 = this.snapView;
        if (multiTaskSnapView2 == null) {
            return;
        }
        multiTaskSnapView2.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final MultiTaskSnapView getSnapView() {
        return this.snapView;
    }

    @Override // j93.a
    public View getView() {
        return this;
    }

    @Override // j93.a
    public void setBitmap(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 1.0f);
        MultiTaskSnapView multiTaskSnapView = this.snapView;
        if (multiTaskSnapView != null) {
            multiTaskSnapView.setImageMatrix(matrix);
        }
        MultiTaskSnapView multiTaskSnapView2 = this.snapView;
        if (multiTaskSnapView2 != null) {
            multiTaskSnapView2.setImageBitmap(bitmap);
        }
    }

    public final void setFullScreen(boolean z16) {
        if (z16) {
            return;
        }
        MultiTaskSnapView multiTaskSnapView = this.snapView;
        ViewGroup.LayoutParams layoutParams = multiTaskSnapView != null ? multiTaskSnapView.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = nk.i(getContext(), -1);
        }
        MultiTaskSnapView multiTaskSnapView2 = this.snapView;
        if (multiTaskSnapView2 == null) {
            return;
        }
        multiTaskSnapView2.setLayoutParams(layoutParams2);
    }

    public final void setSnapView(MultiTaskSnapView multiTaskSnapView) {
        this.snapView = multiTaskSnapView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTaskSnapViewWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTaskSnapViewWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        a();
    }
}
