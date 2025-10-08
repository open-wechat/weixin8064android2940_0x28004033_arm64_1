package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.l53;

/* loaded from: classes8.dex */
public final class y3 implements com.tencent.mm.plugin.appbrand.appcache.ea {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q4 f80521a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f4 f80522b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k11.c[] f80523c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l53 f80524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e65.b f80525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k11.b[] f80526f;

    public y3(q4 q4Var, f4 f4Var, k11.c[] cVarArr, l53 l53Var, e65.b bVar, k11.b[] bVarArr) {
        this.f80521a = q4Var;
        this.f80522b = f4Var;
        this.f80523c = cVarArr;
        this.f80524d = l53Var;
        this.f80525e = bVar;
        this.f80526f = bVarArr;
    }

    @Override // k11.d
    public void a(Object obj) {
        WxaPkgLoadProgress progressInfo = (WxaPkgLoadProgress) obj;
        kotlin.jvm.internal.o.g(progressInfo, "progressInfo");
        f4.a(this.f80522b, progressInfo);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.ea
    public void b(k11.b request) {
        kotlin.jvm.internal.o.g(request, "request");
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f80521a.f80198l;
        if (concurrentLinkedQueue != null) {
            ((LinkedList) request.f285567p).addAll(concurrentLinkedQueue);
        }
    }

    @Override // k11.d
    public void c(String appId, k11.c errCode, Object obj) {
        com.tencent.mm.plugin.appbrand.appcache.fa faVar = (com.tencent.mm.plugin.appbrand.appcache.fa) obj;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(errCode, "errCode");
        boolean zE = ph5.z.E(this.f80523c, errCode);
        e65.b bVar = this.f80525e;
        if (zE) {
            f4.b(this.f80522b, errCode, faVar, this.f80524d);
            bVar.a(null);
        } else {
            bVar.resume();
        }
        k11.b bVar2 = this.f80526f[0];
        if (bVar2 != null) {
            this.f80521a.f80200n.remove(bVar2);
        }
    }
}
