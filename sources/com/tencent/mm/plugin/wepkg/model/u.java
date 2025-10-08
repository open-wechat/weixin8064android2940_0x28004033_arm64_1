package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f178258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r6 f178259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ec0.f f178260g;

    public u(WepkgCrossProcessTask wepkgCrossProcessTask, String str, r6 r6Var, ec0.f fVar) {
        this.f178257d = wepkgCrossProcessTask;
        this.f178258e = str;
        this.f178259f = r6Var;
        this.f178260g = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178257d;
        if (wepkgCrossProcessTask.f178117f) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new t(this));
        }
        wepkgCrossProcessTask.r();
    }
}
