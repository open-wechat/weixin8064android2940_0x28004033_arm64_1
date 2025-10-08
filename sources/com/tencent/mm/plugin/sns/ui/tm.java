package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class tm implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSettingUI f160656d;

    public tm(SnsSettingUI snsSettingUI) {
        this.f160656d = snsSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSettingUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f160656d.getContext());
        r1Var.t("\u6e05\u7406\u591a\u5c11\uff08\u5206\u949f\uff09\u4ee5\u524d\u7684\u670b\u53cb\u5708");
        r1Var.f(Boolean.TRUE);
        r1Var.b(new sm(this));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSettingUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$1");
    }
}
