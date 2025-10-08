package com.tencent.mm.plugin.traceroute.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseReportUI f165357d;

    public p(NetworkDiagnoseReportUI networkDiagnoseReportUI) {
        this.f165357d = networkDiagnoseReportUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!x8.K0(NetworkDiagnoseReportUI.f165328m)) {
            r6 r6Var = new r6(NetworkDiagnoseReportUI.f165328m);
            if (r6Var.m()) {
                Intent intent = new Intent("android.intent.action.VIEW");
                i1.e(this.f165357d.getContext(), intent, r6Var, "text/plain", false);
                intent.addFlags(268435456);
                NetworkDiagnoseReportUI networkDiagnoseReportUI = this.f165357d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(networkDiagnoseReportUI, arrayList2.toArray(), "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                networkDiagnoseReportUI.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(networkDiagnoseReportUI, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
