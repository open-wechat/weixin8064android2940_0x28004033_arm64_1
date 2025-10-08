package a55;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f1312e;

    public h(int i16, View view) {
        this.f1311d = i16;
        this.f1312e = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        int i16 = this.f1311d;
        if (i16 < 0) {
            Math.abs(i16);
            ViewConfiguration.get(this.f1312e.getContext()).getScaledTouchSlop();
        }
    }
}
