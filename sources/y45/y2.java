package y45;

import android.app.Activity;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes12.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f429970d;

    public y2(z2 z2Var) {
        this.f429970d = z2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z2 z2Var = this.f429970d;
        SwipeBackLayout swipeBackLayout = z2Var.f429974a.f429771e.f429779d;
        if (swipeBackLayout.H != null) {
            if (swipeBackLayout.getContext() instanceof Activity) {
                SwipeBackLayout swipeBackLayout2 = z2Var.f429974a.f429771e.f429779d;
                if (swipeBackLayout2.f198048z != null) {
                    if (swipeBackLayout2.G) {
                        ((Activity) swipeBackLayout2.getContext()).getWindow().getDecorView().setBackground(z2Var.f429974a.f429771e.f429779d.f198048z);
                    }
                    z2Var.f429974a.f429771e.f429779d.f198048z = null;
                }
            }
            z2Var.f429974a.f429771e.f429779d.H.onSwipeBack();
        }
        p2.b(1.0f);
        z2Var.f429974a.f429771e.f429779d.f198044v = false;
    }
}
