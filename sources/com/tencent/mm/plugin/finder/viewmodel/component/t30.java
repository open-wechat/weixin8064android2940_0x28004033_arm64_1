package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.yd6;

/* loaded from: classes.dex */
public final class t30 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd6 f127832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t40 f127833e;

    public t30(yd6 yd6Var, t40 t40Var) {
        this.f127832d = yd6Var;
        this.f127833e = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$needCompleteAccountUi$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yd6 yd6Var = this.f127832d;
        if (yd6Var == null || (string = yd6Var.getString(3)) == null) {
            string = "";
        }
        if (string.length() > 0) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string);
            oq4.l.n(this.f127833e.getActivity(), "webview", ".ui.tools.WebViewUI", intent, 31121);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$needCompleteAccountUi$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
