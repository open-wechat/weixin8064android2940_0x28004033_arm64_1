package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97599d;

    /* renamed from: e */
    public final /* synthetic */ n7 f97600e;

    public d7(c75.s0 s0Var, n7 n7Var) {
        this.f97599d = s0Var;
        this.f97600e = n7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f97599d;
        sf2.q qVar = (sf2.q) s0Var.f20435i;
        if (qVar != null && qVar.f355527e == -1) {
            View viewN = s0Var.n(R.id.oah);
            if (viewN != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$onCreateViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$onCreateViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = s0Var.n(R.id.lbo);
            if (viewN2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$onCreateViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$onCreateViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            di5.a aVar = this.f97600e.f98392e;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedEmptyConvert$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
