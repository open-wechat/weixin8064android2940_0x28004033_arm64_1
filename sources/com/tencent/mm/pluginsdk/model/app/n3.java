package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.plugin.account.ui.rh;

/* loaded from: classes9.dex */
public final class n3 implements f3 {

    /* renamed from: d, reason: collision with root package name */
    public final ds.o0 f178748d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f178749e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f178750f;

    public n3(Context context, ds.o0 o0Var) {
        this.f178749e = context;
        this.f178748d = o0Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.f3
    public void a(int i16, int i17, String str, p3 p3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadAppInfoAfterLogin", "OnScenEnd, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        qd3.p.fa().a(7, this);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f178750f;
        if (r3Var != null && r3Var.isShowing()) {
            this.f178750f.dismiss();
            this.f178750f = null;
        }
        ds.o0 o0Var = this.f178748d;
        if (o0Var != null) {
            SimpleLoginUI simpleLoginUI = ((rh) o0Var).f69807a.f69823a;
            int i18 = SimpleLoginUI.f69351w;
            simpleLoginUI.N6(-1);
        }
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putString("key_app_ids_registion_while_not_login", "").commit();
        }
    }
}
