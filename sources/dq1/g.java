package dq1;

import android.os.Handler;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Handler f215455d;

    /* renamed from: e */
    public final /* synthetic */ i f215456e;

    public g(i iVar, Handler handler) {
        this.f215456e = iVar;
        this.f215455d = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f215456e.aa(this.f215455d);
    }
}
