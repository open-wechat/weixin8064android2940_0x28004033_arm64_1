package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes.dex */
public final class kc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveRemindConsumeWecoinUI f104479d;

    public kc(FinderLiveRemindConsumeWecoinUI finderLiveRemindConsumeWecoinUI) {
        this.f104479d = finderLiveRemindConsumeWecoinUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        FinderLiveRemindConsumeWecoinUI finderLiveRemindConsumeWecoinUI = this.f104479d;
        long j16 = 0;
        int i16 = 0;
        for (Object obj : finderLiveRemindConsumeWecoinUI.f103622s) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            hc hcVar = (hc) obj;
            if (hcVar.f104361b) {
                j16 = hcVar.f104360a;
            }
            i16 = i17;
        }
        finderLiveRemindConsumeWecoinUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("KEY_SELECT_MOUNT", j16);
        finderLiveRemindConsumeWecoinUI.setResult(1, intent);
        finderLiveRemindConsumeWecoinUI.finish();
        return true;
    }
}
