package com.tencent.mm.pluginsdk.ui.span;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f1 implements View.OnLongClickListener {
    public f1(h1 h1Var) {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/span/SpanProcessor$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view == null) {
            ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/span/SpanProcessor$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        m2.j("MicroMsg.SpanProcessor", "shouldPerformLongClick and click", null);
        boolean zPerformLongClick = view.performLongClick();
        ie0.a.i(zPerformLongClick, this, "com/tencent/mm/pluginsdk/ui/span/SpanProcessor$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zPerformLongClick;
    }
}
