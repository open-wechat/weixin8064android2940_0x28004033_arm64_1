package com.tencent.mm.ui.conversation;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class kb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifyConversationUI f194915d;

    public kb(ServiceNotifyConversationUI serviceNotifyConversationUI) {
        this.f194915d = serviceNotifyConversationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194915d.finish();
        return true;
    }
}
