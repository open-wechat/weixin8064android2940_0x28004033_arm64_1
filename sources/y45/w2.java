package y45;

import android.app.Activity;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes12.dex */
public class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f429954d;

    public w2(b3 b3Var) {
        this.f429954d = b3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b3 b3Var = this.f429954d;
        if (b3Var.f429779d.H != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SwipeBackLayout", "ashutest:: on popOut", null);
            if (b3Var.f429779d.getContext() instanceof Activity) {
                SwipeBackLayout swipeBackLayout = b3Var.f429779d;
                if (swipeBackLayout.f198048z != null) {
                    if (swipeBackLayout.G) {
                        ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().setBackground(b3Var.f429779d.f198048z);
                    }
                    b3Var.f429779d.f198048z = null;
                }
            }
            b3Var.f429779d.H.onSwipeBack();
        }
        SwipeBackLayout swipeBackLayout2 = b3Var.f429779d;
        swipeBackLayout2.f198044v = false;
        swipeBackLayout2.E = false;
    }
}
