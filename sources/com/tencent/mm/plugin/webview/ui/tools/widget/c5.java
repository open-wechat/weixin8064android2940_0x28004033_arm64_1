package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.l30;
import wq4.m30;
import wq4.wi;

/* loaded from: classes13.dex */
public final class c5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f176977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wi f176978e;

    public c5(k5 k5Var, wi wiVar) {
        this.f176977d = k5Var;
        this.f176978e = wiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$MPMyCommentItemAdapter$BizCommentViewHolder$update$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k5 k5Var = this.f176977d;
        k5Var.f177206f.s(3);
        y5 y5Var = k5Var.f177206f;
        k5Var.getClass();
        wi info = this.f176978e;
        kotlin.jvm.internal.o.g(info, "info");
        String str = info.f413429i;
        m30 m30Var = info.f413434q;
        if (m30Var != null && !x8.L0(m30Var.f404625d)) {
            int size = info.f413434q.f404625d.size() - 1;
            while (true) {
                if (-1 >= size) {
                    break;
                }
                if (((l30) info.f413434q.f404625d.get(size)).f403713o == 0) {
                    str = ((l30) info.f413434q.f404625d.get(size)).f403705d;
                    break;
                }
                size--;
            }
        }
        kotlin.jvm.internal.o.d(str);
        y5Var.w(str, info.f413425e, true);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/widget/MPWriteCommentLayout$MPMyCommentItemAdapter$BizCommentViewHolder$update$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
