package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f178226e;

    public m0(WepkgCrossProcessTask wepkgCrossProcessTask, a aVar) {
        this.f178225d = wepkgCrossProcessTask;
        this.f178226e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178225d;
        wepkgCrossProcessTask.w();
        a aVar = this.f178226e;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
    }
}
