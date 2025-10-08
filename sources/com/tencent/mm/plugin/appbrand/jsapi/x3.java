package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.bg;
import wq4.w07;

/* loaded from: classes8.dex */
public final class x3 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f78978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f78979e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f78980f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f78981g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f78982h;

    public x3(a4 a4Var, di5.l lVar, di5.l lVar2, di5.a aVar, di5.l lVar3) {
        this.f78978d = a4Var;
        this.f78979e = lVar;
        this.f78980f = lVar2;
        this.f78981g = aVar;
        this.f78982h = lVar3;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "Luggage.FULL.JsApiBatchGetContact.Loader";
    }

    @Override // java.lang.Runnable
    public void run() {
        oh5.f0 f0Var;
        di5.l lVar = this.f78979e;
        a4 a4Var = this.f78978d;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        try {
            HashSet<String> hashSet = new HashSet(a4Var.f74272c);
            boolean z16 = true;
            List<h21.b5> listA = h21.c5.f258142b.a(a4Var.f74272c, gl.d4.COL_USERNAME, "appId", "versionInfo", "appInfo", "syncTimeSecond", "syncVersion");
            if (listA != null) {
                for (h21.b5 b5Var : listA) {
                    String str = b5Var.field_appId;
                    if (!((str == null || str.length() == 0) ? z16 : false)) {
                        hashSet.remove(b5Var.field_appId);
                        linkedList.add(b5Var);
                        if (com.tencent.mm.sdk.platformtools.x8.H1(b5Var.field_syncTimeSecond) > a4Var.f74274e) {
                            w07 w07Var = new w07();
                            w07Var.f413045f = b5Var.field_appId;
                            if (h21.n4.a(b5Var) || h21.n4.b(b5Var)) {
                                w07Var.f413044e = new com.tencent.mm.protobuf.g(new byte[0], 0, 0);
                            } else {
                                w07Var.f413044e = h21.p3.r1(b5Var);
                            }
                            linkedList2.add(w07Var);
                        }
                    }
                    z16 = true;
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                lVar.invoke("get contact fail");
                return;
            }
            for (String str2 : hashSet) {
                w07 w07Var2 = new w07();
                w07Var2.f413045f = str2;
                w07Var2.f413044e = new com.tencent.mm.protobuf.g(new byte[0], 0, 0);
                linkedList2.add(w07Var2);
            }
            if (linkedList.size() == a4Var.f74272c.size()) {
                this.f78980f.invoke(linkedList);
            }
            if (linkedList2.isEmpty()) {
                this.f78981g.invoke();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.JsApiBatchGetContact", "Loader(" + a4Var.f74271b + ").waitForBatchCgiUpdate requestList.size:" + linkedList2.size(), null);
            com.tencent.mm.plugin.appbrand.networking.c0 c0Var = a4Var.f74273d;
            w3 w3Var = new w3(lVar, a4Var, this.f78982h);
            a4Var.getClass();
            bg bgVar = new bg();
            bgVar.f395532d.addAll(linkedList2);
            bgVar.f395533e = 107;
            f65.d.f226143b.a(new z3(a4Var, bgVar, w3Var, lVar));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.FULL.JsApiBatchGetContact", "Loader(" + a4Var.hashCode() + ").run(), make callback array e=" + e16, null);
            lVar.invoke("get contact json error");
        }
    }
}
