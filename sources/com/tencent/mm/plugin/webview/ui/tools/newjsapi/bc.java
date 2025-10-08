package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class bc implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f175902f;

    public bc(gj4.j jVar, gj4.y2 y2Var, boolean z16) {
        this.f175900d = jVar;
        this.f175901e = y2Var;
        this.f175902f = z16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws Resources.NotFoundException {
        Bundle bundle = (Bundle) obj;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        String string = bundle.getString("KEY_BACK_INFO");
        if (string == null) {
            string = "";
        }
        h0Var.f292782d = string;
        String string2 = bundle.getString("KEY_ERR_TIPS");
        if (!kotlin.jvm.internal.o.b(h0Var.f292782d, "") && !wk5.i0.x((String) h0Var.f292782d, ":", false, 2, null)) {
            h0Var.f292782d = ":" + ((String) h0Var.f292782d);
        }
        String str = (String) h0Var.f292782d;
        if ((str != null && wk5.i0.w(str, "fail", false)) && !kotlin.jvm.internal.o.b(h0Var.f292782d, "fail_cancel")) {
            if (string2 == null || wk5.n0.K(string2)) {
                string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ajc);
            }
            String str2 = string2;
            kotlin.jvm.internal.o.d(str2);
            ah0.v.V(new ac(this.f175900d, str2, this.f175901e, h0Var, this.f175902f));
            return;
        }
        String errMsg = (String) h0Var.f292782d;
        gj4.j env = this.f175900d;
        kotlin.jvm.internal.o.g(env, "env");
        gj4.y2 msg = this.f175901e;
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        env.f247399d.c(msg.f247558c, msg.f247564i + errMsg, null);
        Context context = env.f247396a;
        if (this.f175902f && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
    }
}
