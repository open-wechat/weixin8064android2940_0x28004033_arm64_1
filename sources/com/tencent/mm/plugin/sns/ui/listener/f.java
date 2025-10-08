package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.u1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.dialog.t1;
import rg0.j1;
import wq4.mv5;

/* loaded from: classes4.dex */
public class f implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f159771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f159772b;

    public f(c cVar, SnsInfo snsInfo) {
        this.f159772b = cVar;
        this.f159771a = snsInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        q2 q2Var;
        String str2;
        int i16;
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$2");
        SnsInfo snsInfo = this.f159771a;
        String snsId = snsInfo.getSnsId();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        c cVar = this.f159772b;
        View view = cVar.f159749e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        u1 u1Var = (u1) view.getTag();
        if (u1Var != null) {
            boolean zE = r2.e(snsId);
            mv5 mv5Var = u1Var.f160679e;
            if (zE) {
                q2Var = new q2(r2.n(snsId), 6, mv5Var);
                j1.i();
                j1.n().f345592b.g(q2Var);
            } else {
                q2Var = new q2(r2.n(snsId), 4, mv5Var);
                j1.i();
                j1.n().f345592b.g(q2Var);
            }
            r3 r3VarP = tw4.e1.P(c.a(cVar), c.a(cVar).getString(R.string.f46545yv), c.a(cVar).getString(R.string.j9z), true, true, new e(this, q2Var));
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            cVar.f159755n = r3VarP;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            if (mv5Var != null) {
                i16 = mv5Var.f405210m;
                str2 = mv5Var.f405204d;
            } else {
                str2 = "";
                i16 = 0;
            }
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.N(snsInfo, i16, str2, 1);
            qz3.g gVar = qz3.g.f341232a;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            View view2 = cVar.f159749e;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            gVar.a(view2, 0);
            gx3.v0 v0Var = gx3.v0.f256925a;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            String str3 = cVar.f159750f;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
            v0Var.a(9, str3, 2, u1Var.f160678d);
        }
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$2");
    }
}
