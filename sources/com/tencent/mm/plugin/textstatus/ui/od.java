package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class od implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164227d;

    public od(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        this.f164227d = textStatusOtherTopicFriendsActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f164227d.onBackPressed();
        return true;
    }
}
