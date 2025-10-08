package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.g86;
import wq4.jh5;
import wq4.z76;

/* loaded from: classes7.dex */
public class d0 implements com.tencent.mm.ui.base.preference.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g86 f170197a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jh5 f170198b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f170199c;

    public d0(x xVar, g86 g86Var, jh5 jh5Var) {
        this.f170199c = xVar;
        this.f170197a = g86Var;
        this.f170198b = jh5Var;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        g86 g86Var = this.f170197a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "text(%s) click!", ((z76) g86Var.f399719d.get(0)).f415806f);
        Bundle bundle = new Bundle();
        bundle.putInt("key_tiny_app_scene", 1000);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27779, 1, ((z76) g86Var.f399719d.get(0)).f415806f, 0, 1);
        com.tencent.mm.plugin.wallet_core.utils.y1.c(this.f170199c.f170742d, this.f170198b, bundle);
        return true;
    }
}
