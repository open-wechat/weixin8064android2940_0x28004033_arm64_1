package um3;

import android.widget.TextView;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f374363e;

    public j(RtosWatchLoginUI rtosWatchLoginUI, kotlin.jvm.internal.h0 h0Var) {
        this.f374362d = rtosWatchLoginUI;
        this.f374363e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374362d;
        TextView textView = rtosWatchLoginUI.f149257h;
        if (textView != null) {
            textView.setText((CharSequence) this.f374363e.f292782d);
        }
        rtosWatchLoginUI.B = true;
        rtosWatchLoginUI.P6();
    }
}
