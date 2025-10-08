package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import androidx.transition.ChangeBounds;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public boolean f308784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f308785e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Rect f308786f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f308787g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f308788h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f308789i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f308790m;

    public h(ChangeBounds changeBounds, View view, Rect rect, int i16, int i17, int i18, int i19) {
        this.f308785e = view;
        this.f308786f = rect;
        this.f308787g = i16;
        this.f308788h = i17;
        this.f308789i = i18;
        this.f308790m = i19;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f308784d = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f308784d) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        View view = this.f308785e;
        g4.z0.c(view, this.f308786f);
        w1.b(view, this.f308787g, this.f308788h, this.f308789i, this.f308790m);
    }
}
