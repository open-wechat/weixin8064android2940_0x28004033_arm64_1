package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;

/* loaded from: classes.dex */
public class d7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f174950a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g7 f174951b;

    public d7(g7 g7Var, String str) {
        this.f174951b = g7Var;
        this.f174950a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        g7 g7Var = this.f174951b;
        ProgressDialog progressDialog = g7Var.f175028g.f175435g;
        y0 y0Var = g7Var.f175028g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            y0Var.f175436h = false;
        }
        Context context = y0Var.f175432d;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "recent forward context is Finishing", null);
        } else {
            ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).Ba(g7Var.f175022a);
            String str = (String) g7Var.f175023b.f247333a.get("appid");
            y0 y0Var2 = g7Var.f175028g;
            if (str == null) {
                str = "";
            }
            y0Var2.S5(null, str, g7Var.f175024c, g7Var.f175022a, g7Var.f175025d, g7Var.f175026e, this.f174950a, null, new c7(this));
        }
        return null;
    }
}
