package ng;

import android.view.Choreographer;

/* loaded from: classes8.dex */
public final class e implements Choreographer.FrameCallback, Runnable {

    /* renamed from: d */
    public long f311005d;

    /* renamed from: e */
    public final /* synthetic */ g f311006e;

    public e(g gVar) {
        this.f311006e = gVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        this.f311005d = j16;
        g gVar = this.f311006e;
        gVar.f311010i.getClass();
        gVar.f310995e.j(gVar.f311013o, false);
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f311006e;
        if (gVar.f310997g) {
            synchronized (gVar.f310996f) {
                Choreographer choreographer = gVar.f311012n;
                if (choreographer != null) {
                    choreographer.postFrameCallback(gVar.f311013o);
                }
            }
            this.f311006e.c(this.f311005d / 1000000.0d);
        }
    }
}
