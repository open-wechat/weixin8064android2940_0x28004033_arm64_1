package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.pluginsdk.model.app.u4;

/* loaded from: classes15.dex */
public class q2 implements u4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f91759a;

    public q2(r2 r2Var) {
        this.f91759a = r2Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.u4
    public void a(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MBJsApiGameDownloadManager", "onLaunchAppCallback(launchRet : %s, launchSuccess : %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        r2 r2Var = this.f91759a;
        if (z16) {
            r2Var.f91773d.d(0, "");
        } else {
            r2Var.f91773d.d(809, "");
        }
    }
}
