package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class b1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianUI f163036d;

    public b1(BindGuardianUI bindGuardianUI) {
        this.f163036d = bindGuardianUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f163036d.finish();
        return true;
    }
}
