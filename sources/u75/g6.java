package u75;

import com.tencent.pigeon.voipmp.TalkState;
import java.util.TimerTask;

/* loaded from: classes13.dex */
public final class g6 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f370974d;

    public g6(o6 o6Var) {
        this.f370974d = o6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (this.f370974d.f371106v == TalkState.TALKING) {
            ((rd5.t0) rd5.t0.f344539d).B(new f6(this.f370974d));
        }
    }
}
