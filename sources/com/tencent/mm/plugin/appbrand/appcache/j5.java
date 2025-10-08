package com.tencent.mm.plugin.appbrand.appcache;

import android.text.TextUtils;
import android.util.SparseLongArray;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.qf;
import com.tencent.mm.plugin.appbrand.vb;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.CronetEngine;
import org.chromium.net.apihelpers.CronetRequestCompletionListener;

/* loaded from: classes8.dex */
public abstract class j5 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f71213a;

    /* renamed from: b, reason: collision with root package name */
    public static final SparseLongArray f71214b = new SparseLongArray();

    /* renamed from: c, reason: collision with root package name */
    public static final long f71215c = TimeUnit.SECONDS.toMillis(30);

    static {
        new AtomicInteger(0);
    }

    public static void a(String str) {
        long j16;
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PkgNetworkOpt", "preConnectHost with EMPTY url", null);
            return;
        }
        SparseLongArray sparseLongArray = f71214b;
        synchronized (sparseLongArray) {
            j16 = sparseLongArray.get(str.hashCode(), 0L);
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (System.currentTimeMillis() - j16 < f71215c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PkgNetworkOpt", "preConnectHost, hit interval control, url:%s, lastPreConnectedTimestamp:%d", str, Long.valueOf(j16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PkgNetworkOpt", "preConnectHost, task start, url:%s", str);
        if (((vb) bv4.n0.c(vb.class)).deliveryInstalled()) {
            yb.c cVar = yb.b.f433495a;
            CronetEngine cronetEngine = cVar.f433496a;
            h5 h5Var = new h5();
            h5Var.addCompletionListener((CronetRequestCompletionListener<? super byte[]>) new i5(str));
            cronetEngine.newUrlRequestBuilder(str, h5Var, cVar.f433497b).setHttpMethod("HEAD").build().start();
        }
    }

    public static void b() {
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_weapp_core_pkg_download, 0) == 1)) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (f71213a) {
                return;
            }
            f71213a = true;
            ((rd5.t0) rd5.t0.f344539d).g(new g5());
            return;
        }
        String url = AppBrandGlobalSystemConfig.b().f72795r;
        if (TextUtils.isEmpty(url)) {
            return;
        }
        qf.f82656a.getClass();
        kotlin.jvm.internal.o.g(url, "url");
        qf.f82657b.preConnect(url);
    }
}
