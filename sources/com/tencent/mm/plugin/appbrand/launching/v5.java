package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import wq4.af5;
import wq4.k53;
import wq4.ke;
import wq4.l53;
import wq4.o14;
import wq4.u20;
import wq4.xi3;

/* loaded from: classes8.dex */
public final class v5 implements y6 {

    /* renamed from: a */
    public static final v5 f80390a = new v5();

    /* renamed from: b */
    public static final ConcurrentHashMap f80391b = new ConcurrentHashMap();

    public static final k53 c(x6 x6Var, String str) {
        int i16;
        k53 k53Var = new k53();
        k53Var.f402899d = f80390a.d(x6Var);
        k53Var.f402901f = x6Var.f80506m;
        boolean z16 = true;
        if (x6Var.f80508o) {
            k53Var.f402903h = true;
            k53Var.f402902g = x6Var.f80504h;
        } else {
            k53Var.f402902g = x6Var.f80504h;
        }
        String str2 = x6Var.f80505i;
        if (!(str2 == null || str2.length() == 0)) {
            k53Var.f402906n = x6Var.f80505i;
        }
        String str3 = x6Var.f80509p;
        if (str3 != null && str3.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            k53Var.f402908p = x6Var.f80509p;
            k53Var.f402903h = false;
        }
        if (com.tencent.mm.plugin.appbrand.appcache.g0.a(k53Var.f402899d.f394747h)) {
            try {
                if (k53Var.f402899d.f394746g == 6) {
                    i16 = new rj.v(((ua) com.tencent.mm.plugin.appbrand.app.h9.Ma(ua.class)).G0(k53Var.f402899d.f394743d, k53Var.f402906n)).f346451d;
                } else {
                    a5 a5Var = (a5) com.tencent.mm.plugin.appbrand.app.h9.Ma(a5.class);
                    af5 af5Var = k53Var.f402899d;
                    String strX0 = a5Var.x0(af5Var.f394743d, af5Var.f394747h);
                    if (strX0 == null) {
                        strX0 = "";
                    }
                    i16 = new rj.v(new JSONObject(strX0).optLong("dev_key")).f346451d;
                }
                k53Var.f402905m = i16;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcherUtils", "GetDownloadUrlReqItem.fillDevUin(" + k53Var.f402899d.f394743d + ", " + k53Var.f402899d.f394747h + "), throwable=" + th6, null);
            }
        }
        StringBuilder sb6 = new StringBuilder("createNewProtocolReqItemList$buildBasicItem(");
        sb6.append(str);
        sb6.append(")appId:");
        sb6.append(k53Var.f402899d.f394743d);
        sb6.append(", packageType:");
        sb6.append(k53Var.f402899d.f394746g);
        sb6.append(", module:");
        String str4 = k53Var.f402899d.f394745f;
        if (str4 == null) {
            str4 = "";
        }
        sb6.append(str4);
        sb6.append(", version_desc:");
        String str5 = k53Var.f402906n;
        if (str5 == null) {
            str5 = "";
        }
        sb6.append(str5);
        sb6.append(", dev_uin:");
        sb6.append(rj.v.a(k53Var.f402905m));
        sb6.append(", need_latest_version:");
        sb6.append(k53Var.f402903h);
        sb6.append(", semver:");
        String str6 = k53Var.f402908p;
        sb6.append(str6 != null ? str6 : "");
        sb6.append(", versionType:");
        sb6.append(k53Var.f402899d.f394747h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", sb6.toString(), null);
        return k53Var;
    }

    public static final String f(xi3 xi3Var) {
        return "GetWxaAppCDNDownloadUrlRequest(appId:" + xi3Var.f414342e + " version:" + xi3Var.f414343f + " moduleName:" + xi3Var.f414347m + " pacakgeType:" + xi3Var.f414345h + " scene:" + xi3Var.f414355u + ')';
    }

    public static final k53 g(com.tencent.mm.plugin.appbrand.appcache.u uVar) {
        k53 k53Var = new k53();
        af5 af5Var = new af5();
        k53Var.f402899d = af5Var;
        af5Var.f394743d = uVar.D().f414342e;
        k53Var.f402902g = uVar.D().f414343f;
        k53Var.f402899d.f394746g = uVar.D().f414345h;
        k53Var.f402899d.f394745f = uVar.D().f414347m;
        k53Var.f402901f = 0;
        return k53Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y6
    public void a(x6 request, di5.l onSuccess, di5.q onError, int i16, u20 cgiCommRequestSource, String str) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onError, "onError");
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        l53[] l53VarArr = (l53[]) f80391b.remove(request);
        if (l53VarArr != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "waitForDownloadUrl, intercepted by PreGet with " + request, null);
            if (ph5.z.Q(l53VarArr, 0) != null) {
                onSuccess.invoke(l53VarArr);
                return;
            }
        }
        if (!request.f80508o && ph5.z.D(na5.a.f309579b, request.f80502f)) {
            int i17 = q5.f80206a;
            p5 p5Var = p5.f80007b;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "goNewCgi: %b,appId: %s", true, request.f80500d);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new t5(str, onError, request, i16, cgiCommRequestSource, onSuccess, null), 2, null);
    }

    public final List b(x6 x6Var) {
        kotlin.jvm.internal.o.g(x6Var, "<this>");
        LinkedList linkedList = new LinkedList();
        k53 k53VarC = c(x6Var, "gzip");
        k53VarC.f402900e = null;
        k53VarC.f402904i = false;
        linkedList.add(k53VarC);
        if (com.tencent.mm.plugin.appbrand.appcache.g0.a(x6Var.f80503g)) {
            return linkedList;
        }
        k53 k53VarC2 = c(x6Var, "zstd");
        k53VarC2.f402900e = null;
        k53VarC2.f402904i = true;
        linkedList.add(k53VarC2);
        if (x6Var.f80507n > 0) {
            k53 k53VarC3 = c(x6Var, "patch");
            o14 o14Var = new o14();
            k53VarC3.f402900e = o14Var;
            o14Var.f406184d = x6Var.f80507n;
            o14Var.f406185e = 0;
            k53VarC3.f402904i = false;
            linkedList.add(k53VarC3);
        }
        return linkedList;
    }

    public final af5 d(x6 x6Var) {
        af5 af5Var = new af5();
        af5Var.f394743d = x6Var.f80500d;
        int i16 = x6Var.f80502f;
        if (ph5.z.D(na5.a.f309581d, i16) || ph5.z.D(na5.a.f309580c, i16)) {
            af5Var.f394745f = null;
        } else {
            af5Var.f394745f = x6Var.f80501e;
        }
        af5Var.f394746g = x6Var.f80502f;
        af5Var.f394747h = x6Var.f80503g;
        return af5Var;
    }

    public final void e(List inRequestList, di5.l onSuccess, di5.q onError, int i16, u20 cgiCommRequestSource, String str) {
        kotlin.jvm.internal.o.g(inRequestList, "inRequestList");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onError, "onError");
        kotlin.jvm.internal.o.g(cgiCommRequestSource, "cgiCommRequestSource");
        if (inRequestList.size() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "waitForBatchGetDownloadUrl, use single routine instead, with " + ph5.n0.V(inRequestList), null);
            a((x6) inRequestList.get(0), new r5(onSuccess), onError, i16, cgiCommRequestSource, str);
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList(inRequestList);
        Iterator it = linkedList2.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            x6 x6Var = (x6) next;
            l53[] l53VarArr = (l53[]) f80391b.remove(x6Var);
            if (l53VarArr != null && ph5.z.Q(l53VarArr, 0) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "waitForBatchGetDownloadUrl, intercepted by PreGet with " + x6Var, null);
                it.remove();
                for (l53 l53Var : l53VarArr) {
                    if (l53Var != null) {
                        linkedList.add(l53Var);
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "waitForBatchGetDownloadUrl, inRequestList.size=" + inRequestList.size() + ", realRequestList.size=" + linkedList2.size() + ", preGetRespItemList.size=" + linkedList.size(), null);
        if (linkedList2.size() > 0) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new s5(str, onSuccess, onError, linkedList2, i16, cgiCommRequestSource, linkedList, null), 2, null);
            return;
        }
        ke keVar = new ke();
        keVar.f403070d.addAll(linkedList);
        onSuccess.invoke(keVar);
    }
}
