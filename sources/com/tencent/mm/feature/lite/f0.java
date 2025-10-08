package com.tencent.mm.feature.lite;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;

/* loaded from: classes12.dex */
public class f0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63215a;

    public f0(i iVar, WxaLiteAppStartReport wxaLiteAppStartReport) {
        this.f63215a = wxaLiteAppStartReport;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        LiteAppReporter liteAppReporter = this.f63215a.I;
        if (liteAppReporter != null) {
            liteAppReporter.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE_FAILED, i16);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        LiteAppReporter liteAppReporter = this.f63215a.I;
        if (liteAppReporter == null || wxaLiteAppInfo == null) {
            return;
        }
        liteAppReporter.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE_SUCCESS, wxaLiteAppInfo.iLinkVersion);
    }
}
