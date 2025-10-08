package com.tencent.mm.pluginsdk.ui.span;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class e1 implements View.OnClickListener {
    public e1(h1 h1Var) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/span/SpanProcessor$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != null) {
            m2.j("MicroMsg.SpanProcessor", "shouldPerformClick and click", null);
            view.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/span/SpanProcessor$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
