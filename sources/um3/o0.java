package um3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes10.dex */
public final class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f374375d;

    /* renamed from: e */
    public final /* synthetic */ RtosWatchLoginUI f374376e;

    public o0(int i16, RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374375d = i16;
        this.f374376e = rtosWatchLoginUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i16 = this.f374375d;
        g0Var.y(1904, i16);
        RtosWatchLoginUI rtosWatchLoginUI = this.f374376e;
        rtosWatchLoginUI.B = false;
        rtosWatchLoginUI.P6();
        if (i16 == 3) {
            TextView textView = rtosWatchLoginUI.f149259m;
            if (textView != null) {
                textView.setText(R.string.l3c);
            }
        } else if (i16 == 4) {
            TextView textView2 = rtosWatchLoginUI.f149259m;
            if (textView2 != null) {
                textView2.setText(R.string.l3b);
            }
        } else if (i16 == 5) {
            TextView textView3 = rtosWatchLoginUI.f149259m;
            if (textView3 != null) {
                textView3.setText(R.string.l3c);
            }
        } else if (i16 == 9) {
            TextView textView4 = rtosWatchLoginUI.f149259m;
            if (textView4 != null) {
                textView4.setText(R.string.l3l);
            }
        } else if (i16 == 11) {
            TextView textView5 = rtosWatchLoginUI.f149259m;
            if (textView5 != null) {
                textView5.setText(R.string.l3h);
            }
        } else if (i16 == 13) {
            TextView textView6 = rtosWatchLoginUI.f149259m;
            if (textView6 != null) {
                textView6.setText(R.string.l38);
            }
        } else if (i16 != 15) {
            TextView textView7 = rtosWatchLoginUI.f149259m;
            if (textView7 != null) {
                textView7.setText(R.string.l3g);
            }
        } else {
            TextView textView8 = rtosWatchLoginUI.f149259m;
            if (textView8 != null) {
                textView8.setText(R.string.l3_);
            }
        }
        TextView textView9 = rtosWatchLoginUI.f149259m;
        if (textView9 == null) {
            return;
        }
        textView9.setVisibility(0);
    }
}
