package ce0;

import android.view.Choreographer;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f23154d;

    public d(e eVar) {
        this.f23154d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23154d.f23157d = Choreographer.getInstance();
        synchronized (this.f23154d.f23159f) {
            this.f23154d.f23159f.notify();
        }
    }
}
