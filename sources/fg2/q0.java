package fg2;

import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class q0 implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ s0 f229152d;

    public q0(s0 s0Var) {
        this.f229152d = s0Var;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        s0 s0Var = this.f229152d;
        if (s0Var.f229158d.size() < 2 && !s0Var.f229161g) {
            s0Var.f229158d.add(s0Var.B3());
            s0Var.f229162h++;
            return true;
        }
        m2.j("NearbyLivePlayerViewRecycler", "[preInflateVideoView] completed! preInflateCount=" + s0Var.f229162h + " isReleased=" + s0Var.f229161g, null);
        return false;
    }
}
