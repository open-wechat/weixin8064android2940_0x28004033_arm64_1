package kc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes6.dex */
public final class d implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f288336d;

    public d(AppBrandRuntime appBrandRuntime) {
        this.f288336d = appBrandRuntime;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        m2.j("Luggage.AppBrandTranslateLogic", "onMenuSelected index:" + i16, null);
        if (i16 == 0) {
            o oVar = new o();
            t8 t8VarG0 = this.f288336d.g0();
            kotlin.jvm.internal.o.f(t8VarG0, "getService(...)");
            oVar.x(t8VarG0, 1);
        }
    }
}
