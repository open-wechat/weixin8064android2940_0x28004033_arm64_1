package uk2;

import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Collections;
import wq4.g12;
import wq4.q52;

/* loaded from: classes3.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f373778d;

    public l1(s1 s1Var) {
        this.f373778d = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s1 s1Var = this.f373778d;
        Object systemService = s1Var.f373827a.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(s1Var.f373834h.getWindowToken(), 0);
        }
        Editable text = s1Var.f373834h.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        String string = wk5.n0.q0(text).toString();
        s1Var.getClass();
        s1Var.f373838l.Z(new bh0.a(ph5.p0.f327427d, null));
        View view2 = s1Var.f373835i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "doSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "doSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s1Var.f373837k.setVisibility(4);
        View view3 = s1Var.f373836j;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "doSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "doSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q52 q52Var = new q52();
        tb2.e eVar = s1Var.f373829c;
        q52Var.set(3, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        g12 g12Var = new g12();
        g12Var.set(0, string);
        g12Var.set(1, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
        g12Var.set(2, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0)));
        g12Var.set(3, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        new i62.k0("/cgi-bin/mmbiz-bin/finderlivesearchproduct", 17688, g12Var, q52Var, null).j().K(new o1(h0Var, s1Var, string));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
