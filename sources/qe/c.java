package qe;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.z;
import ki5.v;
import ne.f2;
import ne.k0;
import ue.s;

/* loaded from: classes6.dex */
public final class c implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        v[] vVarArr = k0.f310600b;
        v vVar = vVarArr[1];
        s sVar = k0.f310602d;
        k0 k0Var = k0.f310599a;
        boolean[] zArr = {((Boolean) sVar.b(k0Var, vVar)).booleanValue(), ((Boolean) k0.f310603e.b(k0Var, vVarArr[2])).booleanValue()};
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getString(R.string.mdc));
        builder.setMultiChoiceItems(new String[]{"showPerformanceOverlay", "checkerboardRasterCacheImages"}, zArr, new a(zArr));
        builder.setPositiveButton("OK", new b(zArr));
        builder.setNegativeButton("Cancel", (DialogInterface.OnClickListener) null);
        builder.create().show();
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        return "Debug Skyline";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        f2 f2Var = (f2) pageView.T1().T(f2.class, false);
        boolean z16 = f2Var != null ? f2Var.f310568h : false;
        if (!vs4.c.a()) {
            String str2 = z.f182616a;
            if (!g0.a(pageView.T1().f70472o.f72851g)) {
                return false;
            }
        }
        return z16;
    }
}
