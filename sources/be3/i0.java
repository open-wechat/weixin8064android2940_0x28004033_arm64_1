package be3;

import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f14752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f14753e;

    public i0(RelativeLayout relativeLayout, q0 q0Var) {
        this.f14752d = relativeLayout;
        this.f14753e = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float tipsLayoutY = this.f14753e.E3().getTipsLayoutY();
        this.f14752d.setY(tipsLayoutY - (r1.getHeight() * 0.5f));
    }
}
