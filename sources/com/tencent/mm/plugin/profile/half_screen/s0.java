package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;

/* loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfileEditPhoneNumberView f144769d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(ProfileEditPhoneNumberView profileEditPhoneNumberView) {
        super(0);
        this.f144769d = profileEditPhoneNumberView;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(!this.f144769d.f());
    }
}
