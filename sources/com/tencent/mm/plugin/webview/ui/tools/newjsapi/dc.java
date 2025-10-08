package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class dc implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f175940a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175941b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175942c;

    public dc(com.tencent.mm.ui.widget.picker.b0 b0Var, gj4.j jVar, gj4.y2 y2Var) {
        this.f175940a = b0Var;
        this.f175941b = jVar;
        this.f175942c = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public final void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f175940a;
        b0Var.d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowPickerView", "picker set hasSetResult=" + z16 + ", result=" + obj, null);
        gj4.j jVar = this.f175941b;
        gj4.y2 y2Var = this.f175942c;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowPickerView", "picker set cancel", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":cancel", null);
            return;
        }
        HashMap map = new HashMap();
        kotlin.jvm.internal.o.d(obj);
        map.put("value", obj);
        map.put(oa.b.INDEX, Integer.valueOf(b0Var.b()));
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
    }
}
