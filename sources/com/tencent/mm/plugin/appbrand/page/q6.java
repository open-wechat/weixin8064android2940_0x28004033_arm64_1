package com.tencent.mm.plugin.appbrand.page;

import java.util.List;

/* loaded from: classes8.dex */
public class q6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r6 f81933d;

    public q6(r6 r6Var) {
        this.f81933d = r6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r6 r6Var = this.f81933d;
        if (r6Var.f81968g.isRunning()) {
            List listT0 = r6Var.f81968g.T0();
            if (listT0 == null || listT0.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageView", "showPageActionSheet appId[%s], url[%s], empty list skip", r6Var.f81968g.getAppId(), r6Var.f81968g.e1());
            } else {
                r6Var.f81968g.z1(listT0, r6Var.f81966e, r6Var.f81967f);
            }
        }
    }
}
