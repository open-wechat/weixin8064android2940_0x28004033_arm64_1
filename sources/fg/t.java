package fg;

import android.view.Surface;
import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f228874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f228875e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Surface f228876f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f228877g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f228878h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f228879i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228880m;

    public t(MBRuntime mBRuntime, int i16, int i17, Surface surface, int i18, int i19, boolean z16) {
        this.f228880m = mBRuntime;
        this.f228874d = i16;
        this.f228875e = i17;
        this.f228876f = surface;
        this.f228877g = i18;
        this.f228878h = i19;
        this.f228879i = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MBRuntime mBRuntime = this.f228880m;
        mBRuntime.nativeNotifyWindowAvailableForSurface(mBRuntime.f30017a, this.f228874d, this.f228875e, this.f228876f, this.f228877g, this.f228878h, this.f228879i);
    }
}
