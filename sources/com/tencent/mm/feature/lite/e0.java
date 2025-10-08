package com.tencent.mm.feature.lite;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes12.dex */
public class e0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63206a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63207b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f63208c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f63209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f63210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63211f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.OpenExtraData f63212g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f63213h;

    public e0(i iVar, WxaLiteAppStartReport wxaLiteAppStartReport, i40.f0 f0Var, Context context, Bundle bundle, boolean z16, WxaLiteAppStartReport wxaLiteAppStartReport2, LiteAppCenter.OpenExtraData openExtraData) {
        this.f63213h = iVar;
        this.f63206a = wxaLiteAppStartReport;
        this.f63207b = f0Var;
        this.f63208c = context;
        this.f63209d = bundle;
        this.f63210e = z16;
        this.f63211f = wxaLiteAppStartReport2;
        this.f63212g = openExtraData;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        LiteAppReporter liteAppReporter = this.f63206a.I;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.STRICT_MODE_RETRY);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new d0(this));
    }
}
