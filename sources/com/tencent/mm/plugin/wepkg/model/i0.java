package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f178211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178212e;

    public i0(a aVar, WepkgCrossProcessTask wepkgCrossProcessTask) {
        this.f178211d = aVar;
        this.f178212e = wepkgCrossProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178212e;
        a aVar = this.f178211d;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
        wepkgCrossProcessTask.r();
    }
}
