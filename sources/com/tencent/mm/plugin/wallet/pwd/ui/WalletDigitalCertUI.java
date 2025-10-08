package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: classes10.dex */
public class WalletDigitalCertUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public TextView f168839e;

    /* renamed from: f, reason: collision with root package name */
    public ScrollView f168840f;

    /* renamed from: g, reason: collision with root package name */
    public Button f168841g;

    /* renamed from: h, reason: collision with root package name */
    public Button f168842h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f168843i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f168844m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f168845n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f168846o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f168847p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f168848q;

    public final void L6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDigitalCertUI", "updateCrtState", null);
        this.f168843i.removeAllViews();
        Vector vector = com.tencent.mm.wallet_core.model.p1.c().f200625g;
        com.tencent.mm.wallet_core.model.p1 p1VarC = com.tencent.mm.wallet_core.model.p1.c();
        p1VarC.getClass();
        if (!x8.K0(com.tencent.mm.wallet_core.model.p1.b()) && p1VarC.f200619a > 0) {
            this.f168841g.setVisibility(8);
            this.f168842h.setVisibility(0);
            this.f168839e.setText(R.string.f49326ku4);
            if (vector.size() == 0 || vector.size() == 1) {
                this.f168840f.setFillViewport(true);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f168842h.getLayoutParams();
                layoutParams.removeRule(3);
                layoutParams.addRule(12);
                layoutParams.bottomMargin = is4.a.b(getContext(), 96);
                this.f168842h.setLayoutParams(layoutParams);
            } else {
                this.f168840f.setFillViewport(false);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f168842h.getLayoutParams();
                layoutParams2.removeRule(12);
                layoutParams2.addRule(3, R.id.be_);
                layoutParams2.topMargin = is4.a.b(getContext(), 48);
                layoutParams2.bottomMargin = is4.a.b(getContext(), 64);
                this.f168842h.setLayoutParams(layoutParams2);
            }
        } else {
            this.f168841g.setVisibility(0);
            this.f168842h.setVisibility(8);
            this.f168839e.setText(R.string.kts);
            if (vector.size() == 0) {
                this.f168840f.setFillViewport(true);
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f168841g.getLayoutParams();
                layoutParams3.removeRule(3);
                layoutParams3.addRule(12);
                layoutParams3.bottomMargin = is4.a.b(getContext(), 96);
                this.f168841g.setLayoutParams(layoutParams3);
            } else {
                this.f168840f.setFillViewport(false);
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f168841g.getLayoutParams();
                layoutParams4.removeRule(12);
                layoutParams4.addRule(3, R.id.be_);
                layoutParams4.topMargin = is4.a.b(getContext(), 48);
                layoutParams4.bottomMargin = is4.a.b(getContext(), 64);
                this.f168841g.setLayoutParams(layoutParams4);
            }
        }
        if (vector.size() == 0) {
            this.f168843i.setVisibility(8);
            this.f168844m.setVisibility(8);
            return;
        }
        this.f168843i.setVisibility(0);
        this.f168844m.setVisibility(0);
        Iterator it = vector.iterator();
        while (it.hasNext()) {
            com.tencent.mm.wallet_core.model.o1 o1Var = (com.tencent.mm.wallet_core.model.o1) it.next();
            if (o1Var.f200604d <= 0) {
                View viewInflate = View.inflate(this, R.layout.d5v, null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.beb);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.f40284be3);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.cs5);
                textView.setText(o1Var.f200601a);
                textView2.setText(o1Var.f200602b);
                textView3.setTag(o1Var);
                textView3.setOnClickListener(new z(this));
                this.f168843i.addView(viewInflate);
            }
        }
        if (this.f168843i.getChildCount() == 0) {
            this.f168844m.setVisibility(8);
        } else {
            this.f168844m.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d6d;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.f35335f));
        TextView textView = (TextView) findViewById(R.id.f40285be4);
        this.f168839e = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.f168841g = (Button) findViewById(R.id.f41795he0);
        this.f168842h = (Button) findViewById(R.id.f40655cs0);
        this.f168843i = (LinearLayout) findViewById(R.id.f41798he3);
        this.f168844m = (TextView) findViewById(R.id.f41799he4);
        this.f168841g.setOnClickListener(new q(this));
        this.f168842h.setOnClickListener(new t(this));
        this.f168840f = (ScrollView) findViewById(R.id.bee);
        setBackBtn(new u(this));
        L6();
        this.f168845n = (ImageView) findViewById(R.id.be9);
        this.f168846o = (ImageView) findViewById(R.id.bea);
        this.f168847p = (TextView) findViewById(R.id.be6);
        this.f168848q = (TextView) findViewById(R.id.be7);
        this.f168847p.post(new v(this));
        this.f168848q.post(new w(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (1 == i16 && i17 == -1) {
            boolean zA = ((cq2.a) ((fq2.a) rg0.j1.s(fq2.a.class))).a();
            i14.v vVarA = i14.u.a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletDigitalCertUI", "getSecurityInfo isOpenTouchPay: %b", Boolean.valueOf(zA));
            doSceneProgress(new xe4.q(false, zA, vVarA.f266270a, vVarA.f266271b), false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(1654);
        addSceneEndListener(1568);
        addSceneEndListener(1669);
        initView();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 1);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1654);
        removeSceneEndListener(1568);
        removeSceneEndListener(1669);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof xe4.q) {
            L6();
        } else if (n1Var instanceof com.tencent.mm.wallet_core.model.r0) {
            if (i17 == 0) {
                WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
                wCPaySaftyClickReportStruct.f59182d = 2L;
                wCPaySaftyClickReportStruct.f59183e = 2L;
                wCPaySaftyClickReportStruct.k();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 11);
                com.tencent.mm.wallet_core.model.p1.c().a(((com.tencent.mm.wallet_core.model.r0) n1Var).f200629d);
                Toast toastMakeText = co.a.makeText(getContext(), "", 0);
                View viewInflate = View.inflate(getContext(), R.layout.f44481rq, null);
                ((WeImageView) viewInflate.findViewById(R.id.f43532oe2)).setImageResource(R.raw.icons_filled_done);
                ((TextView) viewInflate.findViewById(R.id.f43533oe3)).setText(getString(R.string.ktr));
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.setView(viewInflate);
                toastMakeText.show();
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 12);
            }
            L6();
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(b0.class);
    }
}
