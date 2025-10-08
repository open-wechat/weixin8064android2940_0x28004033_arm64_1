package y62;

import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public final class oj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f431421d;

    public oj(RelativeLayout relativeLayout) {
        this.f431421d = relativeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f431421d.setVisibility(8);
    }
}
