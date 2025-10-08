package y62;

import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f431948d;

    public v(RelativeLayout relativeLayout) {
        this.f431948d = relativeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f431948d.setVisibility(8);
    }
}
