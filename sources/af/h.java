package af;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public class h implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Future f2800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f2801e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f2802f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f2803g;

    public h(j jVar, Future future, Runnable runnable, k0 k0Var) {
        this.f2803g = jVar;
        this.f2800d = future;
        this.f2801e = runnable;
        this.f2802f = k0Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        m2.j(this.f2803g.f2814a, "scheduleAfterTransferToTask, onFrameAvailable", null);
        this.f2800d.cancel(false);
        this.f2801e.run();
        k0 k0Var = this.f2802f;
        synchronized (k0Var) {
            ((ArrayList) k0Var.f2823b).remove(new j0(this, null));
        }
    }
}
