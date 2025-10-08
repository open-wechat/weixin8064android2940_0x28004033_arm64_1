package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class w implements b0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75894a;

    /* renamed from: b */
    public final /* synthetic */ int f75895b;

    /* renamed from: c */
    public final /* synthetic */ c0 f75896c;

    public w(c0 c0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75896c = c0Var;
        this.f75894a = lVar;
        this.f75895b = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.Map] */
    public void a(boolean z16, String str, Intent intent) {
        String str2;
        m2.j("MicroMsg.JsApiEnterContact", "page enterChatting isSuccess:%b", Boolean.valueOf(z16));
        c0 c0Var = this.f75896c;
        int i16 = this.f75895b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75894a;
        if (!z16) {
            lVar.a(i16, c0Var.o(str));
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
        m2.j("MicroMsg.JsApiEnterContact", "onBackFromContact path:%s, query:%s", str2, map2.toString());
        lVar.a(i16, c0Var.r("ok", map));
    }
}
