package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class xw implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rw f161700d;

    public xw(rw rwVar) {
        this.f161700d = rwVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$13");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof jw) {
            jw jwVar = (jw) view.getTag();
            jwVar.getClass();
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(null);
            rw rwVar = this.f161700d;
            if (zK0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeLineClickEvent", "show source profile fail, username is null", null);
                co.a.makeText(rw.b(rwVar), rw.b(rwVar).getString(R.string.fds, 3, -1), 0).show();
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$13");
                return;
            }
            rg0.j1.i();
            com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            jwVar.getClass();
            com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(null, true);
            if (d3VarN != null && d3VarN.h1().equals(null)) {
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.putExtra("Contact_User", (String) null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, ((String) null) + ",37");
                intent.putExtra("Contact_Scene", 37);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, rw.b(rwVar));
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$13");
                return;
            }
            ((nt0.w6) nt0.x7.a()).a(null, "", new vw(this));
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(rw.b(rwVar), rw.b(rwVar).getString(R.string.f46545yv), rw.b(rwVar).getString(R.string.f46576zq), true, true, new ww(this, jwVar));
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            rwVar.f160490c = r3VarP;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$13");
    }
}
