package com.tencent.mm.plugin.remittance.bankcard.ui;

import al3.b;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.google.android.gms.common.util.GmsVersion;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.ui.RemittanceRemarkInputHalfPage;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.model.b2;
import com.tencent.mm.wallet_core.model.c2;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.mm.wallet_core.ui.r1;
import is4.a;
import java.io.IOException;
import java.util.HashSet;
import mq4.p;
import mq4.z;
import rg0.j1;
import tw4.e1;
import vk3.c;
import vk3.l;
import vk3.m;
import w90.e;
import wq4.bu6;
import wq4.cu6;
import wq4.n6;
import x90.x;
import xk3.a1;
import xk3.b1;
import xk3.c1;
import xk3.t0;
import xk3.u0;
import xk3.v0;
import xk3.x0;
import xk3.y0;

/* loaded from: classes10.dex */
public class BankRemitMoneyInputUI extends BankRemitBaseUI {
    public static final /* synthetic */ int S = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public int F;
    public int G;
    public d7 I;

    /* renamed from: J, reason: collision with root package name */
    public long f147206J;
    public String K;
    public String L;
    public int N;
    public int P;
    public RemittanceRemarkInputHalfPage Q;
    public bu6 R;

    /* renamed from: g, reason: collision with root package name */
    public CdnImageView f147208g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f147209h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f147210i;

    /* renamed from: m, reason: collision with root package name */
    public ScrollView f147211m;

    /* renamed from: n, reason: collision with root package name */
    public WalletFormView f147212n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f147213o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f147214p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f147215q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f147216r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f147217s;

    /* renamed from: t, reason: collision with root package name */
    public Button f147218t;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f147219u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f147220v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f147221w;

    /* renamed from: x, reason: collision with root package name */
    public CdnImageView f147222x;

    /* renamed from: y, reason: collision with root package name */
    public CdnImageView f147223y;

    /* renamed from: z, reason: collision with root package name */
    public BankcardElemParcel f147224z;

    /* renamed from: f, reason: collision with root package name */
    public final int f147207f = a.b(a3.f181960a, 270);
    public String H = "";
    public int M = 0;

    public static void M6(BankRemitMoneyInputUI bankRemitMoneyInputUI, String str, String str2, String str3, String str4) {
        bankRemitMoneyInputUI.getClass();
        m2.j("MicroMsg.BankRemitMoneyInputUI", "do start pay", null);
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str;
        payInfo.f181649e = 49;
        payInfo.f181651g = b.f4143a;
        Bundle bundle = new Bundle();
        payInfo.f181662u = bundle;
        if (bankRemitMoneyInputUI.mKindaEnable) {
            bundle.putString("key_transfer_bill_id", bankRemitMoneyInputUI.K);
            bundle.putString("extinfo_key_2", str2);
            bundle.putString("extinfo_key_3", str3);
            bundle.putString("extinfo_key_4", str4);
            ((p) n0.c(p.class)).startSNSPay(bankRemitMoneyInputUI, payInfo);
            return;
        }
        bundle.putString("extinfo_key_1", bankRemitMoneyInputUI.getString(R.string.aev, str3, str4) + str2);
        z.e(bankRemitMoneyInputUI, payInfo, 1);
    }

    public static void P6(BankRemitMoneyInputUI bankRemitMoneyInputUI) {
        int iRound = (int) Math.round(x8.F(bankRemitMoneyInputUI.f147212n.getText(), 0.0d) * 100.0d);
        m2.j("MicroMsg.BankRemitMoneyInputUI", "do request order, money: %s, fee: %s, desc: %s, input: %s, timeScene: %s", Integer.valueOf(iRound), Long.valueOf(bankRemitMoneyInputUI.f147206J), bankRemitMoneyInputUI.H, Integer.valueOf(bankRemitMoneyInputUI.G), Integer.valueOf(bankRemitMoneyInputUI.F));
        String str = bankRemitMoneyInputUI.B;
        String str2 = bankRemitMoneyInputUI.C;
        String str3 = bankRemitMoneyInputUI.E;
        int i16 = bankRemitMoneyInputUI.F;
        String str4 = bankRemitMoneyInputUI.H;
        int i17 = (int) bankRemitMoneyInputUI.f147206J;
        int i18 = bankRemitMoneyInputUI.G;
        String str5 = bankRemitMoneyInputUI.D;
        String str6 = bankRemitMoneyInputUI.L;
        m mVar = new m(str, str2, str3, i16, iRound, str4, i17, i18, str5, str6 == null ? "" : str6, new g(("" + bankRemitMoneyInputUI.K).getBytes()), bankRemitMoneyInputUI.M);
        mVar.N(bankRemitMoneyInputUI);
        if (!bankRemitMoneyInputUI.mKindaEnable) {
            bankRemitMoneyInputUI.doSceneProgress(mVar);
        } else {
            bankRemitMoneyInputUI.showLoading();
            bankRemitMoneyInputUI.doSceneProgress(mVar, false);
        }
    }

    public static boolean R6(BankRemitMoneyInputUI bankRemitMoneyInputUI, m mVar) {
        bankRemitMoneyInputUI.getClass();
        n6 n6Var = mVar.f383968s.f399030n;
        if (n6Var == null || n6Var.f405408d != 1) {
            return false;
        }
        m2.j("MicroMsg.BankRemitMoneyInputUI", "show alert item", null);
        e1.B(bankRemitMoneyInputUI, n6Var.f405409e, "", n6Var.f405411g, n6Var.f405410f, false, new b1(bankRemitMoneyInputUI, n6Var, mVar), new c1(bankRemitMoneyInputUI));
        return true;
    }

    public final void T6() {
        if (x8.F(this.f147212n.getText(), 0.0d) > 0.0d && !x8.K0(this.B) && !x8.K0(this.C) && !x8.K0(this.E) && !x8.K0(this.D)) {
            this.f147218t.setEnabled(true);
        } else {
            m2.j("MicroMsg.BankRemitMoneyInputUI", "disable btn: money: %s, seqNo: %s, tail: %s, bankType: %s, encrypt: %s", this.f147212n.getText(), Boolean.valueOf(x8.K0(this.B)), Boolean.valueOf(x8.K0(this.C)), Boolean.valueOf(x8.K0(this.E)), Boolean.valueOf(x8.K0(this.D)));
            this.f147218t.setEnabled(false);
        }
    }

    public final void U6() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (x8.K0(this.H)) {
            spannableStringBuilder.append((CharSequence) getString(R.string.aeq));
            spannableStringBuilder.setSpan(this.I, 0, spannableStringBuilder.length(), 18);
        } else {
            x xVar = (x) n0.c(x.class);
            AppCompatActivity context = getContext();
            String str = this.H;
            ((e) xVar).getClass();
            spannableStringBuilder.append((CharSequence) a0.i(context, str));
            spannableStringBuilder.append((CharSequence) (" " + getString(R.string.aep)));
            spannableStringBuilder.setSpan(this.I, this.H.length(), spannableStringBuilder.length(), 34);
        }
        this.f147217s.setText(spannableStringBuilder);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44285jt;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        cu6 cu6Var;
        this.f147211m = (ScrollView) findViewById(R.id.root_view);
        this.f147208g = (CdnImageView) findViewById(R.id.aya);
        this.f147209h = (TextView) findViewById(R.id.ayc);
        this.f147210i = (TextView) findViewById(R.id.ayh);
        this.f147212n = (WalletFormView) findViewById(R.id.ayb);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ayd);
        this.f147213o = linearLayout;
        this.f147214p = (TextView) linearLayout.findViewById(R.id.aye);
        this.f147215q = (TextView) this.f147213o.findViewById(R.id.ayf);
        this.f147216r = (TextView) this.f147213o.findViewById(R.id.ayj);
        this.f147217s = (TextView) this.f147213o.findViewById(R.id.ayi);
        this.f147218t = (Button) findViewById(R.id.ayg);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.lwf);
        this.f147219u = viewGroup;
        this.f147220v = (ViewGroup) viewGroup.findViewById(R.id.lx9);
        this.f147221w = (TextView) this.f147219u.findViewById(R.id.lxb);
        this.f147222x = (CdnImageView) this.f147219u.findViewById(R.id.lx_);
        this.f147223y = (CdnImageView) this.f147219u.findViewById(R.id.lxa);
        this.f147214p.setText(getString(R.string.ae9, this.f147224z.f147157p));
        this.f147208g.setUrl(this.f147224z.f147150f);
        this.f147209h.setText(getString(R.string.aev, this.f147224z.f147149e, this.C));
        this.f147210i.setText(this.A);
        this.f147212n.setTitleText(c2.b());
        setEditFocusListener(this.f147212n, 2, false);
        this.f147212n.setmContentAbnormalMoneyCheck(true);
        this.f147212n.b(new v0(this));
        this.f147217s.setClickable(true);
        this.f147217s.setOnTouchListener(new w0(this));
        this.I = new d7(2, new a1(this, getIntent().getIntExtra("key_reason_len", 10)));
        U6();
        this.f147218t.setOnClickListener(new xk3.w0(this));
        T6();
        bu6 bu6Var = this.R;
        if (bu6Var == null || bu6Var.f395923d != 1 || (cu6Var = bu6Var.f395924e) == null || x8.K0(cu6Var.f396781d)) {
            m2.j("MicroMsg.BankRemitMoneyInputUI", "  do not show WarningView", null);
            this.f147219u.setVisibility(8);
        } else {
            bu6 bu6Var2 = this.R;
            cu6 cu6Var2 = bu6Var2.f395924e;
            this.f147219u.setVisibility(0);
            m2.j("MicroMsg.BankRemitMoneyInputUI", "warning textInfo.wording:%s", cu6Var2.f396781d);
            this.f147221w.setText(cu6Var2.f396781d);
            if (!oj.C() || x8.K0(bu6Var2.f395926g)) {
                this.f147221w.setTextColor(r1.n0(bu6Var2.f395925f));
            } else {
                this.f147221w.setTextColor(r1.n0(bu6Var2.f395926g));
            }
            int iD = j.d(this, 20.0f);
            int iD2 = j.d(this, 8.0f);
            int iD3 = j.d(this, 16.0f);
            if (!oj.C() || x8.K0(bu6Var2.f395928i)) {
                this.f147222x.b(bu6Var2.f395927h, iD, iD, -1);
            } else {
                this.f147222x.b(bu6Var2.f395928i, iD, iD, -1);
            }
            if (oj.C() && !x8.K0(bu6Var2.f395930n)) {
                this.f147223y.b(bu6Var2.f395930n, iD2, iD3, -1);
            } else if (oj.C() || x8.K0(bu6Var2.f395929m)) {
                this.f147223y.setVisibility(8);
            } else {
                this.f147223y.b(bu6Var2.f395929m, iD2, iD3, -1);
            }
            this.f147219u.postDelayed(new t0(this), 10L);
            g0.INSTANCE.c(28871, 3, 1);
            this.f147220v.setClickable(true);
            this.f147220v.setOnClickListener(new u0(this, cu6Var2));
        }
        setTenpayKBStateListener(new x0(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        l lVar;
        if (i16 != 1) {
            if (i16 != 2) {
                super.onActivityResult(i16, i17, intent);
                return;
            }
            Intent intent2 = new Intent();
            intent2.addFlags(67108864);
            oq4.l.j(getContext(), "offline", ".ui.WalletOfflineCoinPurseUI", intent2, null);
            return;
        }
        if (i17 == -1) {
            m2.j("MicroMsg.BankRemitMoneyInputUI", "goto detail", null);
            Intent intent3 = new Intent(getContext(), (Class<?>) BankRemitDetailUI.class);
            intent3.putExtra("key_transfer_bill_id", this.K);
            intent3.putExtra("key_enter_scene", 0);
            startActivityForResult(intent3, 2);
            String stringExtra = intent != null ? intent.getStringExtra("key_trans_id") : "";
            m2.j("MicroMsg.BankRemitMoneyInputUI", "do business callback: %s, %s", this.K, stringExtra);
            doSceneProgress(new c(this.K, stringExtra), false);
            this.M = 1;
            lVar = new l(this.K, this.L, 1);
        } else if (b2.b(intent)) {
            finish();
            return;
        } else {
            if (b2.c(intent)) {
                return;
            }
            m2.j("MicroMsg.BankRemitMoneyInputUI", "pay failed: %d", Integer.valueOf(i17));
            this.M = intent.getIntExtra("key_pay_reslut_type", 0);
            lVar = new l(this.K, this.L, this.M);
            m2.j("MicroMsg.BankRemitMoneyInputUI", "onActivityResult() requestCode == REQ_PAY resultCode != RESULT_OK  mUnpayType:%s", Integer.valueOf(this.M));
        }
        doSceneProgress(lVar, false);
    }

    @Override // com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        hideActionbarLine();
        addSceneEndListener(1380);
        addSceneEndListener(2739);
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_BANK_REMIT_MIN_POUNDAGE_INT_SYNC, 10)).intValue();
        this.N = iIntValue >= 0 ? iIntValue : 10;
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_WALLET_BANK_REMIT_MAX_TRANSFER_AMOUNT_INT_SYNC;
        int i16 = GmsVersion.VERSION_LONGHORN;
        int iIntValue2 = ((Integer) r2VarD.m(y2Var, Integer.valueOf(GmsVersion.VERSION_LONGHORN))).intValue();
        if (iIntValue2 > 0) {
            i16 = iIntValue2;
        }
        this.P = i16;
        m2.j("MicroMsg.BankRemitMoneyInputUI", "minFee: %s, maxAmount: %s", Integer.valueOf(this.N), Integer.valueOf(this.P));
        this.L = getIntent().getStringExtra("key_unique_id");
        this.f147224z = (BankcardElemParcel) getIntent().getParcelableExtra("key_bank_card_elem_parcel");
        this.A = getIntent().getStringExtra("key_payee_name");
        this.B = getIntent().getStringExtra("key_bank_card_seqno");
        this.C = getIntent().getStringExtra("key_bank_card_tailno");
        this.D = getIntent().getStringExtra("key_encrypt_data");
        this.F = getIntent().getIntExtra("key_enter_time_scene", 0);
        this.G = getIntent().getIntExtra("key_input_type", 0);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_notice_item");
        if (byteArrayExtra != null) {
            bu6 bu6Var = new bu6();
            try {
                bu6Var.parseFrom(byteArrayExtra);
                this.R = bu6Var;
            } catch (IOException e16) {
                m2.n("MicroMsg.BankRemitMoneyInputUI", e16, "", new Object[0]);
            }
        }
        if (this.f147224z == null) {
            m2.s("MicroMsg.BankRemitMoneyInputUI", "bankcard elem is null", null);
            this.f147224z = new BankcardElemParcel();
        }
        this.E = this.f147224z.f147148d;
        initView();
        setMMTitle(R.string.f46687af0);
        com.tencent.mm.wallet_core.b.a().getClass();
        this.mKindaEnable = true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1380);
        removeSceneEndListener(2739);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof m)) {
            return false;
        }
        m mVar = (m) n1Var;
        mVar.R(new y0(this, mVar));
        if (mVar.f200675m) {
            m2.e("MicroMsg.BankRemitMoneyInputUI", "request order error: %s, %s", Integer.valueOf(mVar.f383968s.f399023d), mVar.f383968s.f399024e);
            R6(this, mVar);
            if (this.mKindaEnable) {
                hideLoading();
            }
        }
        if (!mVar.f200674i) {
            return false;
        }
        m2.e("MicroMsg.BankRemitMoneyInputUI", "net error: %s", mVar);
        if (!this.mKindaEnable) {
            return false;
        }
        hideLoading();
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean shouldEnsureSoterConnection() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(xk3.e1.class);
    }
}
