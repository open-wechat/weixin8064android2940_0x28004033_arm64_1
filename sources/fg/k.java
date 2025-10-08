package fg;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f228847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228848e;

    public k(MBRuntime mBRuntime, int i16) {
        this.f228848e = mBRuntime;
        this.f228847d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MBRuntime mBRuntime = this.f228848e;
        mBRuntime.nativeNotifyWindowDestroyed(mBRuntime.f30017a, this.f228847d);
    }
}
