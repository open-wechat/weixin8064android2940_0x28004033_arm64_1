package com.tencent.mm.plugin.appbrand.appcache;

import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.net.UrlRequest;
import org.chromium.net.apihelpers.CronetRequestCompletionListener;

/* loaded from: classes8.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f71066a = new b0();

    public final UrlRequest a(String url, ArrayList arrayList, com.tencent.mm.vfs.r6 filePath, long j16, CronetRequestCompletionListener listener, di5.p pVar, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(listener, "listener");
        z zVar = new z(filePath, z16);
        zVar.f71680c = listener;
        if (pVar != null) {
            zVar.f71682e = pVar;
        }
        yb.c cVar = yb.b.f433495a;
        UrlRequest.Builder builderNewUrlRequestBuilder = cVar.f433496a.newUrlRequestBuilder(url, zVar, cVar.f433497b);
        builderNewUrlRequestBuilder.setHttpMethod("GET");
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                builderNewUrlRequestBuilder.addHeader((String) lVar.f319907d, (String) lVar.f319908e);
            }
        }
        if (z16 && filePath.m()) {
            filePath.z();
            builderNewUrlRequestBuilder.addHeader("Range", "bytes=" + filePath.z() + '-');
        }
        UrlRequest urlRequestBuild = builderNewUrlRequestBuilder.build();
        rd5.u0 u0Var = rd5.t0.f344539d;
        a0 a0Var = new a0(urlRequestBuild);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(a0Var, j16, null);
        urlRequestBuild.start();
        return urlRequestBuild;
    }
}
