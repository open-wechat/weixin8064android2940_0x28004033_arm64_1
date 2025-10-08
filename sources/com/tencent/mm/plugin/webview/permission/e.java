package com.tencent.mm.plugin.webview.permission;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f173354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f173355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f173356f;

    public e(d dVar, int i16, a aVar) {
        this.f173356f = dVar;
        this.f173354d = i16;
        this.f173355e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.LuggageGetA8Key", "WebView-Trace Use Outer GetA8key Result CallBack", null);
        d dVar = this.f173356f;
        d.a(dVar, dVar.f173343q, this.f173354d, 0, 0, "", dVar.f173344r, this.f173355e);
    }
}
