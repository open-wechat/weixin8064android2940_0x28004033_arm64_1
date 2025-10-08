package com.tencent.mm.plugin.webview.stub;

import android.os.Bundle;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.model.o3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import gx.p1;
import hx.q1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class k0 implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewStubService f173486d;

    public k0(WebViewStubService webViewStubService) {
        this.f173486d = webViewStubService;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        m2.j("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskFailed, downloadId = " + j16, null);
        try {
            String strA = o3.f172977a.a(j16);
            if (strA != null) {
                ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightFail", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                nr3.z.b(4001006, strA);
                SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightFail", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            }
            Iterator it = ((ArrayList) this.f173486d.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                Bundle bundle = new Bundle();
                bundle.putLong("download_manager_downloadid", j16);
                ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
                bundle.putCharSequence("download_manager_appid", aVarC != null ? aVarC.field_appId : "");
                bundle.putInt("download_manager_errcode", i16);
                webViewStubCallbackWrapper.f173737d.callback(1003, bundle);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskFailed, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        m2.j("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskFinished, downloadId = " + j16, null);
        try {
            ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            o3.f172977a.c(j16, aVarC.field_autoInstall);
            Iterator it = ((ArrayList) this.f173486d.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                Bundle bundle = new Bundle();
                bundle.putLong("download_manager_downloadid", j16);
                bundle.putCharSequence("download_manager_appid", aVarC.field_appId);
                webViewStubCallbackWrapper.f173737d.callback(1002, bundle);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskFinished, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
        try {
            Iterator it = ((ArrayList) this.f173486d.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
                if (aVarC != null) {
                    long j19 = aVarC.field_totalSize;
                    if (j19 != 0) {
                        long j26 = aVarC.field_downloadedSize;
                        int i16 = (int) ((j26 / j19) * 100.0d);
                        float f16 = (j26 * 100.0f) / j19;
                        Bundle bundle = new Bundle();
                        bundle.putLong("download_manager_downloadid", j16);
                        bundle.putInt("download_manager_progress", i16);
                        bundle.putFloat("download_manager_progress_float", f16);
                        bundle.putString("download_manager_appid", aVarC.field_appId);
                        webViewStubCallbackWrapper.f173737d.callback(1007, bundle);
                    }
                }
                m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "loadDownloadProgress failed, downloadId = " + j16, null);
                return;
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskProgressChanged, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        m2.j("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskResumed, downloadId = " + j16, null);
        try {
            String strA = o3.f172977a.a(j16);
            if (strA != null) {
                ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightResume", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                nr3.z.b(4001005, strA);
                SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightResume", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            }
            Iterator it = ((ArrayList) this.f173486d.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                Bundle bundle = new Bundle();
                bundle.putLong("download_manager_downloadid", j16);
                ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
                bundle.putCharSequence("download_manager_appid", aVarC != null ? aVarC.field_appId : "");
                webViewStubCallbackWrapper.f173737d.callback(1011, bundle);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskRemoved, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        m2.j("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskPaused, downloadId = " + j16, null);
        try {
            String strA = o3.f172977a.a(j16);
            if (strA != null) {
                ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightPause", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                nr3.z.b(4001004, strA);
                SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightPause", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            }
            Iterator it = ((ArrayList) this.f173486d.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                Bundle bundle = new Bundle();
                bundle.putLong("download_manager_downloadid", j16);
                ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
                bundle.putCharSequence("download_manager_appid", aVarC != null ? aVarC.field_appId : "");
                webViewStubCallbackWrapper.f173737d.callback(1010, bundle);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskRemoved, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        m2.j("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskResumed, downloadId = " + j16, null);
        try {
            Iterator it = ((ArrayList) this.f173486d.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                Bundle bundle = new Bundle();
                bundle.putLong("download_manager_downloadid", j16);
                ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
                bundle.putCharSequence("download_manager_appid", aVarC != null ? aVarC.field_appId : "");
                webViewStubCallbackWrapper.f173737d.callback(1012, bundle);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskRemoved, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        m2.j("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskRemoved, downloadId = " + j16, null);
        try {
            Iterator it = ((ArrayList) this.f173486d.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                Bundle bundle = new Bundle();
                bundle.putLong("download_manager_downloadid", j16);
                ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
                bundle.putCharSequence("download_manager_appid", aVarC != null ? aVarC.field_appId : "");
                webViewStubCallbackWrapper.f173737d.callback(1008, bundle);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.WebViewUI.IFileDownloadCallback", "onTaskRemoved, ex = " + e16.getMessage(), null);
        }
    }
}
