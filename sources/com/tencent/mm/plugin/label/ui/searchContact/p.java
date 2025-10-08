package com.tencent.mm.plugin.label.ui.searchContact;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134889d;

    public p(ContactManagerUI contactManagerUI) {
        this.f134889d = contactManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f134889d.finish();
        return false;
    }
}
