package um3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import tw4.e1;

/* loaded from: classes10.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374349d;

    public g0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374349d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374349d;
        rtosWatchLoginUI.f149265s = e1.P(rtosWatchLoginUI, null, rtosWatchLoginUI.getString(R.string.ggc), true, true, new f0(this.f374349d));
    }
}
