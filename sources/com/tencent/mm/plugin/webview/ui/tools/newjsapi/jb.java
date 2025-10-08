package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes4.dex */
public final class jb implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f176157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176158b;

    public jb(String str, gj4.j jVar) {
        this.f176157a = str;
        this.f176158b = jVar;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public final void a() {
        HashMap map = new HashMap();
        String str = this.f176157a;
        kotlin.jvm.internal.o.e(str, "null cannot be cast to non-null type kotlin.String");
        map.put(gl.d4.COL_ID, str);
        gj4.g gVar = this.f176158b.f247399d;
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        ((gj4.m) gVar).n("onClickBottomToast", map);
    }
}
