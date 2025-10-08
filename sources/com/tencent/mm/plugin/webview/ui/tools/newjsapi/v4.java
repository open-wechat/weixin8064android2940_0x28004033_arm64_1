package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import wq4.i64;

/* loaded from: classes6.dex */
public final class v4 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f176445a;

    /* renamed from: b, reason: collision with root package name */
    public final String f176446b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f176447c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f176448d;

    public v4(WeakReference contextReference, String callbackId, Uri schemeUri, WeakReference jsApiHandlerReference) {
        kotlin.jvm.internal.o.g(contextReference, "contextReference");
        kotlin.jvm.internal.o.g(callbackId, "callbackId");
        kotlin.jvm.internal.o.g(schemeUri, "schemeUri");
        kotlin.jvm.internal.o.g(jsApiHandlerReference, "jsApiHandlerReference");
        this.f176445a = contextReference;
        this.f176446b = callbackId;
        this.f176447c = schemeUri;
        this.f176448d = jsApiHandlerReference;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        gj4.g gVar = (gj4.g) this.f176448d.get();
        Context context = (Context) this.f176445a.get();
        if (gVar == null || context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchAppByScheme", "context or jsApiHandler is recycled ", null);
            return;
        }
        String str2 = this.f176446b;
        if (i16 != 0 || i17 != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("err_desc", "check cgi fail");
            gVar.c(str2, "launchAppByScheme:fail", linkedHashMap);
            return;
        }
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        i64 i64Var = fVar instanceof i64 ? (i64) fVar : null;
        if (i64Var == null || i64Var.getBaseResponse() == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("err_desc", "check base resp fail");
            gVar.c(str2, "launchAppByScheme:fail", linkedHashMap2);
            return;
        }
        if (i64Var.getBaseResponse().f403044d != 0) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("err_desc", "check resp fail");
            gVar.c(str2, "launchAppByScheme:fail", linkedHashMap3);
            return;
        }
        StringBuilder sb6 = new StringBuilder("call doLaunchByScheme:");
        Uri uri = this.f176447c;
        sb6.append(uri);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchAppByScheme", sb6.toString(), null);
        String str3 = i64Var.f401373d;
        u4 u4Var = new u4(gVar, this);
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.w.u(context, intent, str3, u4Var, null);
    }
}
