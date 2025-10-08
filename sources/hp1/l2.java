package hp1;

import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public final class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f263998d;

    public l2(ep1.b3 b3Var) {
        this.f263998d = b3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout relativeLayout = this.f263998d.f222711y;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }
}
