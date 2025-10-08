package i44;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.appbrand.app.n2;
import com.tencent.mm.plugin.appbrand.service.e5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandDebugUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class m0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ RelativeLayout f266822d;

    public m0(RelativeLayout relativeLayout) {
        this.f266822d = relativeLayout;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppView$moreView$1$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        e5 e5Var = (e5) bv4.n0.c(e5.class);
        if (e5Var == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppView$moreView$1$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        if (!((n2) e5Var).fa()) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppView$moreView$1$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        Context inputContext = this.f266822d.getContext();
        if (((com.tencent.mm.plugin.appbrand.debugger.j0) bv4.n0.c(com.tencent.mm.plugin.appbrand.debugger.j0.class)) != null) {
            kotlin.jvm.internal.o.g(inputContext, "inputContext");
            try {
                Context contextA = mt4.a.a(inputContext);
                Intent intent = new Intent(a3.f181960a, (Class<?>) AppBrandDebugUI.class);
                if (contextA == null) {
                    contextA = a3.f181960a;
                    intent.addFlags(268435456);
                }
                if (contextA != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(contextA, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/debug/AppBrandDebugFeatureService", "startAppBrandDebugUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    contextA.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(contextA, "com/tencent/mm/plugin/appbrand/debug/AppBrandDebugFeatureService", "startAppBrandDebugUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            } catch (Exception e16) {
                m2.n("AppBrandDebugFeatureService", e16, "", new Object[0]);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppView$moreView$1$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
