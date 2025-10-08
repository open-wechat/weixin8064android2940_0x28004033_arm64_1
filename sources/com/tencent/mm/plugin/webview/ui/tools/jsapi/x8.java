package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.rc;

/* loaded from: classes.dex */
public final class x8 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b9 f175420a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175421b;

    public x8(b9 b9Var, gj4.y2 y2Var) {
        this.f175420a = b9Var;
        this.f175421b = y2Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        gj4.y2 y2Var = this.f175421b;
        b9 b9Var = this.f175420a;
        if (intent != null) {
            String stringExtra = intent.getStringExtra("country_name");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = intent.getStringExtra("couttry_code");
            String str = stringExtra2 != null ? stringExtra2 : "";
            if (!com.tencent.mm.sdk.platformtools.x8.N0(stringExtra, str)) {
                b9Var.f174895a.j5(y2Var, "ok", ph5.c1.j(new oh5.l("selectedCCNum", str), new oh5.l("selectedCCName", stringExtra)));
                return;
            }
        }
        b9Var.f174895a.j5(y2Var, "pickCountryCode:fail", null);
    }
}
