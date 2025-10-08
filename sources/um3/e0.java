package um3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import tw4.e1;

/* loaded from: classes10.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374345d;

    public e0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374345d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374345d;
        rtosWatchLoginUI.f149265s = e1.P(rtosWatchLoginUI, null, rtosWatchLoginUI.getString(R.string.gic), true, true, new d0(this.f374345d));
    }
}
