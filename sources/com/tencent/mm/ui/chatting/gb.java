package com.tencent.mm.ui.chatting;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class gb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ResourcesExceedUI f189568d;

    public gb(ResourcesExceedUI resourcesExceedUI) {
        this.f189568d = resourcesExceedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f189568d.finish();
        return true;
    }
}
