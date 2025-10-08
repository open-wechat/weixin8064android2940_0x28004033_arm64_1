package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.u1;
import com.tencent.mm.ui.widget.dialog.t1;
import wq4.mv5;

/* loaded from: classes4.dex */
public class d implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f159761a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f159762b;

    public d(c cVar, SnsInfo snsInfo) {
        this.f159762b = cVar;
        this.f159761a = snsInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        int i16;
        String str2;
        mv5 mv5Var;
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        c cVar = this.f159762b;
        View view = cVar.f159749e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        u1 u1Var = (u1) view.getTag();
        if (u1Var == null || (mv5Var = u1Var.f160679e) == null) {
            i16 = 0;
            str2 = "";
        } else {
            i16 = mv5Var.f405210m;
            str2 = mv5Var.f405204d;
        }
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.N(this.f159761a, i16, str2, 2);
        gx3.v0 v0Var = gx3.v0.f256925a;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        String str3 = cVar.f159750f;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        v0Var.a(9, str3, 2, u1Var.f160678d);
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$1");
    }
}
