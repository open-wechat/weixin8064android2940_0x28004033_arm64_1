package com.tencent.mm.feature.lite;

import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.storage.WxaLiteAppInfo;

/* loaded from: classes12.dex */
public class d1 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppReporter f63205a;

    public d1(i iVar, LiteAppReporter liteAppReporter) {
        this.f63205a = liteAppReporter;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        this.f63205a.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE_FAILED, i16);
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        if (wxaLiteAppInfo != null) {
            this.f63205a.logStart(StartAction.ASYNC_CHECK_PACKAGE_UPDATE_SUCCESS, wxaLiteAppInfo.iLinkVersion);
        }
    }
}
