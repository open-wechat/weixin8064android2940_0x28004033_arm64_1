package um3;

import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374377d;

    public p(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374377d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f374377d.finish();
    }
}
