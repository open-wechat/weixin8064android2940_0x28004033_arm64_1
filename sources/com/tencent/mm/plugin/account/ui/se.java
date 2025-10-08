package com.tencent.mm.plugin.account.ui;

import android.view.View;

/* loaded from: classes.dex */
public class se implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69820d;

    public se(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69820d = regByMobileRegAIOUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        RegByMobileRegAIOUI activity = this.f69820d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((nb3.d) d05.z.f207384a.a(activity).a(nb3.d.class)).K3(z16);
    }
}
