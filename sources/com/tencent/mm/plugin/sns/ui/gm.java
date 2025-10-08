package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class gm implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSelectChatRoomUI f158647d;

    public gm(SnsSelectChatRoomUI snsSelectChatRoomUI) {
        this.f158647d = snsSelectChatRoomUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI$1");
        int i16 = SnsSelectChatRoomUI.G;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsSelectChatRoomUI snsSelectChatRoomUI = this.f158647d;
        ArrayList arrayListO7 = snsSelectChatRoomUI.o7(false);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        snsSelectChatRoomUI.getClass();
        SnsMethodCalculate.markStartTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectChatRoomUI", "sns post who can see scene,users=%s", arrayListO7.toString());
        ArrayList arrayListO72 = snsSelectChatRoomUI.o7(false);
        arrayListO72.remove(nt0.w1.s());
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayListO72, ",");
        Intent intent = new Intent();
        intent.putExtra("select_chatrooms", strC1);
        snsSelectChatRoomUI.setResult(-1, intent);
        snsSelectChatRoomUI.finish();
        snsSelectChatRoomUI.S6().notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI$1");
        return true;
    }
}
