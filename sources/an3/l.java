package an3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes14.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f4687d;

    public l(BaseBoxDialogView baseBoxDialogView) {
        this.f4687d = baseBoxDialogView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseBoxDialogView baseBoxDialogView = this.f4687d;
        View view = baseBoxDialogView.f149352n;
        if (view == null) {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
        baseBoxDialogView.f149376z = view.getTranslationY();
        View view2 = baseBoxDialogView.f149352n;
        if (view2 != null) {
            baseBoxDialogView.i(view2.getTranslationY());
        } else {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
    }
}
