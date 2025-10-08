package wk2;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import nt0.kc;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uk2.h1 f393070d;

    public s4(uk2.h1 h1Var) {
        this.f393070d = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        uk2.s1 s1Var = this.f393070d.f373695J;
        if (s1Var == null) {
            kotlin.jvm.internal.o.o("searchProductPage");
            throw null;
        }
        View view2 = s1Var.f373827a;
        if (view2.getVisibility() != 0) {
            s1Var.f373839m = kc.c();
        }
        s1Var.d();
        View view3 = s1Var.f373827a;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        uk2.h1 h1Var = s1Var.f373828b;
        view2.setTranslationX(h1Var.p().getWidth());
        view2.getLayoutParams().height = h1Var.h().getLayoutParams().height;
        view2.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(0.0f).setListener(new uk2.q1(s1Var)).start();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.f434617p0, null, null, null, null, null, 0, 0L, null, null, null, null, false, null, 16376, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
