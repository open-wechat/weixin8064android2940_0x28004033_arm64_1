package v9;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import java.util.HashMap;
import java.util.Map;
import n5.m1;

/* loaded from: classes3.dex */
public class c0 extends Transition {
    @Override // androidx.transition.Transition
    public void g(m1 m1Var) {
        View view = m1Var.f308818b;
        if (view instanceof TextView) {
            ((HashMap) m1Var.f308817a).put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public void j(m1 m1Var) {
        View view = m1Var.f308818b;
        if (view instanceof TextView) {
            ((HashMap) m1Var.f308817a).put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public Animator o(ViewGroup viewGroup, m1 m1Var, m1 m1Var2) {
        if (m1Var == null || m1Var2 == null || !(m1Var.f308818b instanceof TextView)) {
            return null;
        }
        View view = m1Var2.f308818b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map map = m1Var.f308817a;
        Map map2 = m1Var2.f308817a;
        HashMap map3 = (HashMap) map;
        float fFloatValue = map3.get("android:textscale:scale") != null ? ((Float) map3.get("android:textscale:scale")).floatValue() : 1.0f;
        HashMap map4 = (HashMap) map2;
        float fFloatValue2 = map4.get("android:textscale:scale") != null ? ((Float) map4.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new b0(this, textView));
        return valueAnimatorOfFloat;
    }
}
