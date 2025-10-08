package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class s0 implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Preference f84965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f84966b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wq4.ya f84967c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84968d;

    public s0(AppBrandAuthorizeUI appBrandAuthorizeUI, Preference preference, com.tencent.mm.ui.base.preference.r rVar, wq4.ya yaVar) {
        this.f84968d = appBrandAuthorizeUI;
        this.f84965a = preference;
        this.f84966b = rVar;
        this.f84967c = yaVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.z0
    public void a(boolean z16) {
        AppBrandAuthorizeUI.N6(this.f84968d, z16, true, this.f84965a, this.f84966b, this.f84967c);
    }
}
