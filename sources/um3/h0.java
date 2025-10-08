package um3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import tw4.u7;

/* loaded from: classes8.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374359d;

    public h0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374359d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374359d;
        u7.i(rtosWatchLoginUI, rtosWatchLoginUI.getResources().getString(R.string.l3i), R.raw.icons_filled_done);
    }
}
