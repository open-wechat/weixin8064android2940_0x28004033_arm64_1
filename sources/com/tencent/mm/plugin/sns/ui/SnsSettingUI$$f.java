package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final /* synthetic */ class SnsSettingUI$$f implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16 = SnsSettingUI.h;
        Object obj = new Object();
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
        SnsMethodCalculate.markStartTimeMs("lambda$onCreate$5", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        Object obj2 = new Object();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array2 = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
        if (kx3.g.f()) {
            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u53ef\u4ee5\u51fa\u7ea2\u70b9", 1).show();
        } else if (kx3.g.v()) {
            kx3.g gVar = kx3.g.f294502d;
            if (gVar.u()) {
                tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u7ea2\u70b9\u5df2\u7ecf\u66dd\u5149", 1).show();
            } else if (!gVar.j()) {
                tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u540e\u53f0\u914d\u7f6e\u4e0d\u652f\u6301", 1).show();
            }
        } else {
            tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u6ca1\u6709\u53d1\u8868\u5165\u53e3", 1).show();
        }
        ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("lambda$onCreate$5", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
