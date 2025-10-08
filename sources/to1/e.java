package to1;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qo1.a f366151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HandlerThread f366152e;

    public e(qo1.a aVar, HandlerThread handlerThread) {
        this.f366151d = aVar;
        this.f366152e = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        StringBuilder sb6 = new StringBuilder("runGlEnvironmentRunnable ");
        qo1.a aVar = this.f366151d;
        sb6.append(aVar.f338349m);
        sb6.append(" enter loop");
        m2.j("MicroMsg.MTR.GLDispatcher", sb6.toString(), null);
        aVar.run();
        this.f366152e.quitSafely();
        m2.j("MicroMsg.MTR.GLDispatcher", "runGlEnvironmentRunnable " + aVar.f338349m + " quit loop", null);
    }
}
