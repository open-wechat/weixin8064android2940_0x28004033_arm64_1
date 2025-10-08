package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.l53;

/* loaded from: classes8.dex */
public final class b4 implements com.tencent.mm.plugin.appbrand.appcache.ea {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q4 f79635a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f4 f79636b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l53 f79637c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k11.b[] f79638d;

    public b4(q4 q4Var, f4 f4Var, l53 l53Var, k11.b[] bVarArr) {
        this.f79635a = q4Var;
        this.f79636b = f4Var;
        this.f79637c = l53Var;
        this.f79638d = bVarArr;
    }

    @Override // k11.d
    public void a(Object obj) {
        WxaPkgLoadProgress progressInfo = (WxaPkgLoadProgress) obj;
        kotlin.jvm.internal.o.g(progressInfo, "progressInfo");
        f4.a(this.f79636b, progressInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.ea
    public void b(k11.b request) {
        kotlin.jvm.internal.o.g(request, "request");
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f79635a.f80198l;
        if (concurrentLinkedQueue != null) {
            ((LinkedList) request.f285567p).addAll(concurrentLinkedQueue);
        }
    }

    @Override // k11.d
    public void c(String appId, k11.c errCode, Object obj) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(errCode, "errCode");
        f4.b(this.f79636b, errCode, (com.tencent.mm.plugin.appbrand.appcache.fa) obj, this.f79637c);
        k11.b bVar = this.f79638d[0];
        if (bVar != null) {
            this.f79635a.f80200n.remove(bVar);
        }
    }
}
