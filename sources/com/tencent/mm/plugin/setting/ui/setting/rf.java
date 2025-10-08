package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public final class rf implements com.tencent.mm.ui.base.preference.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.i9 f151979a;

    public rf(com.tencent.mm.sdk.platformtools.i9 i9Var) {
        this.f151979a = i9Var;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public final boolean a(Preference preference) {
        return this.f151979a.k(preference.f186180d, null);
    }
}
