package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class f4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizTimeLineSettingUI f88712d;

    public f4(BizTimeLineSettingUI bizTimeLineSettingUI) {
        this.f88712d = bizTimeLineSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f88712d.finish();
        return true;
    }
}
