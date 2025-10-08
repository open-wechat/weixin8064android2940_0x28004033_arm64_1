package s65;

import org.libpag.PAGView;

/* loaded from: classes5.dex */
public final class w1 implements PAGView.SurfaceDestroyTaskExecutor {
    @Override // org.libpag.PAGView.SurfaceDestroyTaskExecutor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(runnable);
    }
}
