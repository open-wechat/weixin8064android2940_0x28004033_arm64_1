package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class av implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f158037d;

    public av(SnsUserUI snsUserUI) {
        this.f158037d = snsUserUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$15");
        boolean zBooleanValue = SnsMsgInteractionMgr.N6().booleanValue();
        SnsUserUI snsUserUI = this.f158037d;
        if (zBooleanValue) {
            Intent intent = new Intent();
            intent.setClass(snsUserUI, SnsMsgUIWithAll.class);
            intent.putExtra("sns_msg_force_show_all", true);
            intent.putExtra("sns_msg_comment_list_scene", 2);
            intent.putExtra("sns_msg_can_update_to_read", true);
            snsUserUI.startActivityForResult(intent, 8);
            SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$15");
            return true;
        }
        Intent intent2 = new Intent();
        intent2.setClass(snsUserUI, SnsMsgUI.class);
        intent2.putExtra("sns_msg_force_show_all", false);
        intent2.putExtra("sns_msg_can_update_to_read", true);
        intent2.putExtra("sns_msg_comment_list_scene", 2);
        snsUserUI.startActivityForResult(intent2, 8);
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$15");
        return true;
    }
}
