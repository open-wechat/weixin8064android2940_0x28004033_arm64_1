package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaPluginCodeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.af5;
import wq4.ke;
import wq4.l53;

/* loaded from: classes8.dex */
public abstract class r4 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final l53[] a(ke keVar, x6 request) {
        boolean z16;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(request, "request");
        if (((keVar == null || (linkedList = keVar.f403070d) == null) ? -1 : linkedList.size()) <= 0) {
            return null;
        }
        l53[] l53VarArr = new l53[3];
        kotlin.jvm.internal.o.d(keVar);
        Iterator it = keVar.f403070d.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            l53 l53Var = (l53) it.next();
            if (l53Var == null) {
                it.remove();
            } else {
                af5 req_package_info = l53Var.f403757n;
                kotlin.jvm.internal.o.f(req_package_info, "req_package_info");
                if (request instanceof af5) {
                    af5 af5Var = (af5) request;
                    if (kotlin.jvm.internal.o.b(req_package_info.f394743d, af5Var.f394743d)) {
                        String str = req_package_info.f394745f;
                        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = af5Var.f394745f;
                        if (kotlin.jvm.internal.o.b(str, str2 != null ? str2 : "") && req_package_info.f394746g == af5Var.f394746g && req_package_info.f394747h == af5Var.f394747h) {
                            z16 = false;
                        }
                    }
                    z16 = true;
                } else {
                    if (kotlin.jvm.internal.o.b(req_package_info.f394743d, request.f80500d) && req_package_info.f394746g == request.f80502f && req_package_info.f394747h == request.f80503g) {
                        String str3 = req_package_info.f394745f;
                        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = request.f80501e;
                        if (!kotlin.jvm.internal.o.b(str3, str4 != null ? str4 : "")) {
                            String str5 = req_package_info.f394745f;
                            if (!(str5 == null || str5.length() == 0) || !kotlin.jvm.internal.o.b(ModulePkgInfo.MAIN_MODULE_NAME, request.f80501e)) {
                            }
                        }
                        z16 = false;
                    }
                    z16 = true;
                }
                if (!z16) {
                    it.remove();
                    if (l53Var.f403755i) {
                        l53VarArr[2] = l53Var;
                    } else if (l53Var.f403756m) {
                        l53VarArr[1] = l53Var;
                    } else {
                        l53VarArr[0] = l53Var;
                    }
                }
            }
        }
        return l53VarArr;
    }

    public static final /* synthetic */ List b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo = (WxaAttributes$WxaPluginCodeInfo) it.next();
            kotlin.jvm.internal.o.g(wxaAttributes$WxaPluginCodeInfo, "<this>");
            WxaPluginPkgInfo wxaPluginPkgInfo = new WxaPluginPkgInfo();
            wxaPluginPkgInfo.provider = wxaAttributes$WxaPluginCodeInfo.f73012d;
            wxaPluginPkgInfo.version = wxaAttributes$WxaPluginCodeInfo.f73013e;
            wxaPluginPkgInfo.f71042md5 = wxaAttributes$WxaPluginCodeInfo.f73014f;
            wxaPluginPkgInfo.prefixPath = wxaAttributes$WxaPluginCodeInfo.f73015g;
            wxaPluginPkgInfo.contexts = wxaAttributes$WxaPluginCodeInfo.f73017i;
            arrayList.add(wxaPluginPkgInfo);
        }
        return arrayList;
    }

    public static final /* synthetic */ m6 c(WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo, int i16) {
        u6 t6Var;
        String string;
        kotlin.jvm.internal.o.g(wxaAttributes$WxaPluginCodeInfo, "<this>");
        String provider = wxaAttributes$WxaPluginCodeInfo.f73012d;
        kotlin.jvm.internal.o.f(provider, "provider");
        boolean z16 = true;
        int i17 = !com.tencent.mm.sdk.platformtools.x8.K0(wxaAttributes$WxaPluginCodeInfo.f73019n) ? 1 : 0;
        if (i16 > 0) {
            t6Var = new t6(i16, 0L, 2, null);
        } else if (wxaAttributes$WxaPluginCodeInfo.f73016h) {
            t6Var = new s6(wxaAttributes$WxaPluginCodeInfo.f73013e, false, null, 6, null);
        } else {
            String str = wxaAttributes$WxaPluginCodeInfo.f73020o;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                int i18 = wxaAttributes$WxaPluginCodeInfo.f73013e;
                String str2 = wxaAttributes$WxaPluginCodeInfo.f73020o;
                t6Var = new s6(i18, false, (str2 == null || (string = wk5.n0.q0(str2).toString()) == null) ? null : wk5.i0.r(string, " ", "", false), 2, null);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(wxaAttributes$WxaPluginCodeInfo.f73019n)) {
                t6Var = new t6(wxaAttributes$WxaPluginCodeInfo.f73013e, 0L, 2, null);
            } else {
                String versionDesc = wxaAttributes$WxaPluginCodeInfo.f73019n;
                kotlin.jvm.internal.o.f(versionDesc, "versionDesc");
                t6Var = new r6(versionDesc);
            }
        }
        return new m6(provider, "", 6, i17, t6Var, false);
    }
}
