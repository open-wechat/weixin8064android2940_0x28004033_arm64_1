package f12;

import android.os.MessageQueue;
import android.view.Window;

/* loaded from: classes14.dex */
public final class x1 implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ y1 f225627d;

    public x1(y1 y1Var) {
        this.f225627d = y1Var;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        boolean z16;
        y1 y1Var = this.f225627d;
        v1 v1Var = y1Var.f225635g;
        if (v1Var != null) {
            if (v1Var.f225608c <= 0) {
                v1Var.f225608c = System.nanoTime();
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                Window window = (Window) y1Var.f225631c.get();
                v1Var.f225612g = window != null ? ri2.k.a(window) : v1Var.f225606a;
                y1Var.a("startWaiteIdle", v1Var);
            }
        }
        y1Var.f225635g = null;
        y1Var.f225645q = null;
        return false;
    }
}
