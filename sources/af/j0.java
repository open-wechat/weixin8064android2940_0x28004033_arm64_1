package af;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import java.util.Objects;

/* loaded from: classes8.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final SurfaceTexture.OnFrameAvailableListener f2818a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f2819b;

    public j0(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        this.f2818a = onFrameAvailableListener;
        this.f2819b = handler;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        return this.f2818a.equals(((j0) obj).f2818a);
    }

    public int hashCode() {
        return Objects.hash(this.f2818a);
    }
}
