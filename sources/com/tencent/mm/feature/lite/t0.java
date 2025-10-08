package com.tencent.mm.feature.lite;

import android.os.Bundle;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;

/* loaded from: classes12.dex */
public class t0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63321a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f63322b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaseView f63323c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i40.s f63324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f63325e;

    public t0(i iVar, WxaLiteAppStartReport wxaLiteAppStartReport, Bundle bundle, WxaLiteAppBaseView wxaLiteAppBaseView, i40.s sVar) {
        this.f63325e = iVar;
        this.f63321a = wxaLiteAppStartReport;
        this.f63322b = bundle;
        this.f63323c = wxaLiteAppBaseView;
        this.f63324d = sVar;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63321a;
        wxaLiteAppStartReport.f27533p = false;
        wxaLiteAppStartReport.f27532o = System.currentTimeMillis() - wxaLiteAppStartReport.f27531n;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            long j16 = i16;
            liteAppReporter.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE_FAILED, j16);
            wxaLiteAppStartReport.I.logStart(StartAction.GET_PACKAGE_INFO_FINAL_FAILED, j16);
        }
        i40.s sVar = this.f63324d;
        if (sVar != null) {
            sVar.fail();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63321a;
        wxaLiteAppStartReport.f27533p = true;
        wxaLiteAppStartReport.f27532o = System.currentTimeMillis() - wxaLiteAppStartReport.f27531n;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null && wxaLiteAppInfo != null) {
            liteAppReporter.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE_SUCCESS, wxaLiteAppInfo.iLinkVersion);
            wxaLiteAppStartReport.I.logStart(StartAction.START_FROM_CACHE, 0L);
        }
        this.f63325e.Wc(this.f63322b, this.f63321a, wxaLiteAppInfo, this.f63323c, this.f63324d);
    }
}
