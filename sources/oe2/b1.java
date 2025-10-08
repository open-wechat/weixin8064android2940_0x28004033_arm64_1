package oe2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes8.dex */
public final class b1 extends nj0.d {
    @Override // jj0.k
    public rj0.g a(mj0.n targetView, fj0.h reaper, rj0.g input) {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        kotlin.jvm.internal.o.g(input, "input");
        Bitmap bitmap = (Bitmap) input.f346459a;
        View viewB = targetView.b();
        if (viewB == null) {
            return input;
        }
        int width = viewB.getWidth();
        float width2 = (width * 1.0f) / bitmap.getWidth();
        float height = (viewB.getHeight() - (bitmap.getHeight() * width2)) * 0.5f;
        Matrix matrix = new Matrix();
        matrix.setScale(width2, width2);
        matrix.postTranslate(0.0f, height);
        ((rd5.t0) rd5.t0.f344539d).B(new a1(viewB, matrix));
        return input;
    }

    @Override // jj0.k
    public String b(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return source;
    }
}
