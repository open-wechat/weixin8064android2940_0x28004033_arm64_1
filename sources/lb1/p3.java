package lb1;

import android.content.res.Resources;
import android.os.CountDownTimer;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class p3 extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z3 f297247a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(z3 z3Var, long j16, long j17) {
        super(j16, j17);
        this.f297247a = z3Var;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() throws Resources.NotFoundException {
        this.f297247a.h();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        z3 z3Var = this.f297247a;
        z3Var.f297346s.setText(z3Var.f297334d.getString(R.string.f46118m5, "" + (j16 / 1000)));
    }
}
