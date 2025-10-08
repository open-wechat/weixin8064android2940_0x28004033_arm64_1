package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.View;
import java.util.ArrayList;
import wq4.o6;

/* loaded from: classes8.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb1.z f74944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f74945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o6 f74946f;

    public a5(kb1.z zVar, com.tencent.mm.plugin.appbrand.y yVar, o6 o6Var) {
        this.f74944d = zVar;
        this.f74945e = yVar;
        this.f74946f = o6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/WxaCarLicensePlateChooserViewController$initHalfScreenDialog$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f74946f.f406322e;
        com.tencent.mm.plugin.appbrand.y yVar = this.f74945e;
        this.f74944d.k(yVar, str, (com.tencent.mm.plugin.appbrand.jsapi.q1) yVar.B(com.tencent.mm.plugin.appbrand.jsapi.q1.class)).l(yVar);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/WxaCarLicensePlateChooserViewController$initHalfScreenDialog$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
