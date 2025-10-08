package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k3 f153022d;

    public a3(k3 k3Var) {
        this.f153022d = k3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initPlayer$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingMusicComponent$initPlayer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k3 k3Var = this.f153022d;
        if (k3Var.T().getState() == 0) {
            ((kotlinx.coroutines.flow.p2) k3Var.X()).e(1);
        } else {
            ((kotlinx.coroutines.flow.p2) k3Var.X()).e(2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingMusicComponent$initPlayer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initPlayer$1");
    }
}
