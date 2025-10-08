package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.g86;
import wq4.jh5;
import wq4.z76;

/* loaded from: classes7.dex */
public class v implements com.tencent.mm.ui.base.preference.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g86 f170625a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jh5 f170626b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f170627c;

    public v(l lVar, g86 g86Var, jh5 jh5Var) {
        this.f170627c = lVar;
        this.f170625a = g86Var;
        this.f170626b = jh5Var;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "text(%s) click!", ((z76) this.f170625a.f399719d.get(0)).f415806f);
        Bundle bundle = new Bundle();
        bundle.putInt("key_tiny_app_scene", com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX);
        com.tencent.mm.plugin.wallet_core.utils.y1.c(this.f170627c.f170351d, this.f170626b, bundle);
        return true;
    }
}
