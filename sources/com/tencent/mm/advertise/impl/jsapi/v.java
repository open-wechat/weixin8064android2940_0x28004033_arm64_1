package com.tencent.mm.advertise.impl.jsapi;

import bv4.n0;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.le;
import com.tencent.mm.plugin.appbrand.jsapi.o8;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.w3;
import j23.o0;
import java.util.HashSet;
import java.util.List;
import ph5.p1;
import x61.a1;
import x61.r0;

@cv4.b
/* loaded from: classes8.dex */
public final class v extends bv4.w implements ej.j {
    public o0 aa(String bizName) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        u uVar = u.f50531a;
        List listMa = ((k5) ((w3) n0.c(w3.class))).ma(bizName);
        j0 j0VarAb = ((h4) n0.c(h4.class)).Ab(66012);
        kotlin.jvm.internal.o.e(j0VarAb, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        j0 j0VarAb2 = ((h4) n0.c(h4.class)).Ab(251);
        kotlin.jvm.internal.o.e(j0VarAb2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        j0 j0VarAb3 = ((h4) n0.c(h4.class)).Ab(407);
        kotlin.jvm.internal.o.e(j0VarAb3, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        j0 j0VarAb4 = ((h4) n0.c(h4.class)).Ab(406);
        kotlin.jvm.internal.o.e(j0VarAb4, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        j0 j0VarAb5 = ((h4) n0.c(h4.class)).Ab(508);
        kotlin.jvm.internal.o.e(j0VarAb5, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        j0 j0VarAb6 = ((h4) n0.c(h4.class)).Ab(TXLiteAVCode.WARNING_MICROPHONE_NOT_AUTHORIZED);
        kotlin.jvm.internal.o.e(j0VarAb6, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        j0 j0VarAb7 = ((h4) n0.c(h4.class)).Ab(1040);
        kotlin.jvm.internal.o.e(j0VarAb7, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        HashSet hashSetB = p1.b(new o(), new h(), new t(), new l(), uVar.a((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb, bizName), uVar.a((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb2, bizName), uVar.a((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb3, bizName), uVar.a((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb4, bizName), uVar.a((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb5, bizName), uVar.a((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb6, bizName), uVar.a((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb7, bizName));
        ph5.n0.M0(listMa, hashSetB);
        return new o0(hashSetB, p1.b(le.class.getName(), r0.class.getName(), a1.class.getName(), ((h4) n0.c(h4.class)).Ab(com.tencent.mm.plugin.appbrand.jsapi.advertise.b.CTRL_INDEX).getClass().getName(), g0.class.getName(), ((h4) n0.c(h4.class)).Ab(65575).getClass().getName(), ((h4) n0.c(h4.class)).Ab(c51.a.CTRL_INDEX).getClass().getName(), ((h4) n0.c(h4.class)).Ab(711).getClass().getName(), ((h4) n0.c(h4.class)).Ab(o8.CTRL_INDEX).getClass().getName(), ((h4) n0.c(h4.class)).Ab(ua.CTRL_INDEX).getClass().getName(), ((h4) n0.c(h4.class)).Ab(66505).getClass().getName(), ((h4) n0.c(h4.class)).Ab(66506).getClass().getName(), ((h4) n0.c(h4.class)).Ab(66648).getClass().getName(), ((h4) n0.c(h4.class)).Ab(1001).getClass().getName()));
    }
}
