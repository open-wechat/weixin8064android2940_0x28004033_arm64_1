package vz0;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class c {
    public static final void a(Context context, String mobileInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(mobileInfo, "mobileInfo");
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
        f0Var.d(R.string.nyg);
        f0Var.e(R.string.nvw);
        f0Var.f198396b.F = new b(mobileInfo, context);
        f0Var.f(R.string.f46425vi);
        f0Var.b(true).show();
    }
}
