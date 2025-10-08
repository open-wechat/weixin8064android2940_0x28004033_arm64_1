package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public class x extends a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f178261b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f178262c;

    public x(String str, a aVar) {
        this.f178261b = str;
        this.f178262c = aVar;
    }

    @Override // com.tencent.mm.plugin.wepkg.model.a
    public void a(BaseWepkgProcessTask baseWepkgProcessTask) {
        WepkgCrossProcessTask wepkgCrossProcessTask = new WepkgCrossProcessTask();
        wepkgCrossProcessTask.f178127h = 3006;
        WepkgVersion wepkgVersion = wepkgCrossProcessTask.f178128i;
        wepkgVersion.f178158d = this.f178261b;
        wepkgVersion.f178175x = false;
        boolean zQ = a3.q();
        a aVar = this.f178262c;
        if (zQ) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new m0(wepkgCrossProcessTask, aVar));
        } else {
            wepkgCrossProcessTask.f178134r = new n0(aVar, wepkgCrossProcessTask);
            wepkgCrossProcessTask.d();
        }
    }
}
