package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f148703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBusiResultUI f148704e;

    public x1(RemittanceBusiResultUI remittanceBusiResultUI, View view) {
        this.f148704e = remittanceBusiResultUI;
        this.f148703d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RemittanceBusiResultUI remittanceBusiResultUI = this.f148704e;
        if (remittanceBusiResultUI.f147869s1) {
            View view2 = this.f148703d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            remittanceBusiResultUI.f147876x0.setVisibility(0);
            remittanceBusiResultUI.Q6(remittanceBusiResultUI.f147878y0);
        } else {
            View view3 = this.f148703d;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            remittanceBusiResultUI.f147876x0.setVisibility(8);
            remittanceBusiResultUI.Q6(this.f148703d);
        }
        remittanceBusiResultUI.f147869s1 = !remittanceBusiResultUI.f147869s1;
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiResultUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
