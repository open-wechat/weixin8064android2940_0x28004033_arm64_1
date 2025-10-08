package wv0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.mm.ui.widget.dialog.g0;
import x03.x0;

/* loaded from: classes7.dex */
public abstract class i {
    public static boolean a() {
        return xv0.d.a() != null && ((x0) xv0.d.a()).e();
    }

    public static g0 b(Context context, int i16, Runnable runnable) {
        f0 f0Var = new f0(context);
        f0Var.g(R.string.f46545yv);
        f0Var.d(i16);
        f0Var.f(R.string.f46426vj);
        g gVar = new g(runnable);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.E = gVar;
        aVar.A = true;
        aVar.G = new h(runnable);
        g0 g0VarA = f0Var.a();
        g0VarA.show();
        return g0VarA;
    }
}
