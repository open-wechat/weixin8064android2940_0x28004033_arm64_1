package com.tencent.mm.feature.lite;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes12.dex */
public class h0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f63219a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63220b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f63221c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f63222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.OpenExtraData f63223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63224f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63225g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f63226h;

    public h0(i iVar, r3 r3Var, WxaLiteAppStartReport wxaLiteAppStartReport, Context context, Bundle bundle, LiteAppCenter.OpenExtraData openExtraData, i40.f0 f0Var, String str) {
        this.f63226h = iVar;
        this.f63219a = r3Var;
        this.f63220b = wxaLiteAppStartReport;
        this.f63221c = context;
        this.f63222d = bundle;
        this.f63223e = openExtraData;
        this.f63224f = f0Var;
        this.f63225g = str;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        r3 r3Var = this.f63219a;
        if (r3Var != null) {
            r3Var.cancel();
        }
        m2.s("MicroMsg.LiteAppFeatureService", "checkLiteApp fail:" + str, null);
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63220b;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            long j16 = i16;
            liteAppReporter.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE_FAILED, j16);
            wxaLiteAppStartReport.I.logStart(StartAction.GET_PACKAGE_INFO_FINAL_FAILED, j16);
        }
        wxaLiteAppStartReport.f27533p = false;
        wxaLiteAppStartReport.f27532o = System.currentTimeMillis() - wxaLiteAppStartReport.f27531n;
        com.tencent.mm.plugin.lite.logic.z0.r().L(str, false, false, i16 == 8 ? 24 : i16 == 9 ? 20 : i16 == 10 ? 25 : 23, wxaLiteAppStartReport.f27532o);
        i40.f0 f0Var = this.f63224f;
        if (f0Var != null) {
            if (i16 != 9) {
                f0Var.fail();
            } else {
                f0Var.cancel();
            }
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        r3 r3Var = this.f63219a;
        if (r3Var != null) {
            r3Var.cancel();
        }
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63220b;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null && wxaLiteAppInfo != null) {
            liteAppReporter.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE_SUCCESS, wxaLiteAppInfo.iLinkVersion);
            wxaLiteAppStartReport.I.logStart(StartAction.START_FROM_CACHE, 0L);
        }
        wxaLiteAppStartReport.f27533p = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport2 = this.f63220b;
        wxaLiteAppStartReport.f27532o = jCurrentTimeMillis - wxaLiteAppStartReport2.f27531n;
        this.f63226h.Vc(this.f63221c, this.f63222d, wxaLiteAppStartReport2, wxaLiteAppInfo, this.f63223e, this.f63224f);
        com.tencent.mm.plugin.lite.logic.z0.r().L(this.f63225g, false, true, i16 == 1 ? 2 : i16 == 8 ? 4 : i16 == 10 ? 5 : 3, wxaLiteAppStartReport.f27532o);
        i40.f0 f0Var = this.f63224f;
        if (f0Var != null) {
            if (i16 != 9) {
                f0Var.success();
            } else {
                f0Var.cancel();
            }
        }
    }
}
