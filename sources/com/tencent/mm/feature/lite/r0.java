package com.tencent.mm.feature.lite;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class r0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f63311a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63312b;

    public r0(i iVar, String str, WxaLiteAppStartReport wxaLiteAppStartReport) {
        this.f63311a = str;
        this.f63312b = wxaLiteAppStartReport;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        m2.e("MicroMsg.LiteAppFeatureService", "page-level liteapp async update success, appId: %s", str);
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63312b;
        wxaLiteAppStartReport.f27533p = true;
        wxaLiteAppStartReport.f27532o = System.currentTimeMillis() - wxaLiteAppStartReport.f27531n;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE_FAILED, i16);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        m2.j("MicroMsg.LiteAppFeatureService", "page-level liteapp async update success, appId: %s", this.f63311a);
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63312b;
        wxaLiteAppStartReport.f27533p = true;
        wxaLiteAppStartReport.f27532o = System.currentTimeMillis() - wxaLiteAppStartReport.f27531n;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter == null || wxaLiteAppInfo == null) {
            return;
        }
        liteAppReporter.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE_SUCCESS, wxaLiteAppInfo.iLinkVersion);
    }
}
