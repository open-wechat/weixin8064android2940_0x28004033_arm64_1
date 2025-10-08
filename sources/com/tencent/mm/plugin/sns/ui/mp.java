package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class mp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTagPartlyUI f159948d;

    public mp(SnsTagPartlyUI snsTagPartlyUI) {
        this.f159948d = snsTagPartlyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsTagPartlyUI snsTagPartlyUI = this.f159948d;
        if (SnsTagPartlyUI.K6(snsTagPartlyUI) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTagPartlyUI", "The adapter is null..", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$5");
            return;
        }
        Object tag = view.getTag();
        if (tag == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTagPartlyUI", "The tag is null..", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$5");
        } else {
            if (!(tag instanceof Integer)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTagPartlyUI", "The tag is not a instance of Integer.", null);
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$5");
                return;
            }
            com.tencent.mm.plugin.sns.storage.l2 l2Var = (com.tencent.mm.plugin.sns.storage.l2) SnsTagPartlyUI.K6(snsTagPartlyUI).getItem(((Integer) tag).intValue());
            SnsTagPartlyUI snsTagPartlyUI2 = this.f159948d;
            snsTagPartlyUI2.f157669g = tw4.e1.P(snsTagPartlyUI2, null, null, true, true, new lp(this));
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.f3(3, l2Var.field_tagId, l2Var.field_tagName));
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTagPartlyUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$5");
        }
    }
}
