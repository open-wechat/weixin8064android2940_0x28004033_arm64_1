package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes.dex */
public final class s6 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ t6 f78010a;

    /* renamed from: b */
    public final /* synthetic */ c0 f78011b;

    /* renamed from: c */
    public final /* synthetic */ int f78012c;

    public s6(t6 t6Var, c0 c0Var, int i16) {
        this.f78010a = t6Var;
        this.f78011b = c0Var;
        this.f78012c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiJumpToWCPayMessage", "on Activity result: %s", Integer.valueOf(i17));
        boolean z16 = false;
        if (i16 != this.f78010a.f78555g) {
            return false;
        }
        int i18 = this.f78012c;
        c0 c0Var = this.f78011b;
        if (i17 == -1) {
            c0Var.a(i18, "jumpToWCPayMessage:ok");
        } else {
            c0Var.a(i18, "jumpToWCPayMessage:fail");
        }
        AppBrandRuntime runtime = c0Var.getRuntime();
        if (intent != null && intent.getIntExtra("closeWebView", 0) == 1) {
            z16 = true;
        }
        if (!z16) {
            runtime = null;
        }
        if (runtime != null) {
            runtime.n();
        }
        return true;
    }
}
