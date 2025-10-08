package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class l9 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ c0 f76588a;

    /* renamed from: b */
    public final /* synthetic */ int f76589b;

    /* renamed from: c */
    public final /* synthetic */ m9 f76590c;

    public l9(m9 m9Var, c0 c0Var, int i16) {
        this.f76590c = m9Var;
        this.f76588a = c0Var;
        this.f76589b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        m9 m9Var = this.f76590c;
        if (i16 != m9Var.f76783g) {
            return false;
        }
        int i18 = this.f76589b;
        c0 c0Var = this.f76588a;
        if (intent != null) {
            String stringExtra = intent.getStringExtra("key_callback");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenOfflinePayView", "callback: %s", stringExtra);
            c0Var.a(i18, m9Var.o(stringExtra));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "openOfflinePayView:ok");
        } else {
            c0Var.a(i18, m9Var.o("fail"));
            if (!mq4.x.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "openOfflinePayView:fail");
            }
        }
        if (mq4.x.c()) {
            return true;
        }
        mq4.x.f306284a = null;
        return true;
    }
}
