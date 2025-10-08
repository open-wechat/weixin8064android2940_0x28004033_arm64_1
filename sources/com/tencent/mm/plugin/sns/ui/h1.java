package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h1 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.sns.model.q2 f158665d;

    public h1(i1 i1Var, com.tencent.mm.plugin.sns.model.q2 q2Var) {
        this.f158665d = q2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener$2$1");
        rg0.j1.i();
        rg0.j1.n().f345592b.d(this.f158665d);
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener$2$1");
    }
}
