package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ca implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f175920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175921e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175922f;

    public ca(com.tencent.mm.ui.widget.dialog.o3 o3Var, gj4.j jVar, gj4.y2 y2Var) {
        this.f175920d = o3Var;
        this.f175921e = jVar;
        this.f175922f = y2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber$showRequestPhoneNumDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f175920d.z();
        this.f175921e.f247399d.c(this.f175922f.f247558c, "requestBindPhoneNumber:fail not bind phone", null);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber$showRequestPhoneNumDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
