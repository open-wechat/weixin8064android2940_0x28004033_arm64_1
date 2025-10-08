package com.tencent.mm.plugin.account.ui;

import android.view.View;

/* loaded from: classes.dex */
public class u6 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69856d;

    public u6(LoginUI loginUI) {
        this.f69856d = loginUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        LoginUI activity = this.f69856d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((nb3.d) d05.z.f207384a.a(activity).a(nb3.d.class)).K3(z16);
    }
}
