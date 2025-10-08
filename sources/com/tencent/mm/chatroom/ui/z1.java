package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class z1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GroupAdminManagerUI f61644d;

    public z1(GroupAdminManagerUI groupAdminManagerUI) {
        this.f61644d = groupAdminManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f61644d.finish();
        return true;
    }
}
