package com.tencent.mm.plugin.finder.webview;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f128669d;

    public g(BaseBoxDialogView baseBoxDialogView) {
        this.f128669d = baseBoxDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/BaseBoxDialogView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f128669d.c(4);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/webview/BaseBoxDialogView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
