package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class oa implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ c0 f77589a;

    /* renamed from: b */
    public final /* synthetic */ int f77590b;

    /* renamed from: c */
    public final /* synthetic */ pa f77591c;

    public oa(pa paVar, c0 c0Var, int i16) {
        this.f77591c = paVar;
        this.f77589a = c0Var;
        this.f77590b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPhoneBindCardEntry", "on Activity result: %s", Integer.valueOf(i17));
        pa paVar = this.f77591c;
        if (i16 != paVar.f77620g) {
            return false;
        }
        int i18 = this.f77590b;
        c0 c0Var = this.f77589a;
        if (i17 == -1) {
            c0Var.a(i18, paVar.o("ok"));
        } else if (i17 == 0) {
            c0Var.a(i18, paVar.o("cancel"));
        } else {
            c0Var.a(i18, paVar.o("fail"));
            if (!mq4.x.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "phoneBindCardEntry:fail");
            }
        }
        if (mq4.x.c()) {
            return true;
        }
        mq4.x.f306284a = null;
        return true;
    }
}
