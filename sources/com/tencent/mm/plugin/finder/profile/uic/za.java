package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class za implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117554d;

    public za(lb lbVar) {
        this.f117554d = lbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lb lbVar = this.f117554d;
        try {
            AppCompatActivity activity = lbVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            FinderProfileUiStyleUIC finderProfileUiStyleUIC = (FinderProfileUiStyleUIC) d05.z.f207384a.a(activity).a(FinderProfileUiStyleUIC.class);
            String username = lbVar.getUsername();
            finderProfileUiStyleUIC.getClass();
            kotlin.jvm.internal.o.g(username, "username");
            finderProfileUiStyleUIC.C3(username, false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderProfileHeaderUIC", e16, "", new Object[0]);
        }
    }
}
