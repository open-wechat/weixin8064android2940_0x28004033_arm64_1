package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes.dex */
public class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.b f172265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f172266e;

    public d4(e4 e4Var, zc.b bVar, int i16) {
        this.f172265d = bVar;
        this.f172266e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc.d dVar;
        zc.b bVar = this.f172265d;
        if (bVar == null || (dVar = bVar.f443391a) == null) {
            return;
        }
        ((com.tencent.mm.plugin.webview.luggage.e0) dVar).z(this.f172266e);
    }
}
