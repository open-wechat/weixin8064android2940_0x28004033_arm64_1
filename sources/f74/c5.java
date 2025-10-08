package f74;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import com.tencent.mm.plugin.ting.TingPlayerHalfProfileDialogFragment;

/* loaded from: classes9.dex */
public final class c5 implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayerHalfProfileDialogFragment f226636d;

    public c5(TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment) {
        this.f226636d = tingPlayerHalfProfileDialogFragment;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new b5(this.f226636d));
        valueAnimatorOfFloat.start();
    }
}
