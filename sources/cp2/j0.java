package cp2;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.UnchangeTextView;

/* loaded from: classes3.dex */
public final class j0 extends CountDownTimer {

    /* renamed from: a */
    public final /* synthetic */ k0 f205167a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, long j16) {
        super(j16, 1000L);
        this.f205167a = k0Var;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        k0 k0Var = this.f205167a;
        UnchangeTextView unchangeTextView = k0Var.f205170q;
        if (unchangeTextView != null) {
            unchangeTextView.setVisibility(0);
        }
        TextView textView = k0Var.f205176w;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        k0 k0Var = this.f205167a;
        k0Var.B++;
        TextView textView = k0Var.f205176w;
        if (textView == null) {
            return;
        }
        textView.setText(k0Var.f3734d.getContext().getResources().getString(R.string.ej4, xi0.l.a(xi0.m.f423963a, k0Var.C - k0Var.B, ":", false, false, false, 24, null)));
    }
}
