package com.tencent.mm.plugin.sns.ui.listener;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import rg0.j1;

/* loaded from: classes4.dex */
public class e implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ q2 f159768d;

    public e(f fVar, q2 q2Var) {
        this.f159768d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$2$1");
        j1.i();
        j1.n().f345592b.d(this.f159768d);
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$2$1");
    }
}
