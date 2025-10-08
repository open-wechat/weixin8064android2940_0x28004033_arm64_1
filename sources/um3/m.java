package um3;

import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374369d;

    public m(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374369d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f374369d.finish();
    }
}
