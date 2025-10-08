package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.es3;
import wq4.fs3;
import wq4.j17;

/* loaded from: classes8.dex */
public final class q2 implements wd1.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75226a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w2 f75227b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e65.b f75228c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75229d;

    public q2(int i16, w2 w2Var, e65.b bVar, com.tencent.mm.plugin.appbrand.y yVar) {
        this.f75226a = i16;
        this.f75227b = w2Var;
        this.f75228c = bVar;
        this.f75229d = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [ph5.p0] */
    public static final es3 b(com.tencent.mm.plugin.appbrand.y yVar, ArrayList arrayList, int i16, w2 w2Var) {
        es3 es3Var = new es3();
        es3Var.f398468d = yVar.getAppId();
        LinkedList linkedList = es3Var.f398469e;
        ArrayList arrayList2 = arrayList;
        if (arrayList == null) {
            arrayList2 = ph5.p0.f327427d;
        }
        linkedList.addAll(arrayList2);
        es3Var.f398472h = i16;
        es3Var.f398473i = yVar.getRuntime().f70472o.f72851g;
        j17 j17Var = new j17();
        w2Var.f(j17Var, yVar);
        es3Var.f398474m = j17Var;
        return es3Var;
    }

    @Override // wd1.f
    public void a(int i16, ArrayList arrayList) {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.JsApiLoginLU", "dialog onRecvMsg, resultCode[" + i16 + "], callbackId[" + this.f75226a + ']', null);
        com.tencent.mm.plugin.appbrand.y yVar = this.f75229d;
        r rVar = r.f75235a;
        e65.b m16 = this.f75228c;
        w2 w2Var = this.f75227b;
        if (i16 == 1) {
            kotlin.jvm.internal.o.f(m16, "$m");
            int i17 = w.f75299s0;
            e65.d dVarI = rVar.a(yVar, "/cgi-bin/mmbiz-bin/js-login-confirm", b(yVar, arrayList, i16, w2Var), fs3.class).i(p2.f75216a);
            kotlin.jvm.internal.o.f(dVarI, "$logic(...)");
            w2Var.b(m16, dVarI);
            return;
        }
        if (i16 != 2) {
            m16.a(new p("fail:auth canceled"));
            return;
        }
        m16.a(new p("fail:auth denied"));
        int i18 = w.f75299s0;
        rVar.a(yVar, "/cgi-bin/mmbiz-bin/js-login-confirm", b(yVar, arrayList, i16, w2Var), fs3.class);
    }
}
