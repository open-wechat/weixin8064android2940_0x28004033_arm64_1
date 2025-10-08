package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f174570e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174571f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174572g;

    public r(BaseSOSWebViewUI baseSOSWebViewUI, int i16, long j16, String str) {
        this.f174572g = baseSOSWebViewUI;
        this.f174569d = i16;
        this.f174570e = j16;
        this.f174571f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174572g.f173806x0;
        if (mVar != null) {
            int i16 = this.f174569d;
            long j16 = this.f174570e;
            String str = this.f174571f;
            mVar.m0(i16, j16, str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "wxaapp_opsearch resp, ret = %d, reqId = %d, json = %s", Integer.valueOf(i16), Long.valueOf(j16), str);
        }
    }
}
