package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f84548e;

    public i0(j0 j0Var, boolean z16) {
        this.f84548e = j0Var;
        this.f84547d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f84547d;
        j0 j0Var = this.f84548e;
        if (z16) {
            AppBrandAuthorizeUI.Q6(j0Var.f84570b.f84592e, j0Var.f84569a);
        } else {
            k0 k0Var = j0Var.f84570b;
            AppBrandAuthorizeUI.Q6(k0Var.f84592e, k0Var.f84591d);
        }
        AppBrandAuthorizeUI appBrandAuthorizeUI = j0Var.f84570b.f84592e;
        Preference preference = appBrandAuthorizeUI.f84087p;
        if (preference != null) {
            if (appBrandAuthorizeUI.f84092u.f415025f != 1) {
                preference.O(R.string.f46036ju);
            } else {
                preference.O(R.string.f46035jt);
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) j0Var.f84570b.f84592e.f84085n).notifyDataSetChanged();
    }
}
