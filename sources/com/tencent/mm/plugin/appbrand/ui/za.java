package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes8.dex */
public final class za extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandUserInfoAuthorizeUI f85141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(AppBrandUserInfoAuthorizeUI appBrandUserInfoAuthorizeUI) {
        super(0);
        this.f85141d = appBrandUserInfoAuthorizeUI;
    }

    @Override // di5.a
    public Object invoke() {
        MMSwitchBtn mMSwitchBtn = this.f85141d.f84224m;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(true);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mainSwitch");
        throw null;
    }
}
