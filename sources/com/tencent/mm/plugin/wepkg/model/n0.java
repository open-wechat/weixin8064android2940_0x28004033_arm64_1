package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f178227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178228e;

    public n0(a aVar, WepkgCrossProcessTask wepkgCrossProcessTask) {
        this.f178227d = aVar;
        this.f178228e = wepkgCrossProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178228e;
        a aVar = this.f178227d;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
        wepkgCrossProcessTask.r();
    }
}
