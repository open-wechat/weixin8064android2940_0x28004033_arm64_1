package fg;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f228864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228865e;

    public q(MBRuntime mBRuntime, Runnable runnable) {
        this.f228865e = mBRuntime;
        this.f228864d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f228865e.f30017a == 0) {
            return;
        }
        this.f228864d.run();
    }
}
