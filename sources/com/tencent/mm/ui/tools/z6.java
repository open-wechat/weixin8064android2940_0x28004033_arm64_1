package com.tencent.mm.ui.tools;

import android.view.Menu;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes12.dex */
public class z6 implements h7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f197561a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Menu f197562b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k7 f197563c;

    public z6(k7 k7Var, FragmentActivity fragmentActivity, Menu menu) {
        this.f197563c = k7Var;
        this.f197561a = fragmentActivity;
        this.f197562b = menu;
    }

    @Override // com.tencent.mm.ui.tools.h7
    public void collapseActionView() {
        Menu menu = this.f197562b;
        k7 k7Var = this.f197563c;
        FragmentActivity fragmentActivity = this.f197561a;
        k7Var.d(fragmentActivity, true, k7Var.f(menu, fragmentActivity));
    }

    @Override // com.tencent.mm.ui.tools.h7
    public void expandActionView() {
        Menu menu = this.f197562b;
        k7 k7Var = this.f197563c;
        FragmentActivity fragmentActivity = this.f197561a;
        k7Var.e(fragmentActivity, true, k7Var.f(menu, fragmentActivity));
    }
}
