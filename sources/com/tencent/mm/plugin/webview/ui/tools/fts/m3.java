package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f174505f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174506g;

    public m3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, int i16, String str, int i17) {
        this.f174506g = fTSWeAppBaseWebViewUI;
        this.f174503d = i16;
        this.f174504e = str;
        this.f174505f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174506g.f173806x0;
        if (mVar != null) {
            mVar.l0(this.f174503d, this.f174504e, this.f174505f);
        }
    }
}
