package ne;

import android.view.Choreographer;

/* loaded from: classes8.dex */
public final class q1 implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f310630d;

    public q1(Runnable runnable) {
        this.f310630d = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j16) {
        this.f310630d.run();
    }
}
