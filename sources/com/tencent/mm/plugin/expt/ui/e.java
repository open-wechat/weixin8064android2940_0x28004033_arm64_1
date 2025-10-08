package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptAppDebugUI f94294d;

    public e(ExptAppDebugUI exptAppDebugUI) {
        this.f94294d = exptAppDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oy1.e.Hb().getClass();
        List listA = qy1.b.f().a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = (ArrayList) listA;
        if (arrayList3.size() > 0) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((qy1.a) it.next()).f340896d));
            }
        }
        if (arrayList2.size() > 0) {
            int size = arrayList2.size();
            String[] strArr = new String[size];
            for (int i16 = 0; i16 < size; i16++) {
                strArr[i16] = arrayList2.get(i16) + "";
            }
            com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(this.f94294d.getContext(), strArr);
            b0Var.i(0);
            b0Var.f198850t = new d(this, b0Var, strArr);
            b0Var.l();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
