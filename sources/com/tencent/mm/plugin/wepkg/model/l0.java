package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f178221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178222e;

    public l0(a aVar, WepkgCrossProcessTask wepkgCrossProcessTask) {
        this.f178221d = aVar;
        this.f178222e = wepkgCrossProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178222e;
        a aVar = this.f178221d;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
        wepkgCrossProcessTask.r();
    }
}
