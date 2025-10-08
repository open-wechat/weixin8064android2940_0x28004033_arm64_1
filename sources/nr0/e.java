package nr0;

import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f313393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f313394e;

    public e(Object obj, ImageView imageView) {
        this.f313393d = obj;
        this.f313394e = imageView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v16, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        o.g(v16, "v");
        Matrix matrixA = ((sj0.d) this.f313393d).a(v16.getWidth(), v16.getHeight());
        ImageView imageView = this.f313394e;
        if (matrixA != null) {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            imageView.setImageMatrix(matrixA);
        }
        imageView.removeOnLayoutChangeListener(this);
    }
}
