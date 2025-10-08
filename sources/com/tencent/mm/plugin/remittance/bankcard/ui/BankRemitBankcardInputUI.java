package com.tencent.mm.plugin.remittance.bankcard.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.nc;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.bankcard.model.EnterTimeParcel;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import dw4.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import tw4.e1;
import vk3.f;
import vk3.i;
import vk3.k;
import wk3.h;
import wq4.bu6;
import wq4.sc;
import xk3.a0;
import xk3.c0;
import xk3.d;
import xk3.d0;
import xk3.e;
import xk3.e0;
import xk3.g;
import xk3.g0;
import xk3.k0;
import xk3.l;
import xk3.l0;
import xk3.m0;
import xk3.n;
import xk3.o;
import xk3.u;
import xk3.v;
import xk3.w;
import xk3.x;
import xk3.y;
import z95.p;

/* loaded from: classes10.dex */
public class BankRemitBankcardInputUI extends BankRemitBaseUI {
    public static final /* synthetic */ int X = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public EnterTimeParcel F;
    public BankcardElemParcel G;
    public TransferRecordParcel H;
    public String Q;
    public bu6 R;
    public String V;
    public String W;

    /* renamed from: f */
    public WalletFormView f147172f;

    /* renamed from: g */
    public WalletFormView f147173g;

    /* renamed from: h */
    public WalletFormView f147174h;

    /* renamed from: i */
    public WalletFormView f147175i;

    /* renamed from: m */
    public CdnImageView f147176m;

    /* renamed from: n */
    public Button f147177n;

    /* renamed from: o */
    public i1 f147178o;

    /* renamed from: p */
    public WcPayBannerView f147179p;

    /* renamed from: q */
    public ListView f147180q;

    /* renamed from: r */
    public h f147181r;

    /* renamed from: s */
    public Filter.FilterListener f147182s;

    /* renamed from: t */
    public ArrayList f147183t;

    /* renamed from: u */
    public ArrayList f147184u;

    /* renamed from: w */
    public int f147186w;

    /* renamed from: x */
    public int f147187x;

    /* renamed from: y */
    public String f147188y;

    /* renamed from: z */
    public String f147189z;

    /* renamed from: v */
    public String f147185v = "";
    public Dialog E = null;
    public boolean I = true;

    /* renamed from: J */
    public boolean f147171J = false;
    public boolean K = false;
    public f L = null;
    public boolean M = false;
    public boolean N = false;
    public boolean P = true;
    public boolean S = false;
    public boolean T = false;
    public boolean U = false;

    public static void M6(BankRemitBankcardInputUI bankRemitBankcardInputUI) throws ClassNotFoundException {
        bankRemitBankcardInputUI.getClass();
        bankRemitBankcardInputUI.startActivityForResult(new Intent(bankRemitBankcardInputUI.getContext(), (Class<?>) BankRemitSelectBankUI.class), 2);
    }

    public static boolean N6(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        BankcardElemParcel bankcardElemParcel = bankRemitBankcardInputUI.G;
        if (bankcardElemParcel == null || x8.K0(bankcardElemParcel.f147155n)) {
            return false;
        }
        m2.j("MicroMsg.BankRemitBankcardInputUI", "show alert text: %s", bankRemitBankcardInputUI.G.f147155n);
        e1.F(bankRemitBankcardInputUI, bankRemitBankcardInputUI.G.f147155n, "", false, new w(bankRemitBankcardInputUI));
        return true;
    }

    public static boolean O6(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        int i16 = bankRemitBankcardInputUI.f147186w;
        if (i16 <= 0 || i16 >= bankRemitBankcardInputUI.f147172f.getInputLength()) {
            return true;
        }
        a.makeText(bankRemitBankcardInputUI, bankRemitBankcardInputUI.getString(R.string.aem, bankRemitBankcardInputUI.f147186w + ""), 1).show();
        return false;
    }

    public static void P6(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        bankRemitBankcardInputUI.getClass();
        Intent intent = new Intent(bankRemitBankcardInputUI.getContext(), (Class<?>) BankRemitMoneyInputUI.class);
        if (bankRemitBankcardInputUI.f147171J) {
            intent.putExtra("key_bank_card_seqno", bankRemitBankcardInputUI.H.f147164d);
            intent.putExtra("key_bank_card_tailno", bankRemitBankcardInputUI.H.f147165e);
            intent.putExtra("key_payee_name", bankRemitBankcardInputUI.H.f147169i);
            intent.putExtra("key_input_type", 1);
        } else {
            intent.putExtra("key_bank_card_seqno", bankRemitBankcardInputUI.A);
            intent.putExtra("key_bank_card_tailno", bankRemitBankcardInputUI.B);
            intent.putExtra("key_payee_name", bankRemitBankcardInputUI.C);
            if (x8.K0(bankRemitBankcardInputUI.Q)) {
                intent.putExtra("key_input_type", 0);
            } else {
                intent.putExtra("key_input_type", 3);
            }
        }
        String str = bankRemitBankcardInputUI.f147185v;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        intent.putExtra("key_unique_id", str);
        intent.putExtra("key_enter_time_scene", bankRemitBankcardInputUI.F.f147159d);
        intent.putExtra("key_encrypt_data", bankRemitBankcardInputUI.f147188y);
        intent.putExtra("key_bank_card_elem_parcel", bankRemitBankcardInputUI.G);
        intent.putExtra("key_reason_len", bankRemitBankcardInputUI.f147187x);
        bu6 bu6Var = bankRemitBankcardInputUI.R;
        if (bu6Var != null) {
            try {
                intent.putExtra("key_notice_item", bu6Var.toByteArray());
            } catch (IOException e16) {
                m2.n("MicroMsg.BankRemitBankcardInputUI", e16, "", new Object[0]);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(bankRemitBankcardInputUI, arrayList.toArray(), "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI", "gotoMoneyInputUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        bankRemitBankcardInputUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(bankRemitBankcardInputUI, "com/tencent/mm/plugin/remittance/bankcard/ui/BankRemitBankcardInputUI", "gotoMoneyInputUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Q6() {
        if (this.f147175i.getVisibility() == 0) {
            this.f147174h.setBackground(getResources().getDrawable(R.drawable.b_g));
        } else {
            this.f147174h.setBackground(getResources().getDrawable(R.drawable.ew));
        }
    }

    public final void R6(boolean z16) {
        m2.j("MicroMsg.BankRemitBankcardInputUI", "do fetch transfer record: %s", Boolean.valueOf(z16));
        if (z16) {
            doSceneProgress(new k(), true);
        } else {
            doSceneProgress(new k(), false);
        }
    }

    public final void S6(TransferRecordParcel transferRecordParcel, List list) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                TransferRecordParcel transferRecordParcel2 = (TransferRecordParcel) list.get(size);
                if (transferRecordParcel2.f147164d.equals(transferRecordParcel.f147164d)) {
                    transferRecordParcel2.f147170m = transferRecordParcel.f147170m;
                    return;
                }
            }
        }
    }

    public final void T6(String str, List list) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                TransferRecordParcel transferRecordParcel = (TransferRecordParcel) list.get(size);
                if (transferRecordParcel.f147164d.equals(str)) {
                    list.remove(transferRecordParcel);
                    return;
                }
            }
        }
    }

    public final void U6() {
        ArrayList arrayList;
        BankcardElemParcel bankcardElemParcel = this.G;
        if (bankcardElemParcel != null && !x8.K0(bankcardElemParcel.f147153i)) {
            this.F = null;
            return;
        }
        BankcardElemParcel bankcardElemParcel2 = this.G;
        if (bankcardElemParcel2 == null || (arrayList = bankcardElemParcel2.f147156o) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EnterTimeParcel enterTimeParcel = (EnterTimeParcel) it.next();
            if (enterTimeParcel.f147162g > 0) {
                this.F = enterTimeParcel;
                return;
            }
        }
    }

    public final void V6() {
        BankcardElemParcel bankcardElemParcel;
        if (x8.K0(this.f147172f.getText()) || this.f147172f.getText().trim().isEmpty() || x8.K0(this.f147173g.getText()) || !this.f147172f.n() || this.f147173g.getText().trim().isEmpty() || !this.f147173g.n() || x8.K0(this.f147174h.getText()) || this.f147175i.getVisibility() != 0 || x8.K0(this.f147175i.getText()) || (bankcardElemParcel = this.G) == null || !x8.K0(bankcardElemParcel.f147155n)) {
            this.f147177n.setEnabled(false);
        } else {
            this.f147177n.setEnabled(true);
        }
    }

    public final void W6() {
        BankcardElemParcel bankcardElemParcel = this.G;
        if (bankcardElemParcel != null) {
            this.f147174h.setText(bankcardElemParcel.f147149e);
            this.f147176m.setUrl(this.G.f147150f);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f147176m.getLayoutParams();
            layoutParams.setMargins(is4.a.b(getContext(), 15), 0, 0, 0);
            this.f147176m.setLayoutParams(layoutParams);
        }
    }

    public final void X6() {
        EnterTimeParcel enterTimeParcel = this.F;
        if (enterTimeParcel != null) {
            if (x8.K0(enterTimeParcel.f147163h)) {
                this.f147175i.setContentTextColorRes(R.color.a0c);
            } else {
                this.f147175i.setContentTextColor(y1.b(this.F.f147163h, true));
            }
            this.f147175i.setText(this.F.f147160e);
            this.f147175i.setVisibility(0);
            return;
        }
        BankcardElemParcel bankcardElemParcel = this.G;
        if (bankcardElemParcel == null || x8.K0(bankcardElemParcel.f147153i)) {
            this.f147175i.setVisibility(8);
            return;
        }
        this.f147175i.setText(this.G.f147153i);
        if (x8.K0(this.G.f147154m)) {
            this.f147175i.setContentTextColorRes(R.color.a0c);
        } else {
            this.f147175i.setContentTextColor(y1.b(this.G.f147154m, true));
        }
        this.f147175i.setVisibility(0);
    }

    public final void Y6() {
        TransferRecordParcel transferRecordParcel = this.H;
        if (transferRecordParcel != null) {
            this.f147172f.setText(transferRecordParcel.f147169i);
            this.f147171J = true;
            this.f147173g.setText(getString(R.string.adp, this.H.f147165e));
            this.f147174h.setText(this.H.f147167g);
            this.f147176m.setUrl(this.H.f147166f);
            this.f147173g.e();
            this.f147173g.setContentEnabled(false);
            this.K = true;
            this.f147174h.setClickable(false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        try {
            hideVKB();
        } catch (Exception e16) {
            m2.e("MicroMsg.BankRemitBankcardInputUI", "%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.jp;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        LinearLayout linearLayout;
        int iB = is4.a.b(getContext(), 16);
        int iB2 = is4.a.b(getContext(), 8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB);
        layoutParams.gravity = 17;
        layoutParams.rightMargin = iB2;
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.ax7);
        this.f147172f = walletFormView;
        walletFormView.getInfoIv().setLayoutParams(layoutParams);
        this.f147172f.getInfoIv().setScaleType(ImageView.ScaleType.FIT_CENTER);
        WalletIconImageView infoIv = this.f147172f.getInfoIv();
        int color = getResources().getColor(R.color.FG_2);
        infoIv.f181579u = R.raw.icons_filled_close2;
        infoIv.f181580v = color;
        this.f147172f.setIsSecretAnswer(true);
        this.f147172f.findViewById(R.id.pcg).setAccessibilityDelegate(new m0(this, null));
        this.f147172f.getContentEt().setInputType(131073);
        WalletFormView walletFormView2 = (WalletFormView) findViewById(R.id.ax6);
        this.f147173g = walletFormView2;
        walletFormView2.getInfoIv().setLayoutParams(layoutParams);
        this.f147173g.getInfoIv().setScaleType(ImageView.ScaleType.FIT_CENTER);
        WalletIconImageView infoIv2 = this.f147173g.getInfoIv();
        int color2 = getResources().getColor(R.color.FG_2);
        infoIv2.f181579u = R.raw.icons_filled_close2;
        infoIv2.f181580v = color2;
        ((TextView) this.f147173g.findViewById(R.id.pf5)).setAccessibilityDelegate(new l0(this, null));
        this.f147173g.getContentEt().setInputType(131073);
        WalletFormView walletFormView3 = (WalletFormView) findViewById(R.id.ax5);
        this.f147174h = walletFormView3;
        walletFormView3.getContentEt().setInputType(131073);
        this.f147176m = (CdnImageView) this.f147174h.findViewById(R.id.pci);
        WalletFormView walletFormView4 = (WalletFormView) findViewById(R.id.ax4);
        this.f147175i = walletFormView4;
        walletFormView4.getContentEt().setInputType(131073);
        this.f147177n = (Button) findViewById(R.id.ax8);
        this.f147172f.setFilterChar("\\x20\\t\\r\\n".toCharArray());
        this.f147172f.setOnFocusChangeListener(new v(this));
        EditText contentEt = this.f147172f.getContentEt();
        EditText contentEt2 = this.f147173g.getContentEt();
        if (!b.f216875a.g(true) && (linearLayout = (LinearLayout) findViewById(R.id.adk)) != null) {
            linearLayout.setClickable(true);
            linearLayout.setOnTouchListener(new x(this, contentEt));
        }
        this.f147172f.b(new y(this, contentEt, contentEt2));
        this.f147172f.setOnEditorActionListener(new a0(this));
        p.a(this.f147173g);
        setEditFocusListener(this.f147173g, 2, false, false, true);
        this.f147173g.b(new c0(this));
        if (!x8.K0(this.Q)) {
            this.f147173g.setText(this.Q);
        }
        this.f147174h.setOnClickListener(new d0(this));
        this.f147175i.setOnClickListener(new e0(this));
        this.f147177n.setOnClickListener(new g0(this));
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f147179p = wcPayBannerView;
        wcPayBannerView.a();
        this.f147172f.getInfoIv().setVisibility(0);
        this.f147172f.getInfoIv().setClickable(true);
        this.f147172f.getInfoIv().setEnabled(true);
        this.f147172f.getInfoIv().setIconContentDescription(getString(R.string.aew));
        this.f147172f.getInfoIv().setOnClickListener(new u(this));
        V6();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x004d  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r7, int r8, android.content.Intent r9) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        hideActionbarLine();
        this.Q = getIntent().getStringExtra("key_content");
        initView();
        addSceneEndListener(1348);
        addSceneEndListener(1542);
        addSceneEndListener(1378);
        addSceneEndListener(nc.CTRL_INDEX);
        addSceneEndListener(1280);
        this.D = (String) j1.u().d().m(y2.USERINFO_WALLET_BANK_REMIT_PAYLIST_STRING_SYNC, "");
        R6(false);
        m2.j("MicroMsg.BankRemitBankcardInputUI", "do operation", null);
        this.T = true;
        doSceneProgress(new i(), false);
        setMMTitle(R.string.af0);
        addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new xk3.i(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14673, 1);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1348);
        removeSceneEndListener(1542);
        removeSceneEndListener(1378);
        removeSceneEndListener(nc.CTRL_INDEX);
        removeSceneEndListener(1280);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f147172f.postDelayed(new xk3.p(this), 500L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) throws ClassNotFoundException {
        m2.j("MicroMsg.BankRemitBankcardInputUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (n1Var instanceof vk3.a) {
            vk3.a aVar = (vk3.a) n1Var;
            if (!aVar.f383933u.equals(this.H.f147164d)) {
                m2.j("MicroMsg.BankRemitBankcardInputUI", "outdated request: %s, %s", aVar.f383933u, this.A);
                return true;
            }
            aVar.R(new e(this, aVar));
            aVar.M(new d(this, aVar));
            if (aVar.f200674i) {
                m2.e("MicroMsg.BankRemitBankcardInputUI", "net error: %s", aVar);
            }
        } else if (n1Var instanceof f) {
            f fVar = (f) n1Var;
            if (fVar == this.L) {
                m2.j("MicroMsg.BankRemitBankcardInputUI", "reset pending scene", null);
                this.L = null;
            }
            if (!fVar.f383947u.equals(this.f147173g.getMD5Value())) {
                m2.j("MicroMsg.BankRemitBankcardInputUI", "outdated card request: %s, %s", fVar.f383947u, this.f147173g.getMD5Value());
                return true;
            }
            if (!fVar.f200674i && !fVar.f200675m) {
                sc scVar = fVar.f383945s.f406183f;
                if (scVar == null) {
                    m2.s("MicroMsg.BankRemitBankcardInputUI", "bank_elem is null", null);
                    M6(this);
                } else {
                    this.G = new BankcardElemParcel(scVar);
                    W6();
                    U6();
                    X6();
                    Q6();
                    V6();
                }
            }
            if (fVar.f200675m) {
                m2.e("MicroMsg.BankRemitBankcardInputUI", "bank info reponse error: %s, msg: %s", Integer.valueOf(fVar.f383945s.f406181d), fVar.f383945s.f406182e);
                M6(this);
            }
            if (fVar.f200674i) {
                m2.e("MicroMsg.BankRemitBankcardInputUI", "net error: %s", fVar);
            }
        } else if (n1Var instanceof k) {
            k kVar = (k) n1Var;
            this.N = true;
            kVar.R(new xk3.h(this, kVar));
            kVar.M(new g(this, kVar));
            if (kVar.f200674i) {
                m2.e("MicroMsg.BankRemitBankcardInputUI", "net error: %s", kVar);
                this.M = true;
            }
        } else if (n1Var instanceof vk3.d) {
            vk3.d dVar = (vk3.d) n1Var;
            dVar.R(new l(this, dVar));
            dVar.M(new xk3.k(this, dVar));
            if (dVar.f200674i) {
                m2.e("MicroMsg.BankRemitBankcardInputUI", "net error: %s", dVar);
            }
        } else if (n1Var instanceof i) {
            i iVar = (i) n1Var;
            iVar.R(new o(this, iVar));
            iVar.M(new n(this, iVar));
            if (iVar.f200674i) {
                m2.e("MicroMsg.BankRemitBankcardInputUI", "net error: %s", iVar);
                this.T = false;
                this.U = false;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(k0.class);
    }
}
