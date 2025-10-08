package com.tencent.mm.plugin.collect.reward.ui;

import android.os.Bundle;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.MMGridView;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import nt0.w1;
import rg0.j1;
import wq4.fl4;

/* loaded from: classes10.dex */
public class QrRewardSetMoneyUI extends QrRewardBaseUI {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f90852y = 0;

    /* renamed from: e, reason: collision with root package name */
    public MMGridView f90853e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f90854f;

    /* renamed from: g, reason: collision with root package name */
    public Button f90855g;

    /* renamed from: h, reason: collision with root package name */
    public MMEditText f90856h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f90857i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f90858m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f90859n;

    /* renamed from: o, reason: collision with root package name */
    public WcPayBannerView f90860o;

    /* renamed from: p, reason: collision with root package name */
    public SparseArray f90861p;

    /* renamed from: q, reason: collision with root package name */
    public List f90862q;

    /* renamed from: r, reason: collision with root package name */
    public List f90863r;

    /* renamed from: s, reason: collision with root package name */
    public String f90864s;

    /* renamed from: t, reason: collision with root package name */
    public int f90865t;

    /* renamed from: v, reason: collision with root package name */
    public fl4 f90867v;

    /* renamed from: u, reason: collision with root package name */
    public boolean f90866u = false;

    /* renamed from: w, reason: collision with root package name */
    public final Runnable f90868w = new o0(this);

    /* renamed from: x, reason: collision with root package name */
    public final TextWatcher f90869x = new p0(this);

    public static boolean L6(QrRewardSetMoneyUI qrRewardSetMoneyUI) {
        boolean z16 = false;
        boolean z17 = false;
        for (int i16 = 0; i16 < qrRewardSetMoneyUI.f90861p.size(); i16++) {
            WalletFormView walletFormView = (WalletFormView) qrRewardSetMoneyUI.f90861p.get(i16);
            int iRound = (int) Math.round(x8.F(walletFormView.getText(), 0.0d) * 100.0d);
            ((ArrayList) qrRewardSetMoneyUI.f90863r).set(i16, Integer.valueOf(iRound));
            if (iRound > qrRewardSetMoneyUI.f90865t) {
                walletFormView.setContentTextColorRes(R.color.f35370a9);
                z16 = true;
            } else {
                if (iRound <= 0) {
                    z17 = true;
                }
                walletFormView.setContentTextColorRes(R.color.a0c);
            }
        }
        if (z16) {
            if (!qrRewardSetMoneyUI.f90858m.isShown()) {
                qrRewardSetMoneyUI.f90858m.startAnimation(AnimationUtils.loadAnimation(qrRewardSetMoneyUI, R.anim.f34661c8));
                qrRewardSetMoneyUI.f90858m.setVisibility(0);
            }
            qrRewardSetMoneyUI.f90855g.setEnabled(false);
        } else if (z17) {
            qrRewardSetMoneyUI.f90855g.setEnabled(false);
        } else {
            if (qrRewardSetMoneyUI.f90858m.isShown()) {
                qrRewardSetMoneyUI.f90858m.startAnimation(AnimationUtils.loadAnimation(qrRewardSetMoneyUI, R.anim.f34681cs));
                qrRewardSetMoneyUI.f90858m.setVisibility(8);
            }
            qrRewardSetMoneyUI.f90855g.setEnabled(true);
        }
        return z16;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f90853e = (MMGridView) findViewById(R.id.lgr);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f90860o = wcPayBannerView;
        wcPayBannerView.a();
        this.f90860o.setBannerData(this.f90867v);
        this.f90855g = (Button) findViewById(R.id.lgq);
        this.f90858m = (TextView) findViewById(R.id.lgn);
        this.f90857i = (ImageView) findViewById(R.id.lgo);
        this.f90856h = (MMEditText) findViewById(R.id.lgs);
        this.f90854f = (TextView) findViewById(R.id.lgt);
        this.f90859n = (TextView) findViewById(R.id.lgp);
        String strM = w1.m();
        if (x8.K0(strM)) {
            strM = w1.c();
        }
        TextView textView = this.f90854f;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strM));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(this.f90857i, w1.s(), 0.06f);
        this.f90853e.setAdapter((ListAdapter) new q0(this, null));
        if (!x8.K0(this.f90864s)) {
            MMEditText mMEditText = this.f90856h;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str = this.f90864s;
            float textSize = this.f90856h.getTextSize();
            ((w90.e) xVar2).getClass();
            mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str, textSize));
        }
        this.f90858m.setText(getString(R.string.hpe, "" + Math.round(this.f90865t / 100.0f)));
        if (this.f90866u) {
            this.f90855g.setText(R.string.how);
            this.f90859n.setVisibility(8);
        }
        this.f90855g.setOnClickListener(new l0(this));
    }

    @Override // com.tencent.mm.plugin.collect.reward.ui.QrRewardBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.hph);
        addSceneEndListener(1562);
        List listO1 = x8.O1((String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_AMT_LIST_STRING_SYNC, ""), ",");
        this.f90862q = new ArrayList();
        if (listO1.isEmpty()) {
            m2.j("MicroMsg.QrRewardSetMoneyUI", "use client hardcode amt list", null);
            this.f90862q = Arrays.asList(gp1.d.f255138a);
        } else {
            Iterator it = listO1.iterator();
            while (it.hasNext()) {
                this.f90862q.add(Integer.valueOf(x8.O((String) it.next(), 0)));
            }
        }
        this.f90863r = new ArrayList(this.f90862q);
        this.f90865t = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_MAX_AMT_INT_SYNC, 20000)).intValue();
        this.f90866u = getIntent().getBooleanExtra("key_first_flag", false);
        this.f90864s = getIntent().getStringExtra("key_desc_word");
        String stringExtra = getIntent().getStringExtra("key_notice_item");
        if (!x8.K0(stringExtra)) {
            try {
                fl4 fl4Var = new fl4();
                fl4Var.parseFrom(Base64.decode(stringExtra, 2));
                this.f90867v = fl4Var;
            } catch (IOException e16) {
                m2.n("MicroMsg.QrRewardSetMoneyUI", e16, "", new Object[0]);
            }
        }
        this.f90861p = new SparseArray();
        for (int i16 = 0; i16 < this.f90863r.size(); i16++) {
            WalletFormView walletFormView = (WalletFormView) LayoutInflater.from(getContext()).inflate(R.layout.cbp, (ViewGroup) null);
            walletFormView.b(this.f90869x);
            int iIntValue = ((Integer) this.f90863r.get(i16)).intValue();
            int i17 = iIntValue / 100;
            double d16 = iIntValue / 100.0d;
            if (d16 > i17) {
                walletFormView.setText(String.format("%.2f", Double.valueOf(d16)));
            } else {
                walletFormView.setText(String.format("%d", Integer.valueOf(i17)));
            }
            setEditFocusListener(walletFormView, 2, false);
            this.f90861p.put(i16, walletFormView);
        }
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1562);
        x3.l(this.f90868w);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof fp1.i)) {
            return false;
        }
        fp1.i iVar = (fp1.i) n1Var;
        iVar.N(new n0(this, iVar));
        iVar.M(new m0(this, iVar));
        if (!iVar.f232563h) {
            return false;
        }
        m2.e("MicroMsg.QrRewardSetMoneyUI", "net error: %s", iVar);
        return false;
    }
}
