package com.tencent.mm.plugin.profile.ui.tab;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public final class c4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145183d;

    public c4(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145183d = contactWidgetTabBizInfo;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ContactWidgetTabBizInfo.d(this.f145183d);
        return true;
    }
}
