package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x7 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f176512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176513b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176514c;

    public x7(String str, gj4.j jVar, gj4.y2 y2Var) {
        this.f176512a = str;
        this.f176513b = jVar;
        this.f176514c = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        gj4.y2 y2Var = this.f176514c;
        gj4.j jVar = this.f176513b;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.f176512a));
            intent.addFlags(268435456);
            Context context = jVar.f247396a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenUrlByExtBrowser$handleMsg$3", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenUrlByExtBrowser$handleMsg$3", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            jVar.f247399d.c(y2Var.f247558c, "open_url_by_ext_browser:ok", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenUrlByExtBrowser", e16, "openUrlByExtBrowser exception", new Object[0]);
            jVar.f247399d.c(y2Var.f247558c, "open_url_by_ext_browser:fail", null);
        }
    }
}
