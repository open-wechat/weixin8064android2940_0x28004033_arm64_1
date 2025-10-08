package com.tencent.mm.plugin.account.ui;

import android.view.View;

/* loaded from: classes12.dex */
public class oe implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f69746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69747e;

    public oe(RegByMobileRegAIOUI regByMobileRegAIOUI, boolean[] zArr) {
        this.f69747e = regByMobileRegAIOUI;
        this.f69746d = zArr;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            this.f69746d[0] = true;
        } else {
            xc3.r.INSTANCE.W6("ie_reg");
        }
        RegByMobileRegAIOUI activity = this.f69747e;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((nb3.d) d05.z.f207384a.a(activity).a(nb3.d.class)).K3(z16);
    }
}
