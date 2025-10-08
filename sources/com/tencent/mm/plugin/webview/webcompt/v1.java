package com.tencent.mm.plugin.webview.webcompt;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes6.dex */
public final class v1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f177752d;

    public v1(y1 y1Var) {
        this.f177752d = y1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/webcompt/WebComptTagJsApiHandler$debugListener$2$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        y1 y1Var = this.f177752d;
        boolean z16 = !wk5.n0.K(y1Var.f177764d);
        if (z16) {
            Context context = view.getContext();
            StringBuilder sb6 = new StringBuilder("[webCompts]\n            ");
            Collection collectionValues = y1Var.f177765e.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            sb6.append(ph5.n0.e0(collectionValues, "\n\n", null, null, 0, null, u1.f177747d, 30, null));
            sb6.append("\n\n            ");
            sb6.append(f1.f177608e.f());
            sb6.append("\n            ");
            tw4.e1.r(context, wk5.b0.b(sb6.toString()), "");
        }
        ie0.a.i(z16, this, "com/tencent/mm/plugin/webview/webcompt/WebComptTagJsApiHandler$debugListener$2$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return z16;
    }
}
