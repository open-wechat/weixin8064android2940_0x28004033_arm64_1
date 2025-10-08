package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ba implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f175895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175897f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175898g;

    public ba(com.tencent.mm.ui.widget.dialog.o3 o3Var, String str, gj4.j jVar, gj4.y2 y2Var) {
        this.f175895d = o3Var;
        this.f175896e = str;
        this.f175897f = jVar;
        this.f175898g = y2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber$showRequestPhoneNumDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f175895d.z();
        String str = this.f175896e;
        boolean z16 = str == null || str.length() == 0;
        gj4.y2 y2Var = this.f175898g;
        gj4.j jVar = this.f175897f;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, "requestBindPhoneNumber:fail not bind phone", null);
        } else {
            jVar.f247399d.c(y2Var.f247558c, "requestBindPhoneNumber:ok", ph5.b1.d(new oh5.l("phoneNumber", str)));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber$showRequestPhoneNumDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
