package e55;

import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class w implements p {

    /* renamed from: d, reason: collision with root package name */
    public u f218901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f218902e;

    public w(e0 e0Var) {
        this.f218902e = e0Var;
    }

    @Override // e55.p
    public boolean a() {
        u uVar = this.f218901d;
        return uVar != null && uVar.k();
    }

    public u b() {
        if (this.f218901d == null) {
            e0 e0Var = this.f218902e;
            e0Var.w(false);
            this.f218901d = new u(e0Var, e0Var.I);
        }
        return this.f218901d;
    }

    @Override // e55.p
    public boolean e() {
        u uVar = this.f218901d;
        return uVar != null && uVar.f218862o;
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public void onTouchModeChanged(boolean z16) {
        u uVar;
        if (z16 || (uVar = this.f218901d) == null) {
            return;
        }
        uVar.i();
    }

    @Override // e55.p
    public void show() {
        b().o();
        long jUptimeMillis = SystemClock.uptimeMillis();
        float[] fArr = CustomTextView.f198182h2;
        long j16 = jUptimeMillis - 0;
        e0 e0Var = this.f218902e;
        Runnable runnable = e0Var.P;
        CustomTextView customTextView = e0Var.U;
        f0 f0Var = e0Var.O;
        if (runnable != null) {
            int i16 = f0Var.f218773e;
            if ((i16 == 2 || i16 == 3) || e0Var.u()) {
                customTextView.removeCallbacks(e0Var.P);
            }
        }
        int i17 = f0Var.f218773e;
        if (!(i17 == 2 || i17 == 3) && !e0Var.u() && j16 < 15000 && e0Var.t()) {
            if (e0Var.P == null) {
                e0Var.P = new v(this);
            }
            customTextView.postDelayed(e0Var.P, ViewConfiguration.getDoubleTapTimeout() + 1);
        }
        b().t();
        b0 b0Var = e0Var.f218742b;
        if (b0Var != null) {
            b0Var.c();
        }
    }
}
