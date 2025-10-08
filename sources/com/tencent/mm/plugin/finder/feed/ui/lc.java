package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class lc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveSelectRoomForLuckMoneyUI f104507d;

    public lc(FinderLiveSelectRoomForLuckMoneyUI finderLiveSelectRoomForLuckMoneyUI) {
        this.f104507d = finderLiveSelectRoomForLuckMoneyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderLiveSelectRoomForLuckMoneyUI.G;
        FinderLiveSelectRoomForLuckMoneyUI finderLiveSelectRoomForLuckMoneyUI = this.f104507d;
        finderLiveSelectRoomForLuckMoneyUI.getClass();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(finderLiveSelectRoomForLuckMoneyUI.E);
        Intent intent = new Intent();
        intent.putStringArrayListExtra("KEY_LUCKY_MONEY_CHAT_ROOM_USERNAME", arrayList);
        finderLiveSelectRoomForLuckMoneyUI.setResult(-1, intent);
        finderLiveSelectRoomForLuckMoneyUI.finish();
        finderLiveSelectRoomForLuckMoneyUI.o7();
        finderLiveSelectRoomForLuckMoneyUI.S6().notifyDataSetChanged();
        return true;
    }
}
