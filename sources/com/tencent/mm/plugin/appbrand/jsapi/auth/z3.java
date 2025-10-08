package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes8.dex */
public final class z3 implements com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75344a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f75345b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kb1.z f75346c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f75347d;

    public z3(com.tencent.mm.plugin.appbrand.y yVar, kotlin.jvm.internal.f0 f0Var, kb1.z zVar, h4 h4Var) {
        this.f75344a = yVar;
        this.f75345b = f0Var;
        this.f75346c = zVar;
        this.f75347d = h4Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void a(com.tencent.mm.plugin.appbrand.jsapi.auth.entity.m action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f75345b.f292775d = action.f75053d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void b(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        this.f75346c.setSelectListItem(items);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public void c(boolean z16, boolean z17, String limitWording, String avatarWording, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o goAddUserPage) {
        kotlin.jvm.internal.o.g(limitWording, "limitWording");
        kotlin.jvm.internal.o.g(avatarWording, "avatarWording");
        kotlin.jvm.internal.o.g(goAddUserPage, "goAddUserPage");
        kb1.z zVar = this.f75346c;
        if (!z16 && !z17) {
            zVar.setFunctionButtonText(avatarWording);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Object obj = u3.j.f369215a;
            zVar.setFunctionButtonTextColor(u3.f.a(context, R.color.f35365a5));
            d(zVar, true, goAddUserPage);
            return;
        }
        if (z16) {
            zVar.setFunctionButtonText("");
        } else {
            zVar.setFunctionButtonText(limitWording);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Object obj2 = u3.j.f369215a;
            zVar.setFunctionButtonTextColor(u3.f.a(context2, R.color.BW_0_Alpha_0_3));
        }
        d(zVar, false, goAddUserPage);
    }

    public final void d(kb1.z dialog, boolean z16, com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o goAddUserPage) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(goAddUserPage, "goAddUserPage");
        if (z16) {
            dialog.setFunctionButtonOnClickListener(new y3(this.f75347d, this.f75344a, goAddUserPage));
        } else {
            dialog.setFunctionButtonOnClickListener(null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.n
    public String getAppId() {
        String appId = this.f75344a.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        return appId;
    }
}
