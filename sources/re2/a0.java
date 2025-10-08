package re2;

import android.widget.FrameLayout;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f344558d;

    public a0(c0 c0Var) {
        this.f344558d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f344558d;
        FrameLayout frameLayoutZ = c0Var.z();
        if (frameLayoutZ != null) {
            frameLayoutZ.setVisibility(0);
        }
        MMPAGView mMPAGView = c0Var.f344570o;
        if (mMPAGView == null) {
            return;
        }
        mMPAGView.setProgress(1.0d);
    }
}
