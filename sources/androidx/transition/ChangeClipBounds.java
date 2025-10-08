package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import g4.o1;
import g4.z0;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import n5.i0;
import n5.k;
import n5.m1;
import n5.w1;

/* loaded from: classes12.dex */
public class ChangeClipBounds extends Transition {
    public static final String[] K = {"android:clipBounds:clip"};

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void U(m1 m1Var) {
        View view = m1Var.f308818b;
        if (view.getVisibility() == 8) {
            return;
        }
        WeakHashMap weakHashMap = o1.f235921a;
        Rect rectA = z0.a(view);
        Map map = m1Var.f308817a;
        ((HashMap) map).put("android:clipBounds:clip", rectA);
        if (rectA == null) {
            ((HashMap) map).put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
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
        ObjectAnimator objectAnimatorOfObject = null;
        if (m1Var != null && m1Var2 != null) {
            Map map = m1Var.f308817a;
            if (((HashMap) map).containsKey("android:clipBounds:clip")) {
                Map map2 = m1Var2.f308817a;
                if (((HashMap) map2).containsKey("android:clipBounds:clip")) {
                    Rect rect = (Rect) ((HashMap) map).get("android:clipBounds:clip");
                    Rect rect2 = (Rect) ((HashMap) map2).get("android:clipBounds:clip");
                    boolean z16 = rect2 == null;
                    if (rect == null && rect2 == null) {
                        return null;
                    }
                    if (rect == null) {
                        rect = (Rect) ((HashMap) map).get("android:clipBounds:bounds");
                    } else if (rect2 == null) {
                        rect2 = (Rect) ((HashMap) map2).get("android:clipBounds:bounds");
                    }
                    if (rect.equals(rect2)) {
                        return null;
                    }
                    View view = m1Var2.f308818b;
                    WeakHashMap weakHashMap = o1.f235921a;
                    z0.c(view, rect);
                    objectAnimatorOfObject = ObjectAnimator.ofObject(m1Var2.f308818b, (Property<View, V>) w1.f308879e, new i0(new Rect()), rect, rect2);
                    if (z16) {
                        objectAnimatorOfObject.addListener(new k(this, m1Var2.f308818b));
                    }
                }
            }
        }
        return objectAnimatorOfObject;
    }

    @Override // androidx.transition.Transition
    public String[] x() {
        return K;
    }
}
