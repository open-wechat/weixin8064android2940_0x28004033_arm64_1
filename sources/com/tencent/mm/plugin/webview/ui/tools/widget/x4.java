package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y5 f177431d;

    public x4(y5 y5Var) {
        this.f177431d = y5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f177431d.t();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
