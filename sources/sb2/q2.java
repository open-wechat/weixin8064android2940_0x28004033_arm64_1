package sb2;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class q2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od2.b2 f354566d;

    public q2(od2.b2 b2Var) {
        this.f354566d = b2Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        od2.b2 b2Var = this.f354566d;
        b2Var.f318006i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int height = b2Var.f318006i.getHeight();
        Drawable background = b2Var.f318006i.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable == null) {
            return;
        }
        gradientDrawable.setCornerRadius(height / 2.0f);
    }
}
