package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Preference f84745e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f84746f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f84747g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f84748h;

    public r0(AppBrandAuthorizeUI appBrandAuthorizeUI, boolean z16, Preference preference, boolean z17, wq4.ya yaVar, com.tencent.mm.ui.base.preference.r rVar) {
        this.f84744d = z16;
        this.f84745e = preference;
        this.f84746f = z17;
        this.f84747g = yaVar;
        this.f84748h = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f84744d;
        com.tencent.mm.ui.base.preference.r rVar = this.f84748h;
        wq4.ya yaVar = this.f84747g;
        Preference preference = this.f84745e;
        boolean z17 = this.f84746f;
        if (z16) {
            ((CheckBoxPreference) preference).W(z17);
            yaVar.f415025f = z17 ? 1 : 2;
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        } else {
            ((CheckBoxPreference) preference).W(!z17);
            yaVar.f415025f = z17 ? 2 : 1;
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }
}
