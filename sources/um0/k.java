package um0;

import android.os.HandlerThread;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f374267d;

    public k(n nVar) {
        this.f374267d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f374267d;
        h hVar = nVar.f374272b;
        if (hVar != null) {
            g gVar = i.f374260a;
            kotlin.jvm.internal.o.d(hVar);
            gVar.s(hVar);
        }
        HandlerThread handlerThread = nVar.f374271a;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }
}
