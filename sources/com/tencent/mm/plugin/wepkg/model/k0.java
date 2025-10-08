package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f178220e;

    public k0(WepkgCrossProcessTask wepkgCrossProcessTask, a aVar) {
        this.f178219d = wepkgCrossProcessTask;
        this.f178220e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178219d;
        wepkgCrossProcessTask.w();
        a aVar = this.f178220e;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
    }
}
