package mc1;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import vt0.h;

/* loaded from: classes6.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(Context cxt, DialogInterface.OnClickListener onPositiveClick, DialogInterface.OnClickListener onNegativeCLick, DialogInterface.OnCancelListener onCancelCLick, String str) {
        o.g(cxt, "cxt");
        o.g(onPositiveClick, "onPositiveClick");
        o.g(onNegativeCLick, "onNegativeCLick");
        o.g(onCancelCLick, "onCancelCLick");
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = cxt.getString(h.f385975a.b(null, str) ? R.string.mea : R.string.f46017jb);
        aVar.f198338v = cxt.getString(R.string.f46016ja);
        aVar.E = onPositiveClick;
        aVar.f198339w = cxt.getString(R.string.f46319sg);
        aVar.F = onNegativeCLick;
        aVar.G = onCancelCLick;
        g0 g0Var = new g0(cxt, R.style.f50314wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.setCanceledOnTouchOutside(false);
        g0Var.show();
    }
}
