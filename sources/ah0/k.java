package ah0;

import android.os.HandlerThread;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f3271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HandlerThread f3273f;

    public k(di5.a aVar, boolean z16, HandlerThread handlerThread) {
        this.f3271d = aVar;
        this.f3272e = z16;
        this.f3273f = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3271d.invoke();
        if (this.f3272e) {
            this.f3273f.quitSafely();
        }
    }
}
