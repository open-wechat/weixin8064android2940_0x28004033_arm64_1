package ra1;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public abstract class w {
    public static final boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "<this>");
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static final void b(i1 i1Var, Context context) {
        kotlin.jvm.internal.o.g(i1Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        if (!a(context)) {
            m2.e("MicroMsg.AppBrand.OpenMaterial.Commons", "notifyChangeFixed, context is invalid, why?", null);
            return;
        }
        try {
            i1Var.j();
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.OpenMaterial.Commons", e16, "notifyChangeFixed, fail", new Object[0]);
        }
    }
}
