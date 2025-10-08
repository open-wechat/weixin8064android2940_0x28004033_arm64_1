package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfileEditPhoneNumberView f144770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModPhoneUI f144771e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ProfileEditPhoneNumberView profileEditPhoneNumberView, ModPhoneUI modPhoneUI) {
        super(1);
        this.f144770d = profileEditPhoneNumberView;
        this.f144771e = modPhoneUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        m2.j("MicroMsg.ModPhoneUIC", "onclick AddPhone", null);
        ProfileEditPhoneNumberView profileEditPhoneNumberView = this.f144770d;
        if (!profileEditPhoneNumberView.f()) {
            return Boolean.FALSE;
        }
        profileEditPhoneNumberView.c(str, false, false);
        this.f144771e.onChange();
        return Boolean.TRUE;
    }
}
