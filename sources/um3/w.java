package um3;

import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374386d;

    public w(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374386d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f374386d.finish();
    }
}
