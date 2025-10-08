package com.tencent.mm.plugin.webview.luggage;

import com.tencent.tmassistantsdk.protocol.ProtocolPackage;

/* loaded from: classes6.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f172658d;

    /* renamed from: e */
    public final /* synthetic */ a1 f172659e;

    public y0(a1 a1Var, String str, String str2) {
        this.f172659e = a1Var;
        this.f172658d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f172659e.f172106a.f443451i.f443429i.loadData(this.f172658d, "text/html", ProtocolPackage.ServerEncoding);
    }
}
