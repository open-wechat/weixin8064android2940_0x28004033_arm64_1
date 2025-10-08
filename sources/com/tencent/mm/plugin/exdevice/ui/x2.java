package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class x2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceFollowsUI f94174d;

    public x2(ExdeviceFollowsUI exdeviceFollowsUI) {
        this.f94174d = exdeviceFollowsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ExdeviceFollowsUI exdeviceFollowsUI = this.f94174d;
        String string = exdeviceFollowsUI.getString(R.string.f46545yv);
        ExdeviceFollowsUI exdeviceFollowsUI2 = this.f94174d;
        exdeviceFollowsUI.f93736m = tw4.e1.Q(exdeviceFollowsUI, string, exdeviceFollowsUI2.getString(R.string.ggc), true, true, new w2(exdeviceFollowsUI2));
        exdeviceFollowsUI2.f93733g = new tv1.n(null);
        rg0.j1.d().g(exdeviceFollowsUI2.f93733g);
        return true;
    }
}
