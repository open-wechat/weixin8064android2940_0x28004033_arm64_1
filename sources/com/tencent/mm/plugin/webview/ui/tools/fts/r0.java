package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174575f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174576g;

    public r0(BaseSearchWebViewUI baseSearchWebViewUI, int i16, String str, String str2) {
        this.f174576g = baseSearchWebViewUI;
        this.f174573d = i16;
        this.f174574e = str;
        this.f174575f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f174576g.e9().P(this.f174573d, this.f174574e, this.f174575f, "", "onSimilarEmoticonReady");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "wxaapp_opsearch resp, ret = %d, errMsg = %s, json = %s", Integer.valueOf(this.f174573d), this.f174574e, this.f174575f);
    }
}
