package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.u20;

/* loaded from: classes8.dex */
public final class q4 implements v6 {

    /* renamed from: t */
    public static final h4 f80186t = new h4(null);

    /* renamed from: u */
    public static final WxaPkgLoadProgress f80187u = new WxaPkgLoadProgress(0, 0, 0);

    /* renamed from: b */
    public final m6 f80188b;

    /* renamed from: c */
    public final y6 f80189c;

    /* renamed from: d */
    public final u20 f80190d;

    /* renamed from: e */
    public final i6 f80191e;

    /* renamed from: f */
    public final String f80192f;

    /* renamed from: g */
    public final di5.l f80193g;

    /* renamed from: h */
    public final di5.p f80194h;

    /* renamed from: i */
    public final di5.l f80195i;

    /* renamed from: j */
    public final com.tencent.mm.plugin.appbrand.appcache.m5 f80196j;

    /* renamed from: k */
    public final oh5.g f80197k;

    /* renamed from: l */
    public final ConcurrentLinkedQueue f80198l;

    /* renamed from: m */
    public int f80199m;

    /* renamed from: n */
    public final ConcurrentLinkedQueue f80200n;

    /* renamed from: o */
    public final AtomicBoolean f80201o;

    /* renamed from: p */
    public boolean f80202p;

    /* renamed from: q */
    public WxaPkgLoadProgress f80203q;

    /* renamed from: r */
    public long f80204r;

    /* renamed from: s */
    public long f80205s;

    public q4(m6 request, di5.l onSuccess, di5.p onError, di5.l onProgress, y6 cgiExecutor, u20 cgiCommRequestSource, i6 i6Var, String str) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onError, "onError");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(cgiExecutor, "cgiExecutor");
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        this.f80188b = request;
        this.f80189c = cgiExecutor;
        this.f80190d = cgiCommRequestSource;
        this.f80191e = i6Var;
        this.f80192f = str;
        this.f80193g = new l4(this, onSuccess);
        this.f80194h = new j4(this, onError);
        this.f80195i = new k4(onProgress, this);
        this.f80196j = request.h();
        this.f80197k = oh5.h.a(new m4(this));
        this.f80198l = new ConcurrentLinkedQueue();
        this.f80199m = -1;
        this.f80200n = new ConcurrentLinkedQueue();
        this.f80201o = new AtomicBoolean(false);
    }

    public final com.tencent.mm.plugin.appbrand.appcache.b4 a() {
        return (com.tencent.mm.plugin.appbrand.appcache.b4) ((oh5.n) this.f80197k).getValue();
    }

    public final void b(com.tencent.mm.plugin.appbrand.appcache.s sVar) {
        String strD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", "prepare to move wxapkg to new dir", null);
        String str = sVar != null ? sVar.field_pkgPath : null;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "prepare to move wxapkg to new dir, path is null", null);
            return;
        }
        String strG = com.tencent.mm.plugin.appbrand.appcache.n8.g(sVar.field_appId, str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "prepare to move wxapkg to new dir, origin path: ".concat(str), null);
        if (!com.tencent.mm.vfs.w6.y(str, strG, true)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "move wxapkg to new dir, move fail, new path: " + strG, null);
            return;
        }
        try {
            kotlin.jvm.internal.o.d(strG);
            strD = WxaPkgWrappingInfo.d(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(strG)));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "get file md5 fail", e16);
            strD = null;
        }
        if (strD == null) {
            strD = "";
        }
        if (kotlin.jvm.internal.o.b(strD, sVar.field_versionMd5) || kotlin.jvm.internal.o.b(strD, sVar.field_NewMd5)) {
            sVar.field_pkgPath = strG;
            if (com.tencent.mm.plugin.appbrand.appcache.aa.a(a(), sVar)) {
                ((com.tencent.mm.plugin.appbrand.appcache.y8) ((com.tencent.mm.plugin.appbrand.appcache.w3) bv4.n0.c(com.tencent.mm.plugin.appbrand.appcache.w3.class))).fa(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", "update dir success", null);
            } else {
                sVar.field_pkgPath = str;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "check md5 fail after file move", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", "move wxapkg to new dir success", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01f7  */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.tencent.mm.plugin.appbrand.launching.y6] */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.q4.c():void");
    }
}
