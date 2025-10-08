package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q0 f155607d;

    public m0(q0 q0Var) {
        this.f155607d = q0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iO;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = this.f155607d;
        if (!q0Var.f155688z) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$008", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        q0Var.A++;
        SnsMethodCalculate.markEndTimeMs("access$008", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        o2 o2Var = q0Var.f155687y;
        if (o2Var != null) {
            try {
                Button buttonU = o2Var instanceof z2 ? ((z2) o2Var).U() : o2Var instanceof u4 ? ((u4) o2Var).n0() : null;
                if (buttonU != null) {
                    buttonU.performClick();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingFullScreenFloatBarComp", "onClick noBtn found, comp=" + q0Var.f155687y, null);
                }
                iO = q0Var.f155687y.O();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFullScreenFloatBarComp", "onClick exp=" + e16.toString(), null);
            }
        } else {
            iO = 0;
        }
        StringBuilder sb6 = new StringBuilder("onClick, clickCount=");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        int i16 = q0Var.A;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        sb6.append(i16);
        sb6.append(", btnClickCount=");
        sb6.append(iO);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", sb6.toString(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp$1");
    }
}
