package com.tencent.mm.plugin.webview.core;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes6.dex */
public final class k3 {

    /* renamed from: a */
    public static final k3 f171845a = new k3();

    /* renamed from: b */
    public static final Map f171846b = new HashMap();

    /* renamed from: c */
    public static final int f171847c = 3;

    public final void a(boolean z16, Class stubService, x0 binder) {
        j3 j3Var;
        kotlin.jvm.internal.o.g(stubService, "stubService");
        kotlin.jvm.internal.o.g(binder, "binder");
        if (z16 && (!b(stubService).isEmpty())) {
            j3Var = (j3) b(stubService).pop();
            oh5.g gVar = vj4.s.f383556a;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1200L, 102L, 1L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIConnectionPool", "reuse service", null);
        } else {
            j3 j3Var2 = new j3(z16, stubService);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Intent intent = new Intent(context, (Class<?>) stubService);
            kotlin.jvm.internal.o.d(context);
            boolean z17 = gu4.h0.f256195a;
            gu4.q.f256207d.a(intent, j3Var2);
            context.bindService(intent, j3Var2, 1);
            if (z16) {
                oh5.g gVar2 = vj4.s.f383556a;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1200L, 101L, 1L);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIConnectionPool", "bind new service", null);
            j3Var = j3Var2;
        }
        j3Var.getClass();
        j3Var.f171833f = binder;
        if (j3Var.f171834g != null) {
            binder.a(new i3(j3Var));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIConnectionPool", "attach service", null);
    }

    public final LinkedList b(Class cls) {
        String canonicalName = cls.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName);
        Map map = f171846b;
        LinkedList linkedList = (LinkedList) ((HashMap) map).get(canonicalName);
        if (linkedList != null) {
            return linkedList;
        }
        LinkedList linkedList2 = new LinkedList();
        ((HashMap) map).put(canonicalName, linkedList2);
        return linkedList2;
    }
}
