package com.tencent.mm.plugin.profile.ui.tab;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class k3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145259d;

    public k3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145259d = contactWidgetTabBizInfo;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f145259d.f145141d.onBackPressed();
        return true;
    }
}
