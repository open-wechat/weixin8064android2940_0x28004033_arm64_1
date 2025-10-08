package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SnsMsgUIWithRelevance extends SnsMsgUI {
    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public void U6() {
        SnsMethodCalculate.markStartTimeMs("addRightOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markEndTimeMs("addRightOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public bk V6() {
        SnsMethodCalculate.markStartTimeMs("createSnsMsgAdapter", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        qk qkVar = new qk(this, this, new com.tencent.mm.plugin.sns.storage.q1());
        SnsMethodCalculate.markEndTimeMs("createSnsMsgAdapter", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        return qkVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public int Y6() {
        SnsMethodCalculate.markStartTimeMs("getBackGroundColorResource", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markEndTimeMs("getBackGroundColorResource", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        return R.color.f35330a;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public int a7() {
        SnsMethodCalculate.markStartTimeMs("getListFooterLayoutId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markEndTimeMs("getListFooterLayoutId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        return R.layout.ec7;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public int b7() {
        SnsMethodCalculate.markStartTimeMs("getMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markEndTimeMs("getMMtitleStringId", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        return R.string.jcy;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public boolean d7() {
        SnsMethodCalculate.markStartTimeMs("isAllMsgFooter", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markEndTimeMs("isAllMsgFooter", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public boolean f7() {
        SnsMethodCalculate.markStartTimeMs("isEnableUpdateToReadOnDestroy", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markEndTimeMs("isEnableUpdateToReadOnDestroy", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public void g7() throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onListFooterClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markStartTimeMs("showSnsMsgWithAll", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        Intent intent = new Intent();
        intent.setClass(this, SnsMsgUIWithAll.class);
        intent.putExtra("sns_msg_force_show_all", true);
        intent.putExtra("sns_msg_comment_list_scene", 1);
        intent.putExtra("sns_msg_can_update_to_read", false);
        intent.putStringArrayListExtra("sns_msg_forbid_access_snsid_list", new ArrayList<>(Z6()));
        startActivityForResult(intent, 24);
        SnsMethodCalculate.markEndTimeMs("showSnsMsgWithAll", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        SnsMethodCalculate.markEndTimeMs("onListFooterClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public void i7() {
        SnsMethodCalculate.markStartTimeMs("setBackBtnListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        setBackBtn(new nk(this));
        SnsMethodCalculate.markEndTimeMs("setBackBtnListener", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI
    public void k7() {
        SnsMethodCalculate.markStartTimeMs("setMsgListBackground", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        ListView listView = this.f157494e;
        if (listView != null) {
            listView.setBackgroundColor(getColor(R.color.f35330a));
        }
        SnsMethodCalculate.markEndTimeMs("setMsgListBackground", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        super.onActivityResult(i16, i17, intent);
        if (i16 == 24 && i17 == -1) {
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
                return;
            } else if (intent.getBooleanExtra("is_clear_all_msg", false)) {
                com.tencent.mm.plugin.appbrand.utils.s4.b(new ok(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsMsgUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
        if (this.C && com.tencent.mm.plugin.sns.model.l4.Qb().v1() > 0) {
            com.tencent.mm.plugin.sns.model.l4.Qb().X1();
        }
        Intent intent = new Intent();
        intent.putExtra("sns_cmd_list", this.f157507u);
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance");
    }
}
