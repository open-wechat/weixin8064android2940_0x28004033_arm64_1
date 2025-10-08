package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class f0 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75824a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75825b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f75826c;

    public f0(n0 n0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75826c = n0Var;
        this.f75824a = lVar;
        this.f75825b = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.Map] */
    public void a(boolean z16, String str, Intent intent) {
        String str2;
        m2.j("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact page enterChatting isSuccess:%b", Boolean.valueOf(z16));
        n0 n0Var = this.f75826c;
        int i16 = this.f75825b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75824a;
        if (!z16) {
            lVar.a(i16, n0Var.o(str));
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        str2 = "";
        if (intent != null) {
            String stringExtra = intent.getStringExtra("keyOutPagePath");
            boolean z17 = x8.f182599a;
            str2 = stringExtra != null ? stringExtra : "";
            String strA = ue.a0.a(str2);
            ?? C = ue.a0.c(str2);
            str2 = strA;
            map2 = C;
        }
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        map.put("query", map2);
        m2.j("MicroMsg.JsApiPrivateEnterContact", "onBackFromContact path:%s, query:%s", str2, map2.toString());
        lVar.a(i16, n0Var.r("ok", map));
    }
}
