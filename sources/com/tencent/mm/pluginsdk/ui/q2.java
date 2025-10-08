package com.tencent.mm.pluginsdk.ui;

import com.tencent.mm.R;
import tw4.o4;

/* loaded from: classes.dex */
public class q2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfileMobilePhoneView f180638d;

    public q2(ProfileMobilePhoneView profileMobilePhoneView) {
        this.f180638d = profileMobilePhoneView;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ProfileMobilePhoneView profileMobilePhoneView = this.f180638d;
        g4Var.g(0, profileMobilePhoneView.getResources().getString(R.string.bd7), R.raw.bottomsheet_icon_transmit);
        g4Var.g(1, profileMobilePhoneView.getResources().getString(R.string.f46330sr), R.raw.bottomsheet_icon_moment);
    }
}
