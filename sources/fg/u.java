package fg;

import android.graphics.SurfaceTexture;
import com.tencent.magicbrush.MBRuntime;
import hg.i;

/* loaded from: classes8.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f228881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228882e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228883f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f228884g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228885h;

    public u(MBRuntime mBRuntime, SurfaceTexture surfaceTexture, int i16, int i17, int i18) {
        this.f228885h = mBRuntime;
        this.f228881d = surfaceTexture;
        this.f228882e = i16;
        this.f228883f = i17;
        this.f228884g = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f228881d == null) {
            i.c("MicroMsg.MagicBrush.MBRuntime", new RuntimeException("Stub here!"), "hy: text is null, do not notifyWindowChanged. maybe released by other module", new Object[0]);
        } else {
            MBRuntime mBRuntime = this.f228885h;
            mBRuntime.nativeNotifyWindowChanged(mBRuntime.f30017a, this.f228882e, this.f228881d, this.f228883f, this.f228884g);
        }
    }
}
