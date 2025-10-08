package a10;

import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;

/* loaded from: classes11.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f379d;

    public q0(s0 s0Var) {
        this.f379d = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ProcessExplicitBackgroundOwner.INSTANCE.isBackground()) {
            return;
        }
        this.f379d.ya();
    }
}
