package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import wq4.vv;
import wq4.xv;

/* loaded from: classes4.dex */
public class f3 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u4 f155446a;

    public f3(u4 u4Var) {
        this.f155446a = u4Var;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$4");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$4");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$4");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", " AdLandingPagesProxy.Callback, errType=" + i16 + ", errNo=" + i17, null);
        u4 u4Var = this.f155446a;
        if (i16 == 0 && i17 == 0) {
            xv xvVar = new xv();
            try {
                xvVar.parseFrom((byte[]) obj);
            } catch (IOException e16) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadApkBtnComp", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
            }
            if (!TextUtils.isEmpty(xvVar.f414659e)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", "opening url " + xvVar.f414659e, null);
                Intent intent = new Intent();
                intent.putExtra("rawUrl", xvVar.f414659e);
                intent.putExtra("showShare", true);
                oq4.l.j(u4Var.f155306d, "webview", ".ui.tools.WebViewUI", intent, null);
                u4.S(u4Var).k(10);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 26);
            } else if (xvVar.f414658d != null) {
                if (u4.T(u4Var).f315122y1) {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.y(1958, 27);
                    u4.T(u4Var).f315123z1 = xvVar.f414658d.f412888u;
                    u4.T(u4Var).f315117t1 = xvVar.f414658d.f412886s;
                    u4.T(u4Var).f315116s1 = xvVar.f414658d.f412887t;
                    nx3.c cVarT = u4.T(u4Var);
                    vv vvVar = xvVar.f414658d;
                    cVarT.f315121x1 = vvVar.f412889v;
                    str = vvVar.f412885r;
                    if (TextUtils.isEmpty(u4.T(u4Var).f315117t1) || TextUtils.isEmpty(u4.T(u4Var).f315116s1) || u4.T(u4Var).f315121x1 == 0) {
                        u4.T(u4Var).f315122y1 = false;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadApkBtnComp", "[DoNetSceneState], useGameDownloadWidget, but wxAppInfo is empty", null);
                        g0Var.y(1958, 28);
                    }
                } else {
                    str = "";
                }
                if (!u4.T(u4Var).f315122y1) {
                    u4.T(u4Var).f315123z1 = xvVar.f414658d.f412877g;
                    u4.T(u4Var).f315117t1 = xvVar.f414658d.f412875e;
                    u4.T(u4Var).f315116s1 = xvVar.f414658d.f412876f;
                    u4.T(u4Var).f315121x1 = xvVar.f414658d.f412880m;
                    str = xvVar.f414658d.f412874d + "";
                }
                u4.S(u4Var).k(6);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", "[DoNetSceneState] PkgInfoResp, name=" + u4.T(u4Var).f315123z1 + ", useGameDownloadWidget=" + u4.T(u4Var).f315122y1 + ", fileSize=" + u4.T(u4Var).f315121x1 + ", apkId=" + str + ", url=" + u4.T(u4Var).f315116s1, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadApkBtnComp", "resp is null", null);
                u4.S(u4Var).k(5);
            }
        } else {
            u4.S(u4Var).k(5);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 25);
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$4");
    }
}
