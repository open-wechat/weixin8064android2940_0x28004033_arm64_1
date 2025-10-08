package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.plugin.appbrand.pf;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class p6 extends pf {

    /* renamed from: a */
    public final /* synthetic */ j8 f71318a;

    /* renamed from: b */
    public final /* synthetic */ String f71319b;

    /* renamed from: c */
    public final /* synthetic */ k11.b f71320c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.pluginsdk.res.downloader.model.v[] f71321d;

    /* renamed from: e */
    public final /* synthetic */ CountDownLatch f71322e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f71323f;

    public p6(j8 j8Var, String str, k11.b bVar, com.tencent.mm.pluginsdk.res.downloader.model.v[] vVarArr, CountDownLatch countDownLatch, com.tencent.mm.vfs.r6 r6Var) {
        this.f71318a = j8Var;
        this.f71319b = str;
        this.f71320c = bVar;
        this.f71321d = vVarArr;
        this.f71322e = countDownLatch;
        this.f71323f = r6Var;
    }

    public final void a(long j16, String str) {
        j8 j8Var = this.f71318a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WeAppCoreDownloadPerformer", "notifyFail for urlKey:%s, errCode:%d, errMsg:%s", j8Var.f(), Long.valueOf(j16), str);
        com.tencent.mm.pluginsdk.res.downloader.model.v vVar = new com.tencent.mm.pluginsdk.res.downloader.model.v(j8Var, (Exception) null, 0, 3);
        vVar.f179433j.putBoolean("RESPONSE_KEY_USE_WEAPP_CORE", true);
        this.f71321d[0] = vVar;
        this.f71322e.countDown();
    }
}
