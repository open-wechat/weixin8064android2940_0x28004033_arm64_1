package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f178195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WepkgDownloadProcessTask f178196e;

    public d0(a aVar, WepkgDownloadProcessTask wepkgDownloadProcessTask) {
        this.f178195d = aVar;
        this.f178196e = wepkgDownloadProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgDownloadProcessTask wepkgDownloadProcessTask = this.f178196e;
        a aVar = this.f178195d;
        if (aVar != null) {
            aVar.a(wepkgDownloadProcessTask);
        }
        wepkgDownloadProcessTask.r();
    }
}
