package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class x0 implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Preference f85095a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f85096b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f85097c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f85098d;

    public x0(AppBrandAuthorizeUI appBrandAuthorizeUI, Preference preference, com.tencent.mm.ui.base.preference.r rVar, wq4.ya yaVar) {
        this.f85098d = appBrandAuthorizeUI;
        this.f85095a = preference;
        this.f85096b = rVar;
        this.f85097c = yaVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.z0
    public void a(boolean z16) {
        AppBrandAuthorizeUI.N6(this.f85098d, z16, false, this.f85095a, this.f85096b, this.f85097c);
    }
}
