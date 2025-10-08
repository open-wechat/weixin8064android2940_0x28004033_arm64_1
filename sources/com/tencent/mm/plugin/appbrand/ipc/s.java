package com.tencent.mm.plugin.appbrand.ipc;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandProxyUIProcessTask$ProcessResult f74022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f74023e;

    public s(v vVar, AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        this.f74023e = vVar;
        this.f74022d = appBrandProxyUIProcessTask$ProcessResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f74023e;
        if (vVar.mProxyUI == null) {
            return;
        }
        ((AppBrandProcessProxyUI) vVar.mProxyUI).K6(this.f74022d);
    }
}
