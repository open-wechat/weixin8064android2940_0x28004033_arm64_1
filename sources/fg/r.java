package fg;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f228866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228867e;

    public r(MBRuntime mBRuntime, Runnable runnable) {
        this.f228867e = mBRuntime;
        this.f228866d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f228867e.f30017a == 0) {
            return;
        }
        this.f228866d.run();
    }
}
