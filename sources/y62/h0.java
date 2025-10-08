package y62;

import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f430787d;

    public h0(RelativeLayout relativeLayout) {
        this.f430787d = relativeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f430787d.setVisibility(8);
    }
}
