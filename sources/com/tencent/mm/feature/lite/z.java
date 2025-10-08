package com.tencent.mm.feature.lite;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes12.dex */
public class z implements ec0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3[] f63361a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63362b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63363c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f63365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f63366f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.OpenExtraData f63367g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f63368h;

    public z(i iVar, r3[] r3VarArr, i40.f0 f0Var, WxaLiteAppStartReport wxaLiteAppStartReport, String str, Context context, Bundle bundle, LiteAppCenter.OpenExtraData openExtraData) {
        this.f63368h = iVar;
        this.f63361a = r3VarArr;
        this.f63362b = f0Var;
        this.f63363c = wxaLiteAppStartReport;
        this.f63364d = str;
        this.f63365e = context;
        this.f63366f = bundle;
        this.f63367g = openExtraData;
    }

    @Override // ec0.e
    public void a(String str) {
        m2.j("MicroMsg.LiteAppFeatureService", "checkGameLiteApp onError: " + str, null);
        r3 r3Var = this.f63361a[0];
        if (r3Var != null) {
            r3Var.cancel();
        }
        i.da(this.f63368h, this.f63362b, false);
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63363c;
        wxaLiteAppStartReport.f27533p = false;
        wxaLiteAppStartReport.f27532o = System.currentTimeMillis() - wxaLiteAppStartReport.f27531n;
        wxaLiteAppStartReport.I.logStart(StartAction.EXTERNAL_PACKAGE_LOADING_FAILED);
        com.tencent.mm.plugin.lite.logic.z0.r().L(this.f63364d, false, false, 23, wxaLiteAppStartReport.f27532o);
    }

    @Override // ec0.e
    public void onSuccess(String str) {
        m2.j("MicroMsg.LiteAppFeatureService", "checkGameLiteApp onSuccess: " + str, null);
        r3 r3Var = this.f63361a[0];
        if (r3Var != null) {
            r3Var.cancel();
        }
        WxaLiteAppInfo wxaLiteAppInfoX = com.tencent.mm.plugin.lite.logic.z0.r().x(str, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63363c;
        wxaLiteAppStartReport.f27532o = jCurrentTimeMillis - wxaLiteAppStartReport.f27531n;
        i40.f0 f0Var = this.f63362b;
        i iVar = this.f63368h;
        if (wxaLiteAppInfoX == null) {
            i.da(iVar, f0Var, false);
            wxaLiteAppStartReport.f27533p = false;
            com.tencent.mm.plugin.lite.logic.z0.r().L(str, false, false, 23, wxaLiteAppStartReport.f27532o);
        } else {
            i.da(iVar, f0Var, true);
            wxaLiteAppStartReport.f27533p = true;
            wxaLiteAppStartReport.I.logStart(StartAction.EXTERNAL_PACKAGE_LOADING_SUCCESS);
            wxaLiteAppStartReport.I.logStart(StartAction.START_FROM_CACHE, 0L);
            this.f63368h.Vc(this.f63365e, this.f63366f, this.f63363c, wxaLiteAppInfoX, this.f63367g, this.f63362b);
        }
    }
}
