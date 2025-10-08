package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class nn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f160034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f160035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsSightPlayerUI f160036f;

    public nn(SnsSightPlayerUI snsSightPlayerUI, TimeLineObject timeLineObject, String str) {
        this.f160036f = snsSightPlayerUI;
        this.f160034d = timeLineObject;
        this.f160035e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        mt3.o1 o1Var = mt3.o1.Sight;
        int i16 = o1Var.f306781d;
        TimeLineObject timeLineObject = this.f160034d;
        SnsSightPlayerUI snsSightPlayerUI = this.f160036f;
        if (i16 != 0) {
            mt3.s1.b(mt3.n1.DetailInVideo, timeLineObject.Id, SnsSightPlayerUI.K6(snsSightPlayerUI) == null ? "" : SnsSightPlayerUI.K6(snsSightPlayerUI).uxInfo, 1, o1Var.f306781d, timeLineObject.UserName, null, timeLineObject.Id, 0L, 0, 0);
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("key_snsad_statextstr", timeLineObject.statExtStr);
        ADInfo aDInfoK6 = SnsSightPlayerUI.K6(snsSightPlayerUI);
        String strB = this.f160035e;
        if (aDInfoK6 != null) {
            strB = pw3.x0.b(strB, SnsSightPlayerUI.K6(snsSightPlayerUI).uxInfo);
        }
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("rawUrl", strB);
        intent.putExtra("useJs", true);
        pw3.x0.x0(new SnsAdClick(SnsSightPlayerUI.L6(snsSightPlayerUI), 5, SnsSightPlayerUI.R6(snsSightPlayerUI).field_snsId, 18, 0));
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new mn(this, intent));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$2");
    }
}
