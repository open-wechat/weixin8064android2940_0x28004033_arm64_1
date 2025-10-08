package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.view.View;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.MvCardActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import f74.k8;
import java.util.ArrayList;
import pp2.fb;
import tw4.u7;
import vj.i9;
import vz1.o1;
import wq4.zk0;

/* loaded from: classes7.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f146351d;

    public p(n nVar) {
        this.f146351d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!eo.i.b()) {
            u7.k(view.getContext(), null);
            ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        rh3.b bVar = (rh3.b) view.getTag();
        boolean zF0 = o1.f0(bVar.f345980a);
        n nVar = this.f146351d;
        if (zF0) {
            m2.j("MicroMsg.OtherViewWrapper", "same song, do release", null);
            MvCardActionReportStruct mvCardActionReportStruct = new MvCardActionReportStruct();
            mvCardActionReportStruct.f56549j = 2L;
            mvCardActionReportStruct.f56550k = 16L;
            fb.b(mvCardActionReportStruct);
            ((k8) ((i9) n0.c(i9.class))).lb();
            if (!nVar.f146332d) {
                q3 q3Var = nVar.f146331c;
                q3Var.sendMessageAtFrontOfQueue(q3Var.obtainMessage(1));
            }
        } else {
            nVar.f146332d = true;
            zk0 zk0Var = bVar.f345980a;
            o1.m0(zk0Var, zk0Var.A1.f394860d.f395678w, Boolean.TRUE, nVar.E().f245476d, nVar.D(bVar.f345981b), Boolean.valueOf(!x8.K0(nVar.f146336h)), nVar.f146334f, nVar.f146333e);
            MvCardActionReportStruct mvCardActionReportStruct2 = new MvCardActionReportStruct();
            mvCardActionReportStruct2.f56549j = 1L;
            mvCardActionReportStruct2.f56550k = 16L;
            fb.b(mvCardActionReportStruct2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/record/ui/viewWrappers/OtherViewWrapper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
