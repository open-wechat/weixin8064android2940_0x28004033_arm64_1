package com.tencent.mm.plugin.appbrand.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes8.dex */
public final class ua implements wd1.j1 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f85024a;

    public ua(AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI) {
        this.f85024a = appBrandUserInfoAuthorizeUI;
    }

    @Override // wd1.j1
    public void a(View v16, wd1.h1 item, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m0 m0Var = this.f85024a.f84226o;
        if (m0Var == null) {
            kotlin.jvm.internal.o.o("wxaUserInfoListOperationController");
            throw null;
        }
        int i17 = TouchableLayout.f200170d;
        m0Var.b(v16, i16, TouchableLayout.f200170d, TouchableLayout.f200171e);
    }
}
