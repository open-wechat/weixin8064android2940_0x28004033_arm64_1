package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sz2;
import wq4.wn3;

/* loaded from: classes6.dex */
public final class a1 implements com.tencent.mm.plugin.webview.permission.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f177550a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.d f177551b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f177552c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f177553d;

    public a1(Continuation continuation, com.tencent.mm.plugin.webview.permission.d dVar, f1 f1Var, String str) {
        this.f177550a = continuation;
        this.f177551b = dVar;
        this.f177552c = f1Var;
        this.f177553d = str;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void b(int i16, String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void c(int i16, String reqUrl, int i17, int i18, String errMsg) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        Result.Companion companion = Result.INSTANCE;
        this.f177550a.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new i0(20001, this.f177553d, "getA8Key error:" + i17 + ", " + i18 + ", " + errMsg))));
        this.f177552c.f177623b.a(b.f177573z);
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void d(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void e(int i16, String reqUrl, String fullUrl, Object obj) {
        sz2 response = (sz2) obj;
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        kotlin.jvm.internal.o.g(response, "response");
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void f(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public boolean g(int i16, String reqUrl, Object obj) {
        sz2 response = (sz2) obj;
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(response, "response");
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void h(int i16, boolean z16, String reqUrl, String fullUrl, Object obj) {
        sz2 response = (sz2) obj;
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        kotlin.jvm.internal.o.g(response, "response");
        h0 h0Var = f1.f177608e;
        m2.j("MicroMsg.WebComponent", "finish geta8key:".concat(fullUrl), null);
        LinkedList<wn3> HttpHeader = response.f410315x;
        kotlin.jvm.internal.o.f(HttpHeader, "HttpHeader");
        ArrayList arrayList = new ArrayList(ph5.d0.q(HttpHeader, 10));
        for (wn3 wn3Var : HttpHeader) {
            arrayList.add(new oh5.l(wn3Var.f413561d, wn3Var.f413562e));
        }
        HashMap map = new HashMap();
        ph5.c1.p(arrayList, map);
        this.f177550a.resumeWith(Result.m311constructorimpl(new c(this.f177551b, fullUrl, map)));
        this.f177552c.f177623b.a(b.f177572y);
    }
}
