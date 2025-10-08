package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class ConvBoxServiceConversationUI extends BaseConversationUI {
    static final String TAG = "MicroMsg.ConvBoxServiceConversationUI";
    private View contentView;

    public static class ConvBoxServiceConversationFmUI extends BaseConversationUI.BaseConversationFmUI {
        public static final int CONTEXT_MENU_LONGCLICK_DELETE = 4;
        public static final int CONTEXT_MENU_LONGCLICK_DISMISS = 3;
        public static final int CONTEXT_MENU_LONGCLICK_MARK_READ = 2;
        public static final int CONTEXT_MENU_LONGCLICK_SET_UN_READ = 1;
        private static final String TAG = "MicroMsg.ConvBoxServiceConversationFmUI";
        private o2 adapter;
        private ListView appbrandMessageLV;
        private com.tencent.mm.storage.p3 conversation;
        private TextView emptyTipTv;
        private String mAppId;
        private String superUsername;
        private int x_down;
        private int y_down;
        private String talker = "";
        private y2 clickStatusController = new y2();
        boolean isFirstOnResume = true;
        private com.tencent.mm.ui.widget.dialog.r3 tipDialog = null;

        public boolean isReaded(String str) {
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str);
            return (p3VarP == null || p3VarP.g1() > 0 || p3VarP.g2(1048576)) ? false : true;
        }

        public void setShowView(int i16) {
            if (i16 <= 0) {
                this.emptyTipTv.setVisibility(0);
                this.appbrandMessageLV.setVisibility(8);
            } else {
                this.emptyTipTv.setVisibility(8);
                this.appbrandMessageLV.setVisibility(0);
            }
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment
        public int getLayoutId() {
            return R.layout.d1c;
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI
        /* renamed from: getUserName */
        public String getF194479d() {
            return this.superUsername;
        }

        public void initView() {
            setMMTitle(getString(R.string.bl4));
            this.appbrandMessageLV = (ListView) findViewById(R.id.odk);
            TextView textView = (TextView) findViewById(R.id.dfo);
            this.emptyTipTv = textView;
            textView.setTextColor(getResources().getColor(R.color.FG_2));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.emptyTipTv.getLayoutParams();
            layoutParams.topMargin = 200;
            this.emptyTipTv.setLayoutParams(layoutParams);
            this.emptyTipTv.setText(R.string.bl3);
            setBackBtn(new i0(this));
            this.adapter = new u0(thisActivity(), this.superUsername, new j0(this));
            this.adapter.getClass();
            this.appbrandMessageLV.setAdapter((ListAdapter) this.adapter);
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "data count:" + this.adapter.getCount(), null);
            this.appbrandMessageLV.setOnItemClickListener(new k0(this));
            this.appbrandMessageLV.setOnTouchListener(new l0(this));
            this.appbrandMessageLV.setOnItemLongClickListener(new r0(this));
            this.adapter.getClass();
            this.adapter.getClass();
            ViewGroup viewGroup = (ViewGroup) getActivity().findViewById(R.id.huh);
            boolean z16 = (oj.s0() && (oj.Q() || oj.R() || oj.y() || oj.d0())) || oj.Y() || oj.t0();
            if (viewGroup == null || z16) {
                return;
            }
            viewGroup.setImportantForAccessibility(4);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "onActivityCreated", null);
            super.onActivityCreated(bundle);
            String stringExtra = getStringExtra("Contact_User");
            this.superUsername = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                this.superUsername = "conversationboxservice";
            }
            initView();
            ((ht4.y0) nt0.n8.b().s()).a(this.adapter);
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

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onDestroy() {
            if (rg0.j1.a()) {
                ((ht4.y0) nt0.n8.b().s()).e(this.adapter);
            }
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this.adapter);
            o2 o2Var = this.adapter;
            if (o2Var != null) {
                o2Var.E();
            }
            ViewGroup viewGroup = (ViewGroup) getActivity().findViewById(R.id.huh);
            boolean z16 = (oj.s0() && (oj.Q() || oj.R() || oj.y() || oj.d0())) || oj.Y() || oj.t0();
            if (viewGroup != null && !z16) {
                viewGroup.setImportantForAccessibility(1);
            }
            super.onDestroy();
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onPause() {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "on pause", null);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).d0(this.superUsername);
            o2 o2Var = this.adapter;
            if (o2Var != null) {
                o2Var.F();
            }
            ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
            com.tencent.mm.modelsimple.h1.M("@placeholder_foldgroup", 1);
            super.onPause();
        }

        @Override // com.tencent.mm.ui.conversation.BaseConversationUI.BaseConversationFmUI, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
        public void onResume() {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "on resume", null);
            o2 o2Var = this.adapter;
            if (o2Var != null) {
                o2Var.G();
            }
            this.adapter.q();
            if (this.isFirstOnResume) {
                ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
                com.tencent.mm.modelsimple.h1.M("@placeholder_foldgroup", 1);
                this.isFirstOnResume = false;
            }
            this.clickStatusController.b(0);
            super.onResume();
            setUnread(nt0.e2.c(1), true);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        ((k05.c) ((iw.j) bv4.n0.c(iw.j.class))).Fa(false);
    }

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = ad.b(this).inflate(R.layout.nn, (ViewGroup) null);
        this.contentView = viewInflate;
        setContentView(viewInflate);
        this.conversationFm = new ConvBoxServiceConversationFmUI();
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.jmc, this.conversationFm, null, 1);
        i2VarBeginTransaction.d();
        qo4.l1.d(this, this.contentView);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.ConvBoxServiceConversationUI);
    }
}
