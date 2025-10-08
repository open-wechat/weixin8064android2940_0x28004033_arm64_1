package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f82451d;

    public q(r rVar) {
        this.f82451d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        r rVar = this.f82451d;
        if (rVar.f82453b.m(false)) {
            o0 o0Var = rVar.f82453b;
            k kVar = o0Var.C;
            if (kVar != null && (cVar = o0Var.f82437p) != null) {
                ((p0) kVar).b(cVar.f82341i, n.OTHER_VIDEO_PLAY);
            }
            rVar.f82453b.a("onPageSwitchEnd 1");
            m2.j(rVar.f82453b.f82422a, "onPageSwitchEnd, clearPipVideoRelated", null);
            rVar.f82453b.e(true, true);
        }
    }
}
