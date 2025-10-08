package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f151471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f151472e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(com.tencent.mm.ui.base.preference.r rVar, String str) {
        super(0);
        this.f151471d = rVar;
        this.f151472e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Preference preferenceH;
        com.tencent.mm.ui.base.preference.r rVar = this.f151471d;
        if (rVar != null) {
            preferenceH = ((com.tencent.mm.ui.base.preference.h0) rVar).h(this.f151472e);
        } else {
            preferenceH = null;
        }
        if (preferenceH instanceof IconPreference) {
            return (IconPreference) preferenceH;
        }
        return null;
    }
}
