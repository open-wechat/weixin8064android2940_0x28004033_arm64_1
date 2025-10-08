package um3;

import android.widget.TextView;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374374d;

    public o(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374374d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374374d;
        TextView textView = rtosWatchLoginUI.f149255f;
        if (textView != null) {
            textView.setEnabled(false);
        }
        rtosWatchLoginUI.setBackBtnVisible(false);
    }
}
