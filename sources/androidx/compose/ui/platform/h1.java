package androidx.compose.ui.platform;

import android.view.Choreographer;
import java.util.List;

/* loaded from: classes8.dex */
public final class h1 implements Choreographer.FrameCallback, Runnable {

    /* renamed from: d */
    public final /* synthetic */ i1 f6256d;

    public h1(i1 i1Var) {
        this.f6256d = i1Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        this.f6256d.f6265f.removeCallbacks(this);
        i1.z(this.f6256d);
        i1 i1Var = this.f6256d;
        synchronized (i1Var.f6266g) {
            if (i1Var.f6271o) {
                i1Var.f6271o = false;
                List list = i1Var.f6268i;
                i1Var.f6268i = i1Var.f6269m;
                i1Var.f6269m = list;
                int size = list.size();
                for (int i16 = 0; i16 < size; i16++) {
                    ((Choreographer.FrameCallback) list.get(i16)).doFrame(j16);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        i1.z(this.f6256d);
        i1 i1Var = this.f6256d;
        synchronized (i1Var.f6266g) {
            if (i1Var.f6268i.isEmpty()) {
                i1Var.f6264e.removeFrameCallback(this);
                i1Var.f6271o = false;
            }
        }
    }
}
