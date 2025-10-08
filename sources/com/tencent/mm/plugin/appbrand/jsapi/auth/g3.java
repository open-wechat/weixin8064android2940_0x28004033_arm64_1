package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class g3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o f75099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JsApiOperateWXData$OperateWXDataTask f75100e;

    public g3(JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o oVar) {
        this.f75100e = jsApiOperateWXData$OperateWXDataTask;
        this.f75099d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData$OperateWXDataTask$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        JsApiOperateWXData$OperateWXDataTask jsApiOperateWXData$OperateWXDataTask = this.f75100e;
        this.f75099d.a(jsApiOperateWXData$OperateWXDataTask.f74913f.H(jsApiOperateWXData$OperateWXDataTask.f74914g), jsApiOperateWXData$OperateWXDataTask.f74933y);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData$OperateWXDataTask$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
