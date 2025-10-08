package n21;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.u1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.i1;
import j11.w0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import tw4.t4;

/* loaded from: classes8.dex */
public final class c implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f308246d;

    public c(i1 i1Var, Context context) {
        this.f308246d = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Context context = this.f308246d;
        if (40 == menuItem.getItemId()) {
            s0.f83978h.a().q(com.tencent.luggage.sdk.processes.c.f29146d);
            return;
        }
        if (30 == menuItem.getItemId()) {
            try {
                Context context2 = this.f308246d;
                Intent intent = new Intent(context, (Class<?>) AppBrandDebugUI.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/debug/AppBrandDebugFeatureService$showChooseSheet$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/appbrand/debug/AppBrandDebugFeatureService$showChooseSheet$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            } catch (ClassNotFoundException e16) {
                m2.n("AppBrandLauncherUIForceEntryConfig", e16, "", new Object[0]);
                co.a.makeText(context, "RELEASE\u5305\u4e0d\u652f\u6301\u8c03\u8bd5\u5165\u53e3", 0).show();
                return;
            }
        }
        if (20 == menuItem.getItemId()) {
            u1 u1Var = u1.f84046a;
            w0 w0Var = new w0();
            r4 r4VarM = r4.M("AppBrandLauncherUIForceEntryConfig");
            o.f(r4VarM, "getSingleMMKV(...)");
            String string = r4VarM.getString("KEY_FORCE_WE_USE_FAKE_NATIVE_APPID", null);
            if (string == null) {
                string = "wxb6d22f922f37b35a";
            }
            w0Var.f275952b = string;
            w0Var.f275967k = 1112;
            w0Var.f275965i = new vc1.e(1, null);
            u1Var.a(w0Var, new b());
            return;
        }
        r4 r4VarM2 = r4.M("AppBrandLauncherUIForceEntryConfig");
        o.f(r4VarM2, "getSingleMMKV(...)");
        r4VarM2.d();
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            r4VarM2.putBoolean("KEY_FORCE_NATIVE_LAUNCHER", true);
            return;
        }
        if (itemId == 1 || itemId == 2 || itemId == 3) {
            r4VarM2.putBoolean("KEY_FORCE_WE_USE_FAKE_NATIVE", true);
            r4VarM2.putString("KEY_FORCE_WE_USE_FAKE_NATIVE_APPID", itemId == 2 ? "wx6bd2fb149a93a9c5" : null);
            r4VarM2.putBoolean("KEY_FORCE_FAKE_NATIVE_DEBUG", itemId == 3);
        }
    }
}
