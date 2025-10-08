package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.transition.ChangeClipBounds;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class k extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ View f308809d;

    public k(ChangeClipBounds changeClipBounds, View view) {
        this.f308809d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.z0.c(this.f308809d, null);
    }
}
