package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class o4 extends com.tencent.mm.plugin.webview.core.d3 {

    /* renamed from: b */
    public final /* synthetic */ PreLoadWebViewUI f174529b;

    public o4(PreLoadWebViewUI preLoadWebViewUI) {
        this.f174529b = preLoadWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void j() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.PreLoadWebViewUI", "onJsReady", null);
        this.f174529b.g9();
    }
}
