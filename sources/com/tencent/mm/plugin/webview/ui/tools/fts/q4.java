package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class q4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f174565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PreLoadWebViewUI f174566e;

    public q4(PreLoadWebViewUI preLoadWebViewUI, Runnable runnable) {
        this.f174566e = preLoadWebViewUI;
        this.f174565d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = PreLoadWebViewUI.C3;
        this.f174566e.c9(this.f174565d);
    }
}
