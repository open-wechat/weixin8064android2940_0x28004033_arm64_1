package com.tencent.mm.feature.lite;

import android.os.Bundle;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class j implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppStartReport f63260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f63261b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f63262c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f63263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppBaseView f63264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i40.s f63265f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f63266g;

    public j(i iVar, WxaLiteAppStartReport wxaLiteAppStartReport, LiteAppReporter liteAppReporter, LiteAppReporter liteAppReporter2, Bundle bundle, WxaLiteAppBaseView wxaLiteAppBaseView, i40.s sVar) {
        this.f63266g = iVar;
        this.f63260a = wxaLiteAppStartReport;
        this.f63261b = liteAppReporter;
        this.f63262c = liteAppReporter2;
        this.f63263d = bundle;
        this.f63264e = wxaLiteAppBaseView;
        this.f63265f = sVar;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        m2.s("MicroMsg.LiteAppFeatureService", "checkLiteApp fail:" + str, null);
        this.f63260a.f27533p = false;
        StartAction startAction = StartAction.SYNC_CHECK_PACKAGE_UPDATE_FAILED;
        long j16 = i16;
        LiteAppReporter liteAppReporter = this.f63261b;
        liteAppReporter.logStart(startAction, j16);
        liteAppReporter.logStart(StartAction.GET_PACKAGE_INFO_FINAL_FAILED, j16);
        i40.s sVar = this.f63265f;
        if (sVar != null) {
            sVar.fail();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f63260a;
        wxaLiteAppStartReport.f27533p = true;
        wxaLiteAppStartReport.f27532o = System.currentTimeMillis() - wxaLiteAppStartReport.f27531n;
        if (wxaLiteAppInfo != null) {
            this.f63261b.logStart(StartAction.SYNC_CHECK_PACKAGE_UPDATE_SUCCESS, wxaLiteAppInfo.iLinkVersion);
        }
        this.f63262c.logStart(StartAction.START_FROM_CACHE, 0L);
        this.f63266g.Wc(this.f63263d, this.f63260a, wxaLiteAppInfo, this.f63264e, this.f63265f);
    }
}
