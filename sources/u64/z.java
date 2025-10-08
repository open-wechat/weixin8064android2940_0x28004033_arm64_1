package u64;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public final class z implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f370389d;

    public z(h0 h0Var) {
        this.f370389d = h0Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Looper looperMyLooper = Looper.myLooper();
        h0 h0Var = this.f370389d;
        q3 q3Var = h0Var.f370310e;
        if (!kotlin.jvm.internal.o.b(looperMyLooper, q3Var != null ? q3Var.getLooper() : null)) {
            h0Var.e(new y(surfaceTexture, h0Var));
            return;
        }
        try {
            surfaceTexture.updateTexImage();
        } catch (Exception e16) {
            m2.n(h0Var.f370306a, e16, "updateTexImage error", new Object[0]);
        }
        h0.b(h0Var, surfaceTexture.getTimestamp());
    }
}
