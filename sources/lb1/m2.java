package lb1;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class m2 extends CountDownTimer {

    /* renamed from: a */
    public final /* synthetic */ k3 f297226a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(k3 k3Var, long j16, long j17) {
        super(j16, j17);
        this.f297226a = k3Var;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        this.f297226a.h();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        k3 k3Var = this.f297226a;
        TextView textView = k3Var.f297208h;
        if (textView == null) {
            return;
        }
        textView.setText(k3Var.f297201a.getString(R.string.m5, "" + (j16 / 1000)));
    }
}
