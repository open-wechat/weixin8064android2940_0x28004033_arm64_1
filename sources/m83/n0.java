package m83;

import com.tencent.mm.plugin.multitalk.model.e3;
import java.util.TimerTask;

/* loaded from: classes13.dex */
public final class n0 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f303487d;

    public n0(v0 v0Var) {
        this.f303487d = v0Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (e3.sa().f141359n) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new m0(this.f303487d));
    }
}
