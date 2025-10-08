package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174399e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174400f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f174401g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174402h;

    public g0(BaseSearchWebViewUI baseSearchWebViewUI, int i16, String str, String str2, String str3) {
        this.f174402h = baseSearchWebViewUI;
        this.f174398d = i16;
        this.f174399e = str;
        this.f174400f = str2;
        this.f174401g = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f174402h.e9().P(this.f174398d, this.f174399e, this.f174400f, this.f174401g, "onSearchWebQueryReady");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onSearchWebQueryReady, ret = %d, errMsg = %s, json = %s", Integer.valueOf(this.f174398d), this.f174399e, this.f174400f);
    }
}
