package j15;

import android.animation.ValueAnimator;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class q implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public static final q f276095d = new q();

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        p pVar = p.f276094d;
        o oVar = new o(valueAnimatorOfFloat, pVar);
        valueAnimatorOfFloat.addUpdateListener(pVar);
        valueAnimatorOfFloat.addListener(oVar);
        valueAnimatorOfFloat.start();
    }
}
