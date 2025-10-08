package com.tencent.mm.plugin.profile.ui.tab;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public final class e4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145214d;

    public e4(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145214d = contactWidgetTabBizInfo;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145214d;
        if (contactWidgetTabBizInfo.h()) {
            bu0.v0.f17957a.a(new d4(contactWidgetTabBizInfo));
            return false;
        }
        ContactWidgetTabBizInfo.a(contactWidgetTabBizInfo);
        return false;
    }
}
