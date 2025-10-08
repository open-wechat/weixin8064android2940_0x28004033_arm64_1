package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f178209e;

    public h0(WepkgCrossProcessTask wepkgCrossProcessTask, a aVar) {
        this.f178208d = wepkgCrossProcessTask;
        this.f178209e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178208d;
        wepkgCrossProcessTask.w();
        a aVar = this.f178209e;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
    }
}
