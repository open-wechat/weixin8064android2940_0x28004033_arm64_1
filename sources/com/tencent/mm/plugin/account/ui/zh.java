package com.tencent.mm.plugin.account.ui;

import android.view.View;

/* loaded from: classes12.dex */
public class zh implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLoginUI f70005d;

    public zh(SimpleLoginUI simpleLoginUI) {
        this.f70005d = simpleLoginUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        SimpleLoginUI activity = this.f70005d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((nb3.d) d05.z.f207384a.a(activity).a(nb3.d.class)).K3(z16);
    }
}
