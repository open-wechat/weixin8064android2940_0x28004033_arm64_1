package c5;

import android.view.Choreographer;

/* loaded from: classes8.dex */
public abstract class k {
    public static void a(final Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: c5.k$$a
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j16) {
                runnable.run();
            }
        });
    }
}
