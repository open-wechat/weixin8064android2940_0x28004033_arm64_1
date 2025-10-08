package com.tencent.mm.ui.tools;

import android.view.Menu;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes12.dex */
public class a7 implements h7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f197025a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Menu f197026b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k7 f197027c;

    public a7(k7 k7Var, FragmentActivity fragmentActivity, Menu menu) {
        this.f197027c = k7Var;
        this.f197025a = fragmentActivity;
        this.f197026b = menu;
    }

    @Override // com.tencent.mm.ui.tools.h7
    public void collapseActionView() {
        Menu menu = this.f197026b;
        k7 k7Var = this.f197027c;
        FragmentActivity fragmentActivity = this.f197025a;
        k7Var.d(fragmentActivity, true, k7Var.f(menu, fragmentActivity));
    }

    @Override // com.tencent.mm.ui.tools.h7
    public void expandActionView() {
        Menu menu = this.f197026b;
        k7 k7Var = this.f197027c;
        FragmentActivity fragmentActivity = this.f197025a;
        k7Var.e(fragmentActivity, true, k7Var.f(menu, fragmentActivity));
    }
}
