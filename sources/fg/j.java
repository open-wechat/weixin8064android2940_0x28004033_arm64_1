package fg;

import android.graphics.SurfaceTexture;
import com.tencent.magicbrush.MBRuntime;
import hg.i;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f228844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f228845e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228846f;

    public j(MBRuntime mBRuntime, int i16, SurfaceTexture surfaceTexture) {
        this.f228846f = mBRuntime;
        this.f228844d = i16;
        this.f228845e = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public void run() {
        MBRuntime mBRuntime = this.f228846f;
        mBRuntime.nativeNotifyWindowDestroyed(mBRuntime.f30017a, this.f228844d);
        SurfaceTexture surfaceTexture = this.f228845e;
        if (surfaceTexture == null) {
            i.c("MicroMsg.MagicBrush.MBRuntime", new RuntimeException("Stub here!"), "hy: text is null, do not release. maybe released by other module", new Object[0]);
        } else {
            surfaceTexture.release();
        }
    }
}
