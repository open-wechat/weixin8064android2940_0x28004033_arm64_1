package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class db implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o f84437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandUserProfileAuthorizeUI f84438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f84439f;

    public db(com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o oVar, AppBrandUserProfileAuthorizeUI appBrandUserProfileAuthorizeUI, String str) {
        this.f84437d = oVar;
        this.f84438e = appBrandUserProfileAuthorizeUI;
        this.f84439f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandUserProfileAuthorizeUI$onCreate$6$updateAddNewAvatarEntry$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity context = this.f84438e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f84437d.a(context, this.f84439f);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUserProfileAuthorizeUI$onCreate$6$updateAddNewAvatarEntry$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
