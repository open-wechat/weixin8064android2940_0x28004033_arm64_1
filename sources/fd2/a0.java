package fd2;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.util.HashMap;
import java.util.Map;
import n5.m1;

/* loaded from: classes3.dex */
public final class a0 extends Transition {
    public final void U(m1 m1Var) {
        View view = m1Var.f308818b;
        Map values = m1Var.f308817a;
        kotlin.jvm.internal.o.f(values, "values");
        ((HashMap) values).put("com.tencent.mm:View:translationY", Float.valueOf(view.getTranslationX()));
        kotlin.jvm.internal.o.f(values, "values");
        ((HashMap) values).put("com.tencent.mm:View:translationX", Float.valueOf(view.getTranslationY()));
    }

    @Override // androidx.transition.Transition
    public void g(m1 transitionValues) {
        kotlin.jvm.internal.o.g(transitionValues, "transitionValues");
        U(transitionValues);
    }

    @Override // androidx.transition.Transition
    public void j(m1 transitionValues) {
        kotlin.jvm.internal.o.g(transitionValues, "transitionValues");
        U(transitionValues);
    }

    @Override // androidx.transition.Transition
    public Animator o(ViewGroup sceneRoot, m1 m1Var, m1 m1Var2) {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        View view;
        View view2;
        View view3;
        View view4;
        kotlin.jvm.internal.o.g(sceneRoot, "sceneRoot");
        Object objValueOf = 0;
        if (kotlin.jvm.internal.o.b((m1Var == null || (view4 = m1Var.f308818b) == null) ? objValueOf : Float.valueOf(view4.getTranslationX()), (m1Var2 == null || (view3 = m1Var2.f308818b) == null) ? objValueOf : Float.valueOf(view3.getTranslationX()))) {
            Object objValueOf2 = (m1Var == null || (view2 = m1Var.f308818b) == null) ? objValueOf : Float.valueOf(view2.getTranslationY());
            if (m1Var2 != null && (view = m1Var2.f308818b) != null) {
                objValueOf = Float.valueOf(view.getTranslationY());
            }
            if (kotlin.jvm.internal.o.b(objValueOf2, objValueOf)) {
                return null;
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Object obj = (m1Var == null || (map4 = m1Var.f308817a) == null) ? null : ((HashMap) map4).get("com.tencent.mm:View:translationY");
        Float f16 = obj instanceof Float ? (Float) obj : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        Object obj2 = (m1Var == null || (map3 = m1Var.f308817a) == null) ? null : ((HashMap) map3).get("com.tencent.mm:View:translationX");
        Float f17 = obj2 instanceof Float ? (Float) obj2 : null;
        float fFloatValue2 = f17 != null ? f17.floatValue() : 0.0f;
        Object obj3 = (m1Var2 == null || (map2 = m1Var2.f308817a) == null) ? null : ((HashMap) map2).get("com.tencent.mm:View:translationY");
        Float f18 = obj3 instanceof Float ? (Float) obj3 : null;
        float fFloatValue3 = f18 != null ? f18.floatValue() : 0.0f;
        Object obj4 = (m1Var2 == null || (map = m1Var2.f308817a) == null) ? null : ((HashMap) map).get("com.tencent.mm:View:translationX");
        Float f19 = obj4 instanceof Float ? (Float) obj4 : null;
        float fFloatValue4 = f19 != null ? f19.floatValue() : 0.0f;
        valueAnimatorOfFloat.addListener(new y(m1Var2, m1Var));
        valueAnimatorOfFloat.addUpdateListener(new z(m1Var2, fFloatValue, fFloatValue3, fFloatValue2, fFloatValue4));
        return valueAnimatorOfFloat;
    }
}
