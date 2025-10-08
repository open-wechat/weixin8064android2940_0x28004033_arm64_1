package oe2;

import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f318884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Matrix f318885e;

    public a1(View view, Matrix matrix) {
        this.f318884d = view;
        this.f318885e = matrix;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f318884d;
        if (view instanceof ImageView) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.MATRIX);
            ((ImageView) view).setImageMatrix(this.f318885e);
        }
    }
}
