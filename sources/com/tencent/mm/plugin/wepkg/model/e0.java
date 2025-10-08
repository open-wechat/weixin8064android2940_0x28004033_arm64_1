package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f178200e;

    public e0(WepkgCrossProcessTask wepkgCrossProcessTask, a aVar) {
        this.f178199d = wepkgCrossProcessTask;
        this.f178200e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178199d;
        wepkgCrossProcessTask.w();
        a aVar = this.f178200e;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
    }
}
