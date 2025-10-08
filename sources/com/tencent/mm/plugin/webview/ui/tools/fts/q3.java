package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class q3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f174562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174563f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174564g;

    public q3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, int i16, long j16, String str) {
        this.f174564g = fTSWeAppBaseWebViewUI;
        this.f174561d = i16;
        this.f174562e = j16;
        this.f174563f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174564g.f173806x0;
        if (mVar != null) {
            int i16 = this.f174561d;
            long j16 = this.f174562e;
            String str = this.f174563f;
            mVar.m0(i16, j16, str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "wxaapp_opsearch resp, ret = %d, reqId = %d, json = %s", Integer.valueOf(i16), Long.valueOf(j16), str);
        }
    }
}
