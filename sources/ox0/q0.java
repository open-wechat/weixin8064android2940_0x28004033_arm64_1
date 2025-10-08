package ox0;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f322948a;

    public q0(c1 c1Var) {
        this.f322948a = c1Var;
    }

    public void a(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        c1 c1Var = this.f322948a;
        c1Var.getClass();
        boolean z16 = false;
        if (i17 == -3601) {
            boolean z17 = errMsg.length() > 0;
            Activity activity = c1Var.f322836a;
            if (!z17) {
                errMsg = activity.getString(R.string.hex);
                kotlin.jvm.internal.o.d(errMsg);
            }
            String string = activity.getString(R.string.f46425vi);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            com.tencent.mm.ui.widget.dialog.g0 g0VarX = tw4.e1.x(activity, "", errMsg, string, new x0(c1Var));
            if (g0VarX != null) {
                g0VarX.setCancelable(false);
            }
            if (g0VarX != null) {
                g0VarX.setCanceledOnTouchOutside(false);
            }
            z16 = true;
        }
        if (z16) {
            return;
        }
        w1.c(c1Var.k(), c1Var.l(), false, 2, "get contact failed");
        c1Var.g(2, "get contact failed");
    }
}
