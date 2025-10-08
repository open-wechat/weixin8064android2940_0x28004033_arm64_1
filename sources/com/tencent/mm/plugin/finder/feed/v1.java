package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes2.dex */
public final class v1 implements t42.k7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f105012a;

    public v1(b2 b2Var) {
        this.f105012a = b2Var;
    }

    @Override // t42.k7
    public boolean a() {
        View refreshHeader = this.f105012a.f100461g.getRefreshHeader();
        boolean z16 = false;
        if (refreshHeader != null && refreshHeader.getVisibility() == 0) {
            z16 = true;
        }
        return !z16;
    }

    @Override // t42.k7
    public boolean b(boolean z16) {
        return this.f105012a.f100461g.J(z16);
    }
}
