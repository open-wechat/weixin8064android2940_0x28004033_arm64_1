package com.tencent.mm.plugin.shake.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class g0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeMsgListUI f152519d;

    public g0(ShakeMsgListUI shakeMsgListUI) {
        this.f152519d = shakeMsgListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeMsgListUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        eq3.t tVar = (eq3.t) this.f152519d.f152351f.getItem(i16);
        if (!x8.K0(tVar.field_tag)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(11316, this.f152519d.f152357o + "," + tVar.field_tag);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", tVar.field_tag);
            oq4.l.j(this.f152519d.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
            rd5.u0 u0Var = rd5.t0.f344539d;
            aq3.a aVar = new aq3.a(shakeActionReportStruct, 201);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.w(aVar, 100L, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeMsgListUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
