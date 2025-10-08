package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.kr2;

/* loaded from: classes.dex */
public final class v10 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128059d;

    public v10(t40 t40Var) {
        this.f128059d = t40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        boolean z16 = true;
        boolean z17 = j9Var != null && j9Var.f99557a;
        t40 t40Var = this.f128059d;
        if (z17) {
            String strE = np2.c.e(t40Var.getActivity());
            if (strE != null && strE.length() != 0) {
                z16 = false;
            }
            if (z16) {
                View viewFindViewById = t40Var.findViewById(R.id.lqo);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                s65.a1.h(viewFindViewById, new t10(t40Var));
                View viewFindViewById2 = t40Var.findViewById(R.id.lqo);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$4", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$4", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView = (TextView) t40Var.findViewById(R.id.lqp);
                kr2 kr2Var = j9Var.f99558b;
                if (kr2Var == null || (str = kr2Var.f403374f) == null) {
                    str = "";
                }
                textView.setText(str);
                t40Var.findViewById(R.id.lqo).setOnClickListener(new u10(j9Var, t40Var));
                return;
            }
        }
        View viewFindViewById3 = t40Var.findViewById(R.id.lqo);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$4", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$4", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
