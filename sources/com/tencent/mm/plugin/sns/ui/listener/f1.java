package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import vr.v1;

/* loaded from: classes4.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159774d;

    public f1(i iVar) {
        this.f159774d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$8");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof String)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$8");
            return;
        }
        SnsInfo snsInfoJ1 = l4.ic().J1((String) view.getTag());
        if (snsInfoJ1 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$8");
            return;
        }
        if (!snsInfoJ1.isAd()) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$8");
            return;
        }
        m2.j("MicroMsg.TimelineClickListener", "click the ad tailLink button", null);
        i iVar = this.f159774d;
        ADInfo aDInfoU = i.u(iVar, snsInfoJ1);
        if (aDInfoU == null) {
            m2.e("MicroMsg.TimelineClickListener", "the adInfo is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$8");
            return;
        }
        if (x8.K0(aDInfoU.adActionExtTailLink)) {
            m2.e("MicroMsg.TimelineClickListener", "the adActionExtTailLink is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$8");
            return;
        }
        m2.j("MicroMsg.TimelineClickListener", "open webview url : " + aDInfoU.adActionExtTailLink, null);
        Intent intent = new Intent();
        intent.putExtra("jsapiargs", new Bundle());
        intent.putExtra("useJs", true);
        String strB = pw3.x0.b(aDInfoU.adActionExtTailLink, aDInfoU.uxInfo);
        pw3.x0.c(intent, aDInfoU.uxInfo);
        intent.putExtra("rawUrl", strB);
        iVar.v(intent);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.z(intent, i.s(iVar));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/listener/TimelineClickListener$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$8");
    }
}
