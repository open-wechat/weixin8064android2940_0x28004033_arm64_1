package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;

/* loaded from: classes.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfileEditPhoneNumberView f144778d;

    public w0(ProfileEditPhoneNumberView profileEditPhoneNumberView) {
        this.f144778d = profileEditPhoneNumberView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f144778d.c(null, false, true);
    }
}
