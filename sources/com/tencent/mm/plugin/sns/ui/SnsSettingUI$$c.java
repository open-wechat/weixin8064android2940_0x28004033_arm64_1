package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final /* synthetic */ class SnsSettingUI$$c implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16 = SnsSettingUI.h;
        Object obj = new Object();
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
        SnsMethodCalculate.markStartTimeMs("lambda$onCreate$2", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        Object obj2 = new Object();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array2 = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
        Iterator it = aw0.b3.n("14360046971871564303").iterator();
        while (it.hasNext()) {
            aw0.t2 t2Var = (aw0.t2) it.next();
            kk3.c0.f290904a.j(t2Var.C);
            aw0.b3.d(t2Var.d());
        }
        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u91cd\u7f6e\u5b8c\u6210", 1).show();
        ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("lambda$onCreate$2", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
