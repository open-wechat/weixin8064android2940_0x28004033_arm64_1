package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.HashMap;
import n5.h0;
import n5.k1;
import n5.l;
import n5.m;
import n5.m1;
import n5.n;

/* loaded from: classes12.dex */
public class ChangeImageTransform extends Transition {
    public static final String[] K = {"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};
    public static final TypeEvaluator L = new l();
    public static final Property M = new m(Matrix.class, "animatedTransform");

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void U(m1 m1Var) {
        Matrix matrix;
        View view = m1Var.f308818b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            HashMap map = (HashMap) m1Var.f308817a;
            map.put("android:changeImageTransform:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            int i16 = n.f308820a[imageView.getScaleType().ordinal()];
            if (i16 == 1) {
                Drawable drawable = imageView.getDrawable();
                Matrix matrix2 = new Matrix();
                matrix2.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
                matrix = matrix2;
            } else if (i16 != 2) {
                matrix = new Matrix(imageView.getImageMatrix());
            } else {
                Drawable drawable2 = imageView.getDrawable();
                int intrinsicWidth = drawable2.getIntrinsicWidth();
                float width = imageView.getWidth();
                float f16 = intrinsicWidth;
                int intrinsicHeight = drawable2.getIntrinsicHeight();
                float height = imageView.getHeight();
                float f17 = intrinsicHeight;
                float fMax = Math.max(width / f16, height / f17);
                int iRound = Math.round((width - (f16 * fMax)) / 2.0f);
                int iRound2 = Math.round((height - (f17 * fMax)) / 2.0f);
                Matrix matrix3 = new Matrix();
                matrix3.postScale(fMax, fMax);
                matrix3.postTranslate(iRound, iRound2);
                matrix = matrix3;
            }
            map.put("android:changeImageTransform:matrix", matrix);
        }
    }

    @Override // androidx.transition.Transition
    public void g(m1 m1Var) {
        U(m1Var);
    }

    @Override // androidx.transition.Transition
    public void j(m1 m1Var) {
        U(m1Var);
    }

    @Override // androidx.transition.Transition
    public Animator o(ViewGroup viewGroup, m1 m1Var, m1 m1Var2) {
        if (m1Var == null || m1Var2 == null) {
            return null;
        }
        HashMap map = (HashMap) m1Var.f308817a;
        Rect rect = (Rect) map.get("android:changeImageTransform:bounds");
        HashMap map2 = (HashMap) m1Var2.f308817a;
        Rect rect2 = (Rect) map2.get("android:changeImageTransform:bounds");
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) map.get("android:changeImageTransform:matrix");
        Matrix matrix2 = (Matrix) map2.get("android:changeImageTransform:matrix");
        boolean z16 = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z16) {
            return null;
        }
        ImageView imageView = (ImageView) m1Var2.f308818b;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Property property = M;
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, L, null, null);
        }
        if (matrix == null) {
            matrix = h0.f308791a;
        }
        if (matrix2 == null) {
            matrix2 = h0.f308791a;
        }
        property.set(imageView, matrix);
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, new k1(), matrix, matrix2);
    }

    @Override // androidx.transition.Transition
    public String[] x() {
        return K;
    }
}
