package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes2.dex */
public final class u0 implements t42.k7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f103271a;

    public u0(j1 j1Var) {
        this.f103271a = j1Var;
    }

    @Override // t42.k7
    public boolean a() {
        View refreshHeader = this.f103271a.f101166n.getRefreshHeader();
        boolean z16 = false;
        if (refreshHeader != null && refreshHeader.getVisibility() == 0) {
            z16 = true;
        }
        return !z16;
    }

    @Override // t42.k7
    public boolean b(boolean z16) {
        return this.f103271a.f101166n.J(z16);
    }
}
