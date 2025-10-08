package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes10.dex */
public class w4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f77267e;

    public w4(x4 x4Var, String str) {
        this.f77267e = x4Var;
        this.f77266d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        x4 x4Var = this.f77267e;
        x4Var.f77280d.f76840d = -1;
        x4Var.f77280d.f76841e = x4Var.i(this.f77266d, x4Var.f77281e.f76839h);
        x4Var.finishProcess(x4Var.f77280d);
    }
}
