package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class aa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f175871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175873f;

    public aa(com.tencent.mm.ui.widget.dialog.o3 o3Var, gj4.j jVar, gj4.y2 y2Var) {
        this.f175871d = o3Var;
        this.f175872e = jVar;
        this.f175873f = y2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber$showRequestPhoneNumDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f175871d.z();
        this.f175872e.f247399d.c(this.f175873f.f247558c, "requestBindPhoneNumber:cancel", null);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiRequestBindPhoneNumber$showRequestPhoneNumDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
