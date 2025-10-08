package an3;

import android.os.Looper;

/* loaded from: classes6.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f4721d;

    public y(di5.a aVar) {
        this.f4721d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.myQueue().addIdleHandler(new x(this.f4721d));
    }
}
