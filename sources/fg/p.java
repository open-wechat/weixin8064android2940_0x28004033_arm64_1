package fg;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228863d;

    public p(MBRuntime mBRuntime) {
        this.f228863d = mBRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f228863d.f30023g.h();
        MBRuntime mBRuntime = this.f228863d;
        mBRuntime.nativePause(mBRuntime.f30017a);
    }
}
