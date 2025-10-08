package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.h8;
import wq4.i8;
import wq4.j8;
import wq4.k8;

/* loaded from: classes4.dex */
public final class x0 {
    public x0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String str, String str2, LinkedList linkedList) {
        k8 k8Var = new k8();
        k8Var.f402960d = str;
        k8Var.f402961e = str2;
        linkedList.add(k8Var);
    }

    public final void b(i8 i8Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = i8Var;
        lVar.f66575b = new j8();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/appmsg/appmsg_report";
        lVar.f66577d = 1870;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), w0.f175769a);
    }

    public final void c(int i16, LinkedList linkedList) {
        if (m2.g() >= 1 || x8.L0(linkedList)) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = ((k8) it.next()).f402960d;
        }
    }

    public final void d(int i16, int i17, String vid, String url, int i18, int i19) {
        kotlin.jvm.internal.o.g(vid, "vid");
        kotlin.jvm.internal.o.g(url, "url");
        i8 i8Var = new i8();
        h8 h8Var = new h8();
        h8Var.f400601d = 2;
        LinkedList item = h8Var.f400602e;
        kotlin.jvm.internal.o.f(item, "item");
        a("Vid", vid, item);
        String strC = w4.c(a3.f181960a);
        kotlin.jvm.internal.o.f(item, "item");
        a("Network", strC, item);
        String strValueOf = String.valueOf(i17);
        kotlin.jvm.internal.o.f(item, "item");
        a("SharePageType", strValueOf, item);
        kotlin.jvm.internal.o.f(item, "item");
        a("ContentUrl", url, item);
        kotlin.jvm.internal.o.f(item, "item");
        a("#AppMsgUrl#", url, item);
        String strValueOf2 = String.valueOf(i16);
        kotlin.jvm.internal.o.f(item, "item");
        a("ActionType", strValueOf2, item);
        kotlin.jvm.internal.o.f(item, "item");
        a("SessionId", "" + i18, item);
        String strValueOf3 = String.valueOf(i19);
        kotlin.jvm.internal.o.f(item, "item");
        a("EnterId", strValueOf3, item);
        i8Var.f401398d.add(h8Var);
        b(i8Var);
        kotlin.jvm.internal.o.f(item, "item");
        c(10380, item);
    }

    public final void e(int i16, String vid, String url, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(vid, "vid");
        kotlin.jvm.internal.o.g(url, "url");
        i8 i8Var = new i8();
        h8 h8Var = new h8();
        h8Var.f400601d = 3;
        LinkedList item = h8Var.f400602e;
        kotlin.jvm.internal.o.f(item, "item");
        a("#AppMsgUrl#", url, item);
        kotlin.jvm.internal.o.f(item, "item");
        a("VideoId", vid, item);
        String strValueOf = String.valueOf(i17);
        kotlin.jvm.internal.o.f(item, "item");
        a("Scene", strValueOf, item);
        String strValueOf2 = String.valueOf(i18);
        kotlin.jvm.internal.o.f(item, "item");
        a("SubScene", strValueOf2, item);
        String strValueOf3 = String.valueOf(System.currentTimeMillis());
        kotlin.jvm.internal.o.f(item, "item");
        a("ClientId", strValueOf3, item);
        kotlin.jvm.internal.o.f(item, "item");
        a("SessionId", "" + i19, item);
        String strValueOf4 = String.valueOf(i26);
        kotlin.jvm.internal.o.f(item, "item");
        a("EnterId", strValueOf4, item);
        String strValueOf5 = String.valueOf(i16);
        kotlin.jvm.internal.o.f(item, "item");
        a("EventType", strValueOf5, item);
        i8Var.f401398d.add(h8Var);
        b(i8Var);
        kotlin.jvm.internal.o.f(item, "item");
        c(17537, item);
    }
}
