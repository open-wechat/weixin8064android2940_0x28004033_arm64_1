package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class qb implements com.tencent.mm.ui.widget.picker.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176351a;

    public qb(gj4.j jVar) {
        this.f176351a = jVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.x
    public final void a(int i16) {
        HashMap map = new HashMap();
        map.put("column", 0);
        map.put("current", Integer.valueOf(i16));
        gj4.g gVar = this.f176351a.f247399d;
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        ((gj4.m) gVar).n("onMultiPickerViewChange", map);
    }
}
