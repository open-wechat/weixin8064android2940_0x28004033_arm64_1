package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f178213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178214e;

    public j0(a aVar, WepkgCrossProcessTask wepkgCrossProcessTask) {
        this.f178213d = aVar;
        this.f178214e = wepkgCrossProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178214e;
        a aVar = this.f178213d;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
        wepkgCrossProcessTask.r();
    }
}
