package a83;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x73.a f1580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HandlerThread f1581e;

    public e(x73.a aVar, HandlerThread handlerThread) {
        this.f1580d = aVar;
        this.f1581e = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        StringBuilder sb6 = new StringBuilder("runGlEnvironmentRunnable ");
        x73.a aVar = this.f1580d;
        sb6.append(aVar.f421251m);
        sb6.append(" enter loop");
        m2.j("MicroMsg.MTR.GLDispatcher", sb6.toString(), null);
        aVar.run();
        this.f1581e.quitSafely();
        m2.j("MicroMsg.MTR.GLDispatcher", "runGlEnvironmentRunnable " + aVar.f421251m + " quit loop", null);
    }
}
