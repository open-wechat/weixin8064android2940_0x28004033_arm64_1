package fg;

import android.graphics.SurfaceTexture;
import com.tencent.magicbrush.MBRuntime;
import hg.i;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f228868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228870f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f228871g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f228872h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228873i;

    public s(MBRuntime mBRuntime, SurfaceTexture surfaceTexture, int i16, int i17, int i18, boolean z16) {
        this.f228873i = mBRuntime;
        this.f228868d = surfaceTexture;
        this.f228869e = i16;
        this.f228870f = i17;
        this.f228871g = i18;
        this.f228872h = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f228868d == null) {
            i.c("MicroMsg.MagicBrush.MBRuntime", new RuntimeException("Stub here!"), "hy: text is null, do not notifyWindowAvailable. maybe released by other module", new Object[0]);
        } else {
            MBRuntime mBRuntime = this.f228873i;
            mBRuntime.nativeNotifyWindowAvailable(mBRuntime.f30017a, this.f228869e, this.f228868d, this.f228870f, this.f228871g, this.f228872h);
        }
    }
}
