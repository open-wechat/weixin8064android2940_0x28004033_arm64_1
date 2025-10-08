package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class vw implements nt0.y7 {

    /* renamed from: a */
    public final /* synthetic */ xw f160877a;

    public vw(xw xwVar) {
        this.f160877a = xwVar;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$13$1");
        xw xwVar = this.f160877a;
        rw rwVar = xwVar.f161700d;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        com.tencent.mm.ui.widget.dialog.r3 r3Var = rwVar.f160490c;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        rw rwVar2 = xwVar.f161700d;
        if (r3Var != null) {
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = rwVar2.f160490c;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            r3Var2.dismiss();
        }
        if (z16) {
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            com.tencent.mm.modelavatar.g.f(str, 3);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.aa().j(str);
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.putExtra("Contact_User", str);
            intent.putExtra("Contact_Scene", 37);
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            if (d3VarN != null && d3VarN.o2()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str + ",37");
                intent.putExtra("Contact_Scene", 37);
            }
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, rw.b(rwVar2));
        } else {
            co.a.makeText(rw.b(rwVar2), rw.b(rwVar2).getString(R.string.fds, 3, -1), 0).show();
        }
        SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$13$1");
    }
}
