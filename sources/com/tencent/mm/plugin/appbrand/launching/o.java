package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import wq4.g20;
import wq4.kd;
import wq4.oh5;
import wq4.p70;

/* loaded from: classes8.dex */
public final class o implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de5.c f79959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f79960e;

    public o(de5.c cVar, int i16) {
        this.f79959d = cVar;
        this.f79960e = i16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        AppBrandCgiPrefetchedResp appBrandCgiPrefetchedResp;
        com.tencent.mm.modelbase.f fVar;
        String str;
        kd baseResponse;
        oh5 oh5Var;
        kd baseResponse2;
        Object next;
        kd kdVar;
        String str2 = "";
        try {
            fVar = (com.tencent.mm.modelbase.f) this.f79959d.get(10000L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
            appBrandCgiPrefetchedResp = new AppBrandCgiPrefetchedResp("", -1, "Timeout");
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            g20 g20Var = (g20) fVar.f66523d;
            if ((g20Var == null || (kdVar = g20Var.BaseResponse) == null || kdVar.f403044d != 0) ? false : true) {
                LinkedList resp_item_list = g20Var.f399572e;
                kotlin.jvm.internal.o.f(resp_item_list, "resp_item_list");
                Iterator it = resp_item_list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((p70) next).f407159d == this.f79960e) {
                        break;
                    }
                }
                p70 p70Var = (p70) next;
                if (p70Var == null) {
                    appBrandCgiPrefetchedResp = new AppBrandCgiPrefetchedResp("", -1, "Response item not found");
                    return appBrandCgiPrefetchedResp;
                }
                String str3 = p70Var.f407160e;
                if (str3 == null) {
                    str3 = "";
                }
                int i16 = p70Var.f407161f;
                oh5 oh5Var2 = ((g20) fVar.f66523d).getBaseResponse().f403045e;
                str = oh5Var2 != null ? oh5Var2.f406577d : null;
                if (str == null) {
                    String str4 = fVar.f66522c;
                    if (str4 != null) {
                        str2 = str4;
                    }
                } else {
                    str2 = str;
                }
                return new AppBrandCgiPrefetchedResp(str3, i16, str2);
            }
        }
        g20 g20Var2 = (g20) fVar.f66523d;
        int i17 = (g20Var2 == null || (baseResponse2 = g20Var2.getBaseResponse()) == null) ? fVar.f66521b : baseResponse2.f403044d;
        g20 g20Var3 = (g20) fVar.f66523d;
        if (g20Var3 != null && (baseResponse = g20Var3.getBaseResponse()) != null && (oh5Var = baseResponse.f403045e) != null) {
            str = oh5Var.f406577d;
        }
        if (str == null && (str = fVar.f66522c) == null) {
            str = "";
        }
        return new AppBrandCgiPrefetchedResp("", i17, str);
    }
}
