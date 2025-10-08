package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfileEditPhoneNumberView f144767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(ProfileEditPhoneNumberView profileEditPhoneNumberView) {
        super(0);
        this.f144767d = profileEditPhoneNumberView;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList<String> phoneNumberList = this.f144767d.getPhoneNumberList();
        kotlin.jvm.internal.o.f(phoneNumberList, "getPhoneNumberList(...)");
        return phoneNumberList;
    }
}
