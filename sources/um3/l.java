package um3;

import android.widget.TextView;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374367d;

    public l(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374367d = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374367d;
        TextView textView = rtosWatchLoginUI.f149255f;
        if (textView != null) {
            textView.setEnabled(false);
        }
        rtosWatchLoginUI.setBackBtnVisible(false);
    }
}
