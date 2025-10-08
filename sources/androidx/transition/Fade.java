package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import n5.a2;
import n5.m1;
import n5.u0;
import n5.v;
import n5.w;
import n5.w1;
import w3.r;

/* loaded from: classes11.dex */
public class Fade extends Visibility {
    public Fade(int i16) {
        if ((i16 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.K = i16;
    }

    @Override // androidx.transition.Visibility
    public Animator X(ViewGroup viewGroup, View view, m1 m1Var, m1 m1Var2) {
        Float f16;
        float fFloatValue = (m1Var == null || (f16 = (Float) ((HashMap) m1Var.f308817a).get("android:fade:transitionAlpha")) == null) ? 0.0f : f16.floatValue();
        return Z(view, fFloatValue != 1.0f ? fFloatValue : 0.0f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator Y(ViewGroup viewGroup, View view, m1 m1Var, m1 m1Var2) {
        Float f16;
        a2 a2Var = w1.f308875a;
        return Z(view, (m1Var == null || (f16 = (Float) ((HashMap) m1Var.f308817a).get("android:fade:transitionAlpha")) == null) ? 1.0f : f16.floatValue(), 0.0f);
    }

    public final Animator Z(View view, float f16, float f17) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (f16 == f17) {
            return null;
        }
        w1.c(view, f16);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) w1.f308878d, f17);
        objectAnimatorOfFloat.addListener(new w(view));
        a(new v(this, view));
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void j(m1 m1Var) {
        U(m1Var);
        Map map = m1Var.f308817a;
        HashMap map2 = (HashMap) map;
        map2.put("android:fade:transitionAlpha", Float.valueOf(w1.f308875a.a(m1Var.f308818b)));
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u0.f308864e);
        int iE = r.e(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, this.K);
        if ((iE & (-4)) == 0) {
            this.K = iE;
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }
}
