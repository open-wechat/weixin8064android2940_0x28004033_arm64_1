package b44;

import android.view.Choreographer;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f11944d;

    public c(d dVar) {
        this.f11944d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f11944d.f11947d = Choreographer.getInstance();
        synchronized (this.f11944d.f11952i) {
            this.f11944d.f11952i.notify();
        }
    }
}
