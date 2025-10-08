package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176509e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(gj4.j jVar, gj4.y2 y2Var) {
        super(1);
        this.f176508d = jVar;
        this.f176509e = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String draftData = (String) obj;
        kotlin.jvm.internal.o.g(draftData, "draftData");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "getDraftData success", null);
        if (draftData.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "getDraftData is empty", null);
        }
        gj4.g gVar = this.f176508d.f247399d;
        gj4.y2 y2Var = this.f176509e;
        String str = y2Var.f247558c;
        String str2 = y2Var.f247564i + ":ok";
        HashMap map = new HashMap();
        map.put("draftData", draftData);
        gVar.c(str, str2, map);
        return oh5.f0.f319900a;
    }
}
