package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f174656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174657f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174658g;

    public x0(FTSBaseWebViewUI fTSBaseWebViewUI, int i16, long j16, String str) {
        this.f174658g = fTSBaseWebViewUI;
        this.f174655d = i16;
        this.f174656e = j16;
        this.f174657f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174658g.f173806x0;
        if (mVar != null) {
            int i16 = this.f174655d;
            long j16 = this.f174656e;
            String str = this.f174657f;
            mVar.m0(i16, j16, str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSBaseWebViewUI", "wxaapp_opsearch resp, ret = %d, reqId = %d, json = %s", Integer.valueOf(i16), Long.valueOf(j16), str);
        }
    }
}
