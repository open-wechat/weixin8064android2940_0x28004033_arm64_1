package com.tencent.mm.plugin.wepkg.utils;

import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wepkg.model.a f178281e;

    public l(WepkgCrossProcessTask wepkgCrossProcessTask, com.tencent.mm.plugin.wepkg.model.a aVar) {
        this.f178280d = wepkgCrossProcessTask;
        this.f178281e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178280d;
        wepkgCrossProcessTask.w();
        com.tencent.mm.plugin.wepkg.model.a aVar = this.f178281e;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
    }
}
