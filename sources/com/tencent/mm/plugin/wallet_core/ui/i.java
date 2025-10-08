package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.g86;
import wq4.jh5;
import wq4.z76;

/* loaded from: classes7.dex */
public class i implements com.tencent.mm.ui.base.preference.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g86 f170291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jh5 f170292b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f170293c;

    public i(k kVar, g86 g86Var, jh5 jh5Var) {
        this.f170293c = kVar;
        this.f170291a = g86Var;
        this.f170292b = jh5Var;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        g86 g86Var = this.f170291a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "text(%s) click!", ((z76) g86Var.f399719d.get(0)).f415806f);
        Bundle bundle = new Bundle();
        bundle.putInt("key_tiny_app_scene", com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX);
        com.tencent.mm.plugin.wallet_core.utils.y1.c(this.f170293c.f170331d, this.f170292b, bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19541, 1, ((z76) g86Var.f399719d.get(0)).f415806f);
        return true;
    }
}
