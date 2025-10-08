package v9;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a0 {

    /* renamed from: a */
    public final ArrayList f380259a = new ArrayList();

    /* renamed from: b */
    public ValueAnimator f380260b = null;

    /* renamed from: c */
    public final Animator.AnimatorListener f380261c = new y(this);

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        z zVar = new z(iArr, valueAnimator);
        valueAnimator.addListener(this.f380261c);
        this.f380259a.add(zVar);
    }
}
