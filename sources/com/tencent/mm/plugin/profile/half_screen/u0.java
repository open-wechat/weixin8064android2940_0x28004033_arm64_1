package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModPhoneUI f144772d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ModPhoneUI modPhoneUI) {
        super(0);
        this.f144772d = modPhoneUI;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("initRecommendRemark() customView: ");
        ModPhoneUI modPhoneUI = this.f144772d;
        sb6.append(modPhoneUI.f144629i);
        sb6.append(", flowLayout: ");
        sb6.append(modPhoneUI.f144627g);
        sb6.append(", username: ");
        sb6.append(modPhoneUI.f144631n);
        m2.e("MicroMsg.ModPhoneUIC", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
