package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.View;
import java.util.ArrayList;
import wq4.o6;

/* loaded from: classes8.dex */
public final class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb1.z f75285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c4 f75287f;

    public u3(kb1.z zVar, com.tencent.mm.plugin.appbrand.y yVar, c4 c4Var) {
        this.f75285d = zVar;
        this.f75286e = yVar;
        this.f75287f = c4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData2$ActionUserPrompt$perform$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o6 o6Var = this.f75287f.f74961e.f402670r;
        kotlin.jvm.internal.o.d(o6Var);
        String str = o6Var.f406322e;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75286e;
        this.f75285d.k(yVar, str, (com.tencent.mm.plugin.appbrand.jsapi.q1) yVar.B(com.tencent.mm.plugin.appbrand.jsapi.q1.class)).l(yVar);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData2$ActionUserPrompt$perform$2$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
