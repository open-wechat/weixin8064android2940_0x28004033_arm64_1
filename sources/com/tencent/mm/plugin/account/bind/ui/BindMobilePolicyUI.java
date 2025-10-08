package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.BindPhoneGuidancePageReportStruct;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.account.bind.ui.BindMobilePolicyUI;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import dr.h0;
import java.util.Map;
import pz0.c;
import qz0.b2$$a;
import qz0.b2$$b;
import qz0.d2;
import qz0.e2;
import qz0.f2;
import rg0.j1;
import rz0.d1;
import rz0.p0;
import tw4.a;

@a(3)
/* loaded from: classes7.dex */
public class BindMobilePolicyUI extends BindMContactIntroUI {
    public static final /* synthetic */ int D = 0;
    public String A;
    public String B;
    public r3 C;

    /* renamed from: y */
    public Map f68780y;

    /* renamed from: z */
    public boolean f68781z;

    public static void W6() {
        m2.j("MicroMsg.BindMobilePolicyUI", "checkAndStartBindPhoneGuidance %s", Integer.valueOf(d1.f350911i));
        d0.d(z9.f182650b, new Bundle(), pz0.a.class, new b2$$a());
    }

    public static void X6() {
        m2.j("MicroMsg.BindMobilePolicyUI", "clearBindPhoneGuidance", null);
        Bundle bundle = new Bundle();
        bundle.putString("key_wording_cfg", null);
        d0.d(z9.f182650b, bundle, c.class, new b2$$b());
    }

    public static void Z6(final String str) {
        m2.j("MicroMsg.BindMobilePolicyUI", "startBindPhoneGuidanceUI %s", str);
        Bundle bundle = new Bundle();
        bundle.putString("key_wording_cfg", str);
        d0.d(z9.f182650b, bundle, c.class, new r() { // from class: qz0.b2$$c
            @Override // com.tencent.mm.ipcinvoker.r
            public final void a(Object obj) {
                String str2 = str;
                int i16 = BindMobilePolicyUI.D;
                ((rd5.t0) rd5.t0.f344539d).B(new b2$$d(str2));
            }
        });
    }

    @Override // com.tencent.mm.ui.MMWizardActivity
    public void M6() {
        N6(1);
        X6();
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI
    public void R6() {
        Y6(12901);
        hideVKB();
        if (this.f68749w != 9 || this.f68741o == h0.SUCC) {
            super.R6();
            return;
        }
        r1 r1Var = new r1(getContext());
        r1Var.g((String) this.f68780y.get(".sysmsg.BindPhoneGuidance.doublecheck_content"));
        r1Var.j((String) this.f68780y.get(".sysmsg.BindPhoneGuidance.doublecheck_cancel"));
        r1Var.n((String) this.f68780y.get(".sysmsg.BindPhoneGuidance.doublecheck_ok"));
        r1Var.a(true);
        r1Var.b(new f2(this));
        r1Var.o();
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI
    public void S6() {
        Y6(12902);
        super.S6();
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI
    public void T6(Intent intent) {
        intent.putExtra("bind_hint_text", getString(R.string.a_f));
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI
    public void V6() {
        if (this.f68741o != h0.NO_INIT) {
            super.V6();
            return;
        }
        showOptionMenu(1, false);
        this.f68737h.setVisibility(0);
        this.f68740n.setVisibility(8);
        oj.p0(this.f68735f.getPaint());
        TextView textView = this.f68735f;
        Map map = this.f68780y;
        textView.setText(map != null ? (CharSequence) map.get(".sysmsg.BindPhoneGuidance.guidanceTitle") : getString(R.string.agk));
        TextView textView2 = this.f68737h;
        Map map2 = this.f68780y;
        textView2.setText(map2 != null ? (CharSequence) map2.get(".sysmsg.BindPhoneGuidance.guidanceTip") : getString(R.string.agj));
        this.f68737h.setTextSize(0, is4.a.f(this, R.dimen.k) * is4.a.m(this));
        if (x8.K0(this.A)) {
            this.f68739m.setText(R.string.afs);
        } else {
            this.f68739m.setText(this.A);
        }
    }

    public final void Y6(int i16) {
        BindPhoneGuidancePageReportStruct bindPhoneGuidancePageReportStruct = new BindPhoneGuidancePageReportStruct();
        bindPhoneGuidancePageReportStruct.f52689e = 1029L;
        bindPhoneGuidancePageReportStruct.f52690f = i16;
        bindPhoneGuidancePageReportStruct.f52688d = 0L;
        bindPhoneGuidancePageReportStruct.f52692h = bindPhoneGuidancePageReportStruct.b("GuidanceScene", this.B, true);
        bindPhoneGuidancePageReportStruct.k();
        bindPhoneGuidancePageReportStruct.o();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.dd);
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.k7;
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        Map mapC = da.c(getIntent().getStringExtra("key_wording_cfg"), "sysmsg", null);
        this.f68780y = mapC;
        if (mapC == null) {
            return;
        }
        m2.j("MicroMsg.BindMobilePolicyUI", "wording:%s", mapC);
        this.A = (String) this.f68780y.get(".sysmsg.BindPhoneGuidance.guidanceBtn");
        this.f68781z = "yes".equals(this.f68780y.get(".sysmsg.BindPhoneGuidance.syncEscape"));
        String str = (String) this.f68780y.get(".sysmsg.BindPhoneGuidance.guidanceScene");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.B = str;
        BindPhoneGuidancePageReportStruct bindPhoneGuidancePageReportStruct = new BindPhoneGuidancePageReportStruct();
        bindPhoneGuidancePageReportStruct.f52688d = 1L;
        bindPhoneGuidancePageReportStruct.f52692h = bindPhoneGuidancePageReportStruct.b("GuidanceScene", this.B, true);
        bindPhoneGuidancePageReportStruct.k();
        bindPhoneGuidancePageReportStruct.o();
        h0 h0VarB = p0.b();
        if (h0VarB == h0.NO_INIT || h0VarB == h0.SET_MOBILE) {
            j1.u().d().w(4097, "");
            j1.u().d().w(6, "");
        }
        super.initView();
        Map map = this.f68780y;
        if (map != null && "yes".equals(map.get(".sysmsg.BindPhoneGuidance.canUseBankAuthInstead"))) {
            TextView textView = (TextView) findViewById(R.id.mo7);
            textView.setOnClickListener(new d2(this));
            textView.setVisibility(0);
            return;
        }
        Map map2 = this.f68780y;
        if (map2 == null || map2.get(".sysmsg.BindPhoneGuidance.guidanceHelp") == null) {
            return;
        }
        TextView textView2 = (TextView) findViewById(R.id.mo7);
        textView2.setText((CharSequence) this.f68780y.get(".sysmsg.BindPhoneGuidance.guidanceHelp.tips"));
        textView2.setOnClickListener(new e2(this));
        textView2.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Map map;
        super.onActivityResult(i16, i17, intent);
        if (i16 != 100 || intent == null || (map = (Map) intent.getBundleExtra("result_data").getSerializable("next_params")) == null || !"continue_bind_mobile".equalsIgnoreCase((String) map.get("next_step"))) {
            return;
        }
        S6();
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI, com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        hideActionbarLine();
        overridePendingTransition(R.anim.df, R.anim.p);
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        overridePendingTransition(R.anim.p, R.anim.dd);
        j1.d().s(268, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var.getType() == 268) {
            r3 r3Var = this.C;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                M6();
            } else {
                Toast.makeText(this, String.format("(%s,%s,%s)", Integer.valueOf(i16), Integer.valueOf(i17), str), 0).show();
            }
        }
    }
}
