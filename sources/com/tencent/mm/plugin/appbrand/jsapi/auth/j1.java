package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.View;
import java.util.ArrayList;
import wq4.ds3;

/* loaded from: classes8.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kb1.z f75131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ds3 f75132f;

    public j1(com.tencent.mm.plugin.appbrand.y yVar, kb1.z zVar, ds3 ds3Var) {
        this.f75130d = yVar;
        this.f75131e = zVar;
        this.f75132f = ds3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiAuthorize2$requestUserPrompt$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f75132f.f397604n.f406322e;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75130d;
        this.f75131e.k(yVar, str, (com.tencent.mm.plugin.appbrand.jsapi.q1) yVar.B(com.tencent.mm.plugin.appbrand.jsapi.q1.class)).l(yVar);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiAuthorize2$requestUserPrompt$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
