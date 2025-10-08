package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandResetAllServiceUnreadCountEvent;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.chatting.AppBrandServiceChattingUI;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import wq4.m80;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class AppBrandServiceConversationUI extends BaseConversationUI {
    private static final String TAG = "MicroMsg.AppBrandServiceConversationUI";
    private View contentView;

    public static class AppBrandServiceConversationFmUI extends BaseConversationUI.BaseConversationFmUI implements tw4.t4 {
        private static final int CONTEXT_MENU_LONGCLICK_ACCEPT_MSG = 1;
        private static final int CONTEXT_MENU_LONGCLICK_DELETE = 3;
        private static final int CONTEXT_MENU_LONGCLICK_DISMISS = 4;
        private static final int CONTEXT_MENU_LONGCLICK_REFUSE_MSG = 2;
        private static final String TAG = "MicroMsg.AppBrandServiceConversationFmUI";
        private o2 adapter;
        private qw4.z appBrandServiceActionSheet;
        private ListView appbrandMessageLV;
        private com.tencent.mm.ui.tools.m5 contextMenuHelper;
        private com.tencent.mm.storage.p3 conversation;
        private TextView emptyTipTv;
        private int fromScene;
        private String mAppId;
        private String mSceneId;
        private String superUsername;
        private String talker = "";
        private com.tencent.mm.ui.widget.dialog.r3 tipDialog = null;
        private boolean isDeleteCancel = false;

        private void asyncDelMsg(String str) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "async del msg talker:%s", str);
            com.tencent.mm.storage.i8 i8VarR7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(str);
            m80 m80Var = new m80();
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = str == null ? "" : str;
            oh5Var.f406578e = true;
            m80Var.f404751d = oh5Var;
            m80Var.f404753f = i8VarR7.P0();
            ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(8, m80Var));
            this.isDeleteCancel = false;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(thisActivity(), getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new b(this));
            customerMsgOperateReport(5);
            nt0.g9.h(str, new c(this, r3VarP));
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            com.tencent.mm.modelsimple.h1.L(str, 15);
        }

        private void batchSyncForWxaContact() {
            List list;
            o2 o2Var = this.adapter;
            if (o2Var == null || o2Var.getCount() == 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "batchSyncForWxaContact, size:%d", Integer.valueOf(this.adapter.getCount()));
            o2 o2Var2 = this.adapter;
            if (!(o2Var2 instanceof k) || (list = ((k) o2Var2).N) == null || ((ArrayList) list).size() <= 0) {
                return;
            }
            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).getClass();
            if (com.tencent.mm.sdk.platformtools.x8.L0(list)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaAttrExportService", "batchSync list %s", com.tencent.mm.sdk.platformtools.x8.c1(list, ", "));
            com.tencent.mm.plugin.appbrand.config.p.c(list, h21.w0.WXA_CUSTOMER_SERVICE, null);
        }

        private void cleadAllServiceAppBrandUnreadCount() {
            new AppBrandResetAllServiceUnreadCountEvent().e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void delConversationAndMsg(String str) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG, "Delete Conversation and messages fail because username is null or nil.", null);
                return;
            }
            asyncDelMsg(str);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(str);
            ((rd5.t0) rd5.t0.f344539d).g(new a(this));
        }

        private void enterConversationReport() {
            String str;
            int i16;
            if (this.adapter == null) {
                return;
            }
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p("appbrandcustomerservicemsg");
            int iG1 = (p3VarP == null || com.tencent.mm.sdk.platformtools.x8.K0(p3VarP.l1())) ? 0 : p3VarP.g1();
            com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) this.adapter.getItem(0);
            str = "";
            if (p3Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(p3Var.l1())) {
                String strJ = p3Var.j();
                str = strJ != null ? strJ : "";
                h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(p3Var.l1());
                this.mAppId = b5VarDa == null ? null : b5VarDa.field_appId;
            }
            String str2 = str;
            if (iG1 > 0) {
                int count = this.adapter.getCount();
                i16 = 0;
                for (int i17 = 0; i17 < count; i17++) {
                    com.tencent.mm.storage.p3 p3Var2 = (com.tencent.mm.storage.p3) this.adapter.getItem(i17);
                    if (p3Var2.g1() + p3Var2.i1() > 0) {
                        i16++;
                    }
                }
            } else {
                i16 = 0;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13797, this.mSceneId, Integer.valueOf(iG1), Integer.valueOf(i16), this.mAppId, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), 0, str2);
            ts2.j.f366822a.a(1L);
        }

        private String intToString(int i16) {
            return new BigInteger(Integer.toBinaryString(i16), 2).toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setShowView(int i16) {
            if (i16 <= 0) {
                this.emptyTipTv.setVisibility(0);
                this.appbrandMessageLV.setVisibility(8);
            } else {
                this.emptyTipTv.setVisibility(8);
                this.appbrandMessageLV.setVisibility(0);
            }
        }

        public void customerMsgOperateReport(int i16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13798, Integer.valueOf(i16), this.mAppId, 0, this.mSceneId, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
        }

        public void entryCustomerMsgDialogReport(String str, int i16) {
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str);
            if (p3VarP == null) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG, "cvs:%s is null, error", str);
                return;
            }
            int iG1 = p3VarP.g1();
            String str2 = this.mSceneId;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13799, this.mAppId, Integer.valueOf(i16), Integer.valueOf(iG1), str2, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()));
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return R.layout.d1c;
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI
        public String getUserName() {
            return this.superUsername;
        }

        public void initView() {
            setMMTitle(getString(R.string.f46062kk));
            this.appbrandMessageLV = (ListView) findViewById(R.id.odk);
            TextView textView = (TextView) findViewById(R.id.dfo);
            this.emptyTipTv = textView;
            textView.setText(R.string.l_);
            setBackBtn(new f(this));
            this.appBrandServiceActionSheet = new qw4.z(thisActivity());
            this.adapter = new k(thisActivity(), this.superUsername, new g(this));
            this.adapter.getClass();
            this.appbrandMessageLV.setAdapter((ListAdapter) this.adapter);
            this.contextMenuHelper = new com.tencent.mm.ui.tools.m5(thisActivity());
            this.appbrandMessageLV.setOnItemClickListener(new h(this));
            this.appbrandMessageLV.setOnItemLongClickListener(new i(this));
            this.adapter.getClass();
            this.adapter.getClass();
            this.adapter.getClass();
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "onActivityCreated", null);
            super.onActivityCreated(bundle);
            String stringExtra = getStringExtra("Contact_User");
            this.superUsername = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                this.superUsername = "appbrandcustomerservicemsg";
            }
            int intExtra = getIntExtra("app_brand_conversation_from_scene", 1);
            this.fromScene = intExtra;
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "fromScene:%d", Integer.valueOf(intExtra));
            this.mSceneId = System.currentTimeMillis() + intToString(nt0.n8.b().D());
            initView();
            addIconOptionMenu(1, R.string.f45786ch, R.raw.icons_outlined_search, new d(this));
            addIconOptionMenu(2, R.string.f45787ci, R.raw.app_brand_setting, new e(this));
            ((ht4.y0) nt0.n8.b().s()).a(this.adapter);
            cleadAllServiceAppBrandUnreadCount();
            enterConversationReport();
            batchSyncForWxaContact();
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int i16, int i17, Intent intent) {
            super.onActivityResult(i16, i17, intent);
            String str = this.talker;
            if (str == null || str.isEmpty()) {
                return;
            }
            this.talker = "";
        }

        @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(this.talker);
            if (b5VarDa != null && (b5VarDa.field_appOpt & 2) > 0) {
                contextMenu.add(adapterContextMenuInfo.position, 1, 0, R.string.f46169nm);
            } else {
                contextMenu.add(adapterContextMenuInfo.position, 2, 0, R.string.f46171no);
            }
            contextMenu.add(adapterContextMenuInfo.position, 3, 0, R.string.boo);
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            if (rg0.j1.a()) {
                ((ht4.y0) nt0.n8.b().s()).e(this.adapter);
            }
            batchSyncForWxaContact();
            o2 o2Var = this.adapter;
            if (o2Var != null) {
                o2Var.E();
            }
            super.onDestroy();
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.talker, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG, "changed biz stick status failed, contact is null, talker = " + this.talker, null);
                return;
            }
            int itemId = menuItem.getItemId();
            if (itemId == 1) {
                qw4.z zVar = this.appBrandServiceActionSheet;
                zVar.f340776e = this.talker;
                zVar.f340779h = this.fromScene;
                zVar.f340778g = this.mSceneId;
                zVar.f340780i = true;
                zVar.e(3);
                return;
            }
            if (itemId != 2) {
                if (itemId != 3) {
                    return;
                }
                delConversationAndMsg(this.talker);
            } else {
                qw4.z zVar2 = this.appBrandServiceActionSheet;
                zVar2.f340776e = this.talker;
                zVar2.f340779h = this.fromScene;
                zVar2.f340778g = this.mSceneId;
                zVar2.f340780i = true;
                zVar2.e(4);
            }
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onPause() {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "on pause", null);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).d0(this.superUsername);
            o2 o2Var = this.adapter;
            if (o2Var != null) {
                o2Var.F();
            }
            super.onPause();
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onResume() {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "on resume", null);
            o2 o2Var = this.adapter;
            if (o2Var != null) {
                o2Var.G();
            }
            super.onResume();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI
    public ChattingUIFragment getChattingUIFragment() {
        return new AppBrandServiceChattingUI.AppBrandServiceChattingFmUI();
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = ad.b(this).inflate(R.layout.f44336nn, (ViewGroup) null);
        this.contentView = viewInflate;
        setContentView(viewInflate);
        this.conversationFm = new AppBrandServiceConversationFmUI();
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.jmc, this.conversationFm, null, 1);
        i2VarBeginTransaction.d();
        qo4.l1.d(this, this.contentView);
    }
}
