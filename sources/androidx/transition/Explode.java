package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.R;
import java.util.HashMap;
import n5.a1;
import n5.m1;
import n5.p1;
import n5.u;

/* loaded from: classes12.dex */
public class Explode extends Visibility {
    public static final TimeInterpolator N = new DecelerateInterpolator();
    public static final TimeInterpolator P = new AccelerateInterpolator();
    public final int[] M;

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = new int[2];
        this.E = new u();
    }

    private void U(m1 m1Var) {
        View view = m1Var.f308818b;
        int[] iArr = this.M;
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        int width = view.getWidth() + i16;
        int height = view.getHeight() + i17;
        ((HashMap) m1Var.f308817a).put("android:explode:screenBounds", new Rect(i16, i17, width, height));
    }

    @Override // androidx.transition.Visibility
    public Animator X(ViewGroup viewGroup, View view, m1 m1Var, m1 m1Var2) {
        if (m1Var2 == null) {
            return null;
        }
        Rect rect = (Rect) ((HashMap) m1Var2.f308817a).get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        Z(viewGroup, rect, this.M);
        return p1.a(view, m1Var2, rect.left, rect.top, translationX + r0[0], translationY + r0[1], translationX, translationY, N);
    }

    @Override // androidx.transition.Visibility
    public Animator Y(ViewGroup viewGroup, View view, m1 m1Var, m1 m1Var2) {
        float f16;
        float f17;
        if (m1Var == null) {
            return null;
        }
        Rect rect = (Rect) ((HashMap) m1Var.f308817a).get("android:explode:screenBounds");
        int i16 = rect.left;
        int i17 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) m1Var.f308818b.getTag(R.id.oj7);
        if (iArr != null) {
            f16 = (r7 - rect.left) + translationX;
            f17 = (r0 - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f16 = translationX;
            f17 = translationY;
        }
        Z(viewGroup, rect, this.M);
        return p1.a(view, m1Var, i16, i17, translationX, translationY, f16 + r0[0], f17 + r0[1], P);
    }

    public final void Z(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        int[] iArr2 = this.M;
        view.getLocationOnScreen(iArr2);
        int i16 = iArr2[0];
        int i17 = iArr2[1];
        a1 a1Var = this.F;
        Rect rectA = a1Var == null ? null : a1Var.a(this);
        if (rectA == null) {
            width = (view.getWidth() / 2) + i16 + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i17 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = rectA.centerX();
            iCenterY = rectA.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fSqrt = (float) Math.sqrt((fCenterX * fCenterX) + (fCenterY * fCenterY));
        int i18 = width - i16;
        int i19 = iCenterY - i17;
        float fMax = Math.max(i18, view.getWidth() - i18);
        float fMax2 = Math.max(i19, view.getHeight() - i19);
        float fSqrt2 = (float) Math.sqrt((fMax * fMax) + (fMax2 * fMax2));
        iArr[0] = Math.round((fCenterX / fSqrt) * fSqrt2);
        iArr[1] = Math.round(fSqrt2 * (fCenterY / fSqrt));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void g(m1 m1Var) {
        U(m1Var);
        U(m1Var);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void j(m1 m1Var) {
        U(m1Var);
        U(m1Var);
    }
}
