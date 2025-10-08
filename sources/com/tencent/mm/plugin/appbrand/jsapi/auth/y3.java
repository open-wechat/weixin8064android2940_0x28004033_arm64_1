package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f75331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o f75333f;

    public y3(h4 h4Var, com.tencent.mm.plugin.appbrand.y yVar, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o oVar) {
        this.f75331d = h4Var;
        this.f75332e = yVar;
        this.f75333f = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData2$ActionUserPrompt$perform$2$1$4$presenter$1$enableAddNewAvatarListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h4 h4Var = this.f75331d;
        Activity activityH = h4Var.f75105d.H(this.f75332e);
        if (activityH == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData2$ActionUserPrompt$perform$2$1$4$presenter$1$enableAddNewAvatarListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String appId = h4Var.f75106e.f77595b.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        this.f75333f.a(activityH, appId);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiOperateWXData2$ActionUserPrompt$perform$2$1$4$presenter$1$enableAddNewAvatarListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
