package fg;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228862d;

    public o(MBRuntime mBRuntime) {
        this.f228862d = mBRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        MBRuntime mBRuntime = this.f228862d;
        mBRuntime.nativeResume(mBRuntime.f30017a);
        this.f228862d.f30023g.i();
    }
}
