package com.tencent.mm.feature.lite;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes12.dex */
public class c0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63200a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63201b;

    public c0(i iVar, WxaLiteAppStartReport wxaLiteAppStartReport, i40.f0 f0Var) {
        this.f63200a = wxaLiteAppStartReport;
        this.f63201b = f0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        LiteAppReporter liteAppReporter = this.f63200a.I;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.STRICT_MODE_CANCEL);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new b0(this));
    }
}
