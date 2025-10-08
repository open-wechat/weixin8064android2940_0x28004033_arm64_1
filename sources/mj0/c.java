package mj0;

import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public class c implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ Object f305572d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f305573e;

    public c(d dVar, Object obj, ImageView imageView) {
        this.f305572d = obj;
        this.f305573e = imageView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        Matrix matrixA = ((sj0.d) this.f305572d).a(view.getWidth(), view.getHeight());
        ImageView imageView = this.f305573e;
        if (matrixA != null) {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            imageView.setImageMatrix(matrixA);
        }
        imageView.removeOnLayoutChangeListener(this);
    }
}
