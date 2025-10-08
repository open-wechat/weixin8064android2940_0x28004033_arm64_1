package com.tencent.mm.plugin.finder.account.component;

import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;

/* loaded from: classes2.dex */
public final class m implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAccountSwitchDrawer f96012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f96013e;

    public m(FinderAccountSwitchDrawer finderAccountSwitchDrawer, s sVar) {
        this.f96012d = finderAccountSwitchDrawer;
        this.f96013e = sVar;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        this.f96012d.t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        if (z16 || z17) {
            return;
        }
        this.f96012d.t(this);
        s sVar = this.f96013e;
        sVar.getClass();
        sVar.getClass();
    }
}
