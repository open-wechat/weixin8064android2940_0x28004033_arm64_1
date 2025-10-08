package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f178205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178206e;

    public f0(a aVar, WepkgCrossProcessTask wepkgCrossProcessTask) {
        this.f178205d = aVar;
        this.f178206e = wepkgCrossProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178206e;
        a aVar = this.f178205d;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
        wepkgCrossProcessTask.r();
    }
}
