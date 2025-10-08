package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class r7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x7 f155730d;

    public r7(x7 x7Var) {
        this.f155730d = x7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$8");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x7 x7Var = this.f155730d;
        x7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onStreamVideoAreaClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        nx3.z zVarJ0 = x7Var.j0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(zVarJ0.G)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "on long video button click without streamVideoUrl!", null);
            SnsMethodCalculate.markEndTimeMs("onStreamVideoAreaClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        } else {
            Context context = x7Var.A;
            if (context instanceof Activity) {
                Intent intent = new Intent();
                intent.setClass(context, SnsAdStreamVideoPlayUI.class);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "use new stream video play UI", null);
                intent.putExtra("KFromTimeLine", true);
                intent.putExtra("KMediaId", com.tencent.mm.sdk.platformtools.z2.a(zVarJ0.G));
                intent.putExtra("KThumUrl", zVarJ0.sightThumbUrl);
                intent.putExtra("KStremVideoUrl", zVarJ0.G);
                intent.putExtra("ForceLandscape", true);
                intent.putExtra("ShareBtnHidden", 1);
                intent.putExtra("KComponentCid", x7Var.x());
                Activity activity = (Activity) context;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(2004);
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent", "onStreamVideoAreaClick", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                x7Var.H++;
                SnsMethodCalculate.markEndTimeMs("onStreamVideoAreaClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", "on long video button click but context not activity!", null);
                SnsMethodCalculate.markEndTimeMs("onStreamVideoAreaClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$8");
    }
}
