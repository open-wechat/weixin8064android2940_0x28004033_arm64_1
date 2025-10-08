package rd1;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandTranslateLayout f344449d;

    public x(AppBrandTranslateLayout appBrandTranslateLayout) {
        this.f344449d = appBrandTranslateLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandTranslateLayout appBrandTranslateLayout = this.f344449d;
        a0 a0Var = appBrandTranslateLayout.f85795q;
        if (a0Var != null) {
            int i16 = appBrandTranslateLayout.f85792n;
            cb1.v vVar = ((cb1.q) a0Var).f21645a;
            if (i16 == 0) {
                kc1.f.f288338a.a(vVar.f21683a);
            } else if (i16 == 1) {
                AppBrandRuntime runtime = vVar.f21683a;
                kotlin.jvm.internal.o.g(runtime, "runtime");
                i1 i1Var = new i1((Context) runtime.U(), 1, true);
                i1Var.q(a3.f181960a.getString(R.string.m0u), 17, 0);
                i1Var.f198461i = kc1.c.f288335d;
                i1Var.f198469q = new kc1.d(runtime);
                i1Var.u();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandTranslateLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
