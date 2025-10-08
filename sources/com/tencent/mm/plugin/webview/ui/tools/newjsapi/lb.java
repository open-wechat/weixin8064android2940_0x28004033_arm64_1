package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes4.dex */
public final class lb implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176211b;

    public lb(gj4.j jVar, gj4.y2 y2Var) {
        this.f176210a = jVar;
        this.f176211b = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public final void onResult(boolean z16, int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowDatePickerView", "date set hasSetResult=" + z16 + ", " + i16 + ", " + i17 + ", " + i18, null);
        gj4.j jVar = this.f176210a;
        gj4.y2 y2Var = this.f176211b;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowDatePickerView", "cancel date set", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":cancel", null);
            return;
        }
        HashMap map = new HashMap();
        String str = String.format(Locale.ENGLISH, "%d-%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        map.put("selectTime", str);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
    }
}
