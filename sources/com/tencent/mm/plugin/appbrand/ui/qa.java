package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class qa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o f84737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f84738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f84739f;

    public qa(com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o oVar, AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI, String str) {
        this.f84737d = oVar;
        this.f84738e = appBrandUserInfoAuthorizeUI;
        this.f84739f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6$updateAddNewAvatarEntry$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity context = this.f84738e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f84737d.a(context, this.f84739f);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUserInfoAuthorizeUI$onCreate$6$updateAddNewAvatarEntry$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
