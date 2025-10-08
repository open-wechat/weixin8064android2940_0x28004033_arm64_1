package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.xw0;

/* loaded from: classes2.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f121839d;

    public n(FinderActivityDescUI finderActivityDescUI) {
        this.f121839d = finderActivityDescUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderActivityDescUI finderActivityDescUI = this.f121839d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) finderActivityDescUI, 1, true);
        xw0 xw0Var = finderActivityDescUI.V;
        if (xw0Var == null || (string = xw0Var.getString(10)) == null) {
            string = finderActivityDescUI.getResources().getString(R.string.cj3);
        }
        kotlin.jvm.internal.o.d(string);
        i1Var.q(string, 17, 0);
        i1Var.f198461i = new l(finderActivityDescUI);
        i1Var.f198469q = new m(finderActivityDescUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
