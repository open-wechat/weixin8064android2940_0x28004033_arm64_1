package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes8.dex */
public final class j0 implements o {

    /* renamed from: a */
    public final /* synthetic */ m0 f75043a;

    public j0(m0 m0Var) {
        this.f75043a = m0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.o
    public final void a(Activity activity, String appId) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(appId, "appId");
        m0 m0Var = this.f75043a;
        m0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("0", appId);
        intent.putExtra("extra_call_by_appbrand", true);
        boolean z16 = activity instanceof MMActivity;
        int i16 = m0Var.f75060g;
        n nVar = m0Var.f75057d;
        if (z16) {
            nVar.a(m.f75050f);
            oq4.l.w((MMActivity) activity, ".plugin.webview.ui.tools.CreateAvatarUI", intent, i16, new f0(m0Var));
        } else if (activity instanceof AppBrandUI) {
            nVar.a(m.f75050f);
            ue.h.a(activity).f(new g0(m0Var));
            oq4.l.v(activity, ".plugin.webview.ui.tools.CreateAvatarUI", intent, i16);
        }
    }
}
