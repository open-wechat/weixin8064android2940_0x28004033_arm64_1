package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f155769d;

    public t0(u0 u0Var) {
        this.f155769d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingLbsComp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f155769d;
        u0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("addClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        u0Var.f155789z++;
        SnsMethodCalculate.markEndTimeMs("addClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 1);
        intent.putExtra("kwebmap_slat", u0.N(u0Var).I.f315165a);
        intent.putExtra("kwebmap_lng", u0.N(u0Var).I.f315166b);
        intent.putExtra("kwebmap_scale", u0.N(u0Var).I.f315167c);
        intent.putExtra("kPoiName", u0.N(u0Var).I.f315169e);
        intent.putExtra("Kwebmap_locaion", u0.N(u0Var).I.f315168d);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingBorderedComp", "locatint to slat " + u0.N(u0Var).I.f315165a + ", slong " + u0.N(u0Var).I.f315166b + ", " + u0.N(u0Var).I.f315169e, null);
        oq4.l.n(u0Var.f155306d, oa.b.LOCATION, ".ui.RedirectUI", intent, 2002);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingLbsComp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp$1");
    }
}
