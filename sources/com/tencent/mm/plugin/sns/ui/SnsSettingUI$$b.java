package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class SnsSettingUI$$b implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16 = SnsSettingUI.h;
        Object obj = new Object();
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
        SnsMethodCalculate.markStartTimeMs("lambda$onCreate$1", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        Object obj2 = new Object();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array2 = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
        com.tencent.mm.sdk.platformtools.r4.G().C("SnsSpring2025_ShowPostRedDot", false);
        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u91cd\u7f6e\u5b8c\u6210", 1).show();
        ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("lambda$onCreate$1", "com.tencent.mm.plugin.sns.ui.SnsSettingUI");
        ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsSettingUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
