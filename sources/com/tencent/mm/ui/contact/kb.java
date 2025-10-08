package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class kb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSelectConversationAddressUI f194063d;

    public kb(SnsSelectConversationAddressUI snsSelectConversationAddressUI) {
        this.f194063d = snsSelectConversationAddressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsSelectConversationAddressUI snsSelectConversationAddressUI = this.f194063d;
        if (snsSelectConversationAddressUI.n7(snsSelectConversationAddressUI.D.size())) {
            return false;
        }
        Intent intent = new Intent();
        ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1((String[]) snsSelectConversationAddressUI.D.toArray(new String[0]));
        if (arrayListP1 == null || arrayListP1.size() == 0) {
            intent.putExtra("Select_Conv_User", "");
        } else {
            intent.putExtra("Select_Conv_User", com.tencent.mm.sdk.platformtools.x8.c1(arrayListP1, ","));
        }
        snsSelectConversationAddressUI.setResult(-1, intent);
        snsSelectConversationAddressUI.finish();
        com.tencent.mm.sdk.platformtools.x3.i(new jb(this), 100L);
        snsSelectConversationAddressUI.hideVKB();
        return true;
    }
}
