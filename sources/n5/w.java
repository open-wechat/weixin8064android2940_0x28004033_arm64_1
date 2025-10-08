package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public class w extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final View f308871d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f308872e = false;

    public w(View view) {
        this.f308871d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view = this.f308871d;
        w1.c(view, 1.0f);
        if (this.f308872e) {
            view.setLayerType(0, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        View view = this.f308871d;
        if (g4.x0.h(view) && view.getLayerType() == 0) {
            this.f308872e = true;
            view.setLayerType(2, null);
        }
    }
}
