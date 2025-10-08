package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class wb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSelectConversationUI f194289d;

    public wb(SnsSelectConversationUI snsSelectConversationUI) {
        this.f194289d = snsSelectConversationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsSelectConversationUI snsSelectConversationUI = this.f194289d;
        List list = snsSelectConversationUI.f193642J;
        if (list != null) {
            list.size();
        }
        if (snsSelectConversationUI.p7(snsSelectConversationUI.f193642J.size())) {
            return false;
        }
        Intent intent = new Intent();
        ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1((String[]) snsSelectConversationUI.f193642J.toArray(new String[0]));
        if (arrayListP1 == null || arrayListP1.size() == 0) {
            intent.putExtra("Select_Contact", "");
        } else {
            intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(arrayListP1, ","));
        }
        snsSelectConversationUI.setResult(-1, intent);
        snsSelectConversationUI.finish();
        com.tencent.mm.sdk.platformtools.x3.i(new vb(this), 100L);
        snsSelectConversationUI.hideVKB();
        return true;
    }
}
