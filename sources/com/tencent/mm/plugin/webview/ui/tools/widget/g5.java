package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.wi;

/* loaded from: classes7.dex */
public final class g5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f177068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wi f177069e;

    public g5(k5 k5Var, wi wiVar) {
        this.f177068d = k5Var;
        this.f177069e = wiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$MPMyCommentItemAdapter$updateCommentContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k5 k5Var = this.f177068d;
        Context context = k5Var.f177204d;
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = k5Var.f177204d.getString(R.string.anl);
        aVar.f198335s = "";
        aVar.W = k5Var.f177204d.getResources().getColor(R.color.Red_100);
        aVar.f198338v = c05.b.a(context).getString(R.string.f46338t0);
        aVar.E = new f5(this.f177069e, k5Var);
        aVar.f198339w = c05.b.a(context).getString(R.string.apj);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$MPMyCommentItemAdapter$updateCommentContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
