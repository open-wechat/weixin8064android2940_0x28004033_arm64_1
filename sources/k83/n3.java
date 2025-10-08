package k83;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.WindowManager;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.ui.nk;

/* loaded from: classes13.dex */
public final class n3 {
    public n3(kotlin.jvm.internal.i iVar) {
    }

    public final int a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    public final void b(String fileMd5, String str) {
        kotlin.jvm.internal.o.g(fileMd5, "fileMd5");
        com.tencent.mm.plugin.multitalk.ilinkservice.i4 i4Var = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE;
        i4Var.getClass();
        i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.s3(i4Var, fileMd5));
        com.tencent.mm.plugin.multitalk.model.v0 v0VarSa = com.tencent.mm.plugin.multitalk.model.e3.sa();
        if (v0VarSa.f141365q1 == null) {
            v0VarSa.f141365q1 = new androidx.lifecycle.j0();
        }
        com.tencent.mm.plugin.multitalk.model.c3 c3Var = new com.tencent.mm.plugin.multitalk.model.c3();
        v0VarSa.f141363p1 = c3Var;
        c3Var.f141102c = System.currentTimeMillis();
        v0VarSa.f141363p1.f141100a = fileMd5;
        rd5.u0 u0Var = rd5.t0.f344539d;
        com.tencent.mm.plugin.multitalk.model.z0 z0Var = new com.tencent.mm.plugin.multitalk.model.z0(v0VarSa);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(z0Var, 3000L, "delayChecking");
        v0VarSa.f141365q1.postValue(v0VarSa.f141363p1);
    }

    public final int c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        int dimensionPixelSize = identifier > 0 ? Resources.getSystem().getDimensionPixelSize(identifier) : 0;
        int iG = nk.g(context);
        return (iG == 0 || iG >= dimensionPixelSize) ? dimensionPixelSize : iG;
    }

    public final void d(Activity activity, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (z16) {
            activity.getWindow().clearFlags(1024);
            activity.getWindow().addFlags(134217728);
        } else {
            activity.getWindow().setFlags(1024, 1024);
            activity.getWindow().clearFlags(134217728);
        }
    }
}
