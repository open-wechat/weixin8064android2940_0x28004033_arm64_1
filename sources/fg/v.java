package fg;

import android.view.Surface;
import com.tencent.magicbrush.MBRuntime;
import hg.i;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f228886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228888f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f228889g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228890h;

    public v(MBRuntime mBRuntime, Surface surface, int i16, int i17, int i18) {
        this.f228890h = mBRuntime;
        this.f228886d = surface;
        this.f228887e = i16;
        this.f228888f = i17;
        this.f228889g = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f228886d == null) {
            i.c("MicroMsg.MagicBrush.MBRuntime", new RuntimeException("Stub here!"), "hy: text is null, do not notifyWindowChanged. maybe released by other module", new Object[0]);
        } else {
            MBRuntime mBRuntime = this.f228890h;
            mBRuntime.nativeNotifyWindowChangedForSurface(mBRuntime.f30017a, this.f228887e, this.f228886d, this.f228888f, this.f228889g);
        }
    }
}
