package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f155734d;

    public s(y yVar) {
        this.f155734d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iO;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f155734d;
        if (!yVar.C || (yVar.B instanceof u4)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$4");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$408", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        yVar.D++;
        SnsMethodCalculate.markEndTimeMs("access$408", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        o2 o2Var = yVar.B;
        if (o2Var != null) {
            try {
                Button buttonU = o2Var instanceof z2 ? ((z2) o2Var).U() : o2Var instanceof u4 ? ((u4) o2Var).n0() : null;
                if (buttonU != null) {
                    buttonU.performClick();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "onClick noBtn found, comp=" + yVar.B, null);
                }
                iO = yVar.B.O();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "onClick exp=" + e16.toString(), null);
            }
        } else {
            iO = 0;
        }
        StringBuilder sb6 = new StringBuilder("onClick, clickCount=");
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        int i16 = yVar.D;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
        sb6.append(i16);
        sb6.append(", btnClickCount=");
        sb6.append(iO);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", sb6.toString(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFloatBarCompWrapper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$4");
    }
}
