package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ zc.o0 f172208d;

    public j2(zc.o0 o0Var) {
        this.f172208d = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f172208d.a();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuggageWebCoreStash", e16, "", new Object[0]);
        }
    }
}
