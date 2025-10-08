package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class b3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb1.z f74949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f3 f74950e;

    public b3(f3 f3Var, kb1.z zVar) {
        this.f74950e = f3Var;
        this.f74949d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData$OperateWXDataTask$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f3 f3Var = this.f74950e;
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = f3Var.f75073e;
        com.tencent.mm.plugin.appbrand.y yVar = jsApiOperateWXData$OperateWXDataTask.f74914g;
        this.f74949d.k(yVar, jsApiOperateWXData$OperateWXDataTask.K, (com.tencent.mm.plugin.appbrand.jsapi.q1) yVar.B(com.tencent.mm.plugin.appbrand.jsapi.q1.class)).l(f3Var.f75073e.f74914g);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData$OperateWXDataTask$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
