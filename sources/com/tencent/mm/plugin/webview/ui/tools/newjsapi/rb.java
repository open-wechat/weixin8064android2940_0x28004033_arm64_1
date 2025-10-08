package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class rb implements com.tencent.mm.ui.widget.picker.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176370a;

    public rb(gj4.j jVar) {
        this.f176370a = jVar;
    }

    public final void a(int i16) {
        HashMap map = new HashMap();
        map.put("column", 1);
        map.put("current", Integer.valueOf(i16));
        gj4.g gVar = this.f176370a.f247399d;
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        ((gj4.m) gVar).n("onMultiPickerViewChange", map);
    }
}
