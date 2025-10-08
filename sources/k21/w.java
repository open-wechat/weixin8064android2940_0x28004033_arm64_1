package k21;

import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.appbrand.ui.AppBrandCircleProgressView;

/* loaded from: classes8.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f285799d;

    public w(c0 c0Var) {
        this.f285799d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f285799d;
        AppBrandCircleProgressView appBrandCircleProgressView = c0Var.f285769m;
        if (appBrandCircleProgressView != null) {
            appBrandCircleProgressView.e();
        }
        ConstraintLayout constraintLayout = c0Var.f285762f;
        kotlin.jvm.internal.o.d(constraintLayout);
        constraintLayout.animate().setInterpolator(new DecelerateInterpolator()).setDuration(1000L).alpha(0.0f).setListener(new v(c0Var)).start();
    }
}
