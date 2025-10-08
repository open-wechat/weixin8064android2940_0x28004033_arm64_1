package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanBankCardResultEvent;
import com.tencent.mm.autogen.events.WalletEntryChangeAccountEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.ui.WalletConfirmCardIDUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.ndk.Encrypt;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletForgotPwdUI extends WalletBaseUI implements z95.i0 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f168852u = 0;

    /* renamed from: g, reason: collision with root package name */
    public Bankcard f168855g;

    /* renamed from: h, reason: collision with root package name */
    public m0 f168856h;

    /* renamed from: i, reason: collision with root package name */
    public ListView f168857i;

    /* renamed from: m, reason: collision with root package name */
    public Button f168858m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f168859n;

    /* renamed from: o, reason: collision with root package name */
    public WalletFormView f168860o;

    /* renamed from: p, reason: collision with root package name */
    public WalletFormView f168861p;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f168864s;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f168865t;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f168853e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public List f168854f = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public boolean f168862q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f168863r = false;

    public WalletForgotPwdUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f168864s = new IListener<ScanBankCardResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet.pwd.ui.WalletForgotPwdUI.7
            {
                this.__eventId = 96068484;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws UnsupportedEncodingException {
                ScanBankCardResultEvent scanBankCardResultEvent = (ScanBankCardResultEvent) iEvent;
                if (!(scanBankCardResultEvent instanceof ScanBankCardResultEvent)) {
                    com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.WalletForgotPwdUI", "mismatched ScanBankCardResultEvent event", null);
                    return false;
                }
                Encrypt encrypt = new Encrypt();
                String randomKey = encrypt.getRandomKey();
                String strDesedeEncode = encrypt.desedeEncode(scanBankCardResultEvent.f52073g.f213947a, randomKey);
                Bitmap bitmap = scanBankCardResultEvent.f52073g.f213948b;
                int i16 = WalletForgotPwdUI.f168852u;
                WalletForgotPwdUI walletForgotPwdUI = WalletForgotPwdUI.this;
                walletForgotPwdUI.getClass();
                Bundle bundle = new Bundle();
                bundle.putString("key_bankcard_id", strDesedeEncode);
                bundle.putString("key_bankcard_des", randomKey);
                bundle.putParcelable("key_bankcard_cropimg", bitmap);
                bundle.putBoolean("key_is_reset_with_new_card", true);
                com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletForgotPwdUI);
                if (hVarG != null) {
                    hVarG.E(walletForgotPwdUI, WalletConfirmCardIDUI.class, bundle, 1);
                }
                return true;
            }
        };
        this.f168865t = new IListener<WalletEntryChangeAccountEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.wallet.pwd.ui.WalletForgotPwdUI.8
            {
                this.__eventId = 92672998;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public /* bridge */ /* synthetic */ boolean callback(IEvent iEvent) {
                return false;
            }
        };
    }

    public final boolean L6() {
        if (this.f168857i.getVisibility() == 0 || (this.f168861p.n() && this.f168860o.n())) {
            this.f168858m.setEnabled(true);
            this.f168858m.setClickable(true);
            return true;
        }
        this.f168858m.setEnabled(false);
        this.f168858m.setClickable(false);
        return false;
    }

    public final void M6() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_reset_with_new_card", getInput().getBoolean("key_is_reset_with_new_card", false));
        N6();
        if (this.f168855g == null && !this.f168862q) {
            doSceneProgress(new jf4.z(null, this.f168860o.getText(), null));
            return;
        }
        if (this.f168862q) {
            rf4.v1 v1VarX0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0();
            if (!x8.K0(v1VarX0.field_find_passwd_url)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "hy: not support bind new bankcard. start to url", null);
                com.tencent.mm.wallet_core.ui.r1.Y(this, v1VarX0.field_find_passwd_url, false);
                return;
            }
            bundle.putBoolean("key_is_force_bind", true);
            bundle.putBoolean("key_is_reset_with_new_card", true);
            if (getProcess() != null) {
                getProcess().o(this, 0, bundle);
                return;
            }
            return;
        }
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
        bundle.putParcelable("key_bankcard", this.f168855g);
        ElementQuery elementQuery = new ElementQuery();
        Iterator it = this.f168854f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ElementQuery elementQuery2 = (ElementQuery) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "helios:::" + elementQuery2.f169627s, null);
            if (!x8.K0(elementQuery2.f169627s) && !x8.K0(this.f168855g.field_bankcardType) && elementQuery2.f169627s.trim().equals(this.f168855g.field_bankcardType.trim())) {
                elementQuery = elementQuery2;
                break;
            }
        }
        bundle.putParcelable("elemt_query", elementQuery);
        if (hVarG != null) {
            hVarG.o(this, 0, bundle);
        }
    }

    public final void N6() {
        getInput().remove("elemt_query");
        getInput().remove("key_bankcard");
        getInput().remove("bank_name");
        getInput().remove("key_card_id");
    }

    public final void O6() {
        ArrayList arrayListH = me4.f1.aa().da().h();
        this.f168853e = arrayListH;
        if (arrayListH == null || arrayListH.size() == 0 || this.f168863r) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "No bound bankcard process %s", Boolean.valueOf(this.f168863r));
            this.f168853e = new ArrayList();
            this.f168859n.setVisibility(0);
            this.f168857i.setVisibility(8);
            setMMTitle(R.string.klf);
            ((TextView) findViewById(R.id.pcc)).setText(getString(R.string.ktj));
            this.f168861p.setText(com.tencent.mm.wallet_core.ui.r1.h0(me4.f1.aa().da().q()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "domestic process!", null);
        if (com.tencent.mm.wallet_core.a.g(this) != null) {
            doSceneForceProgress(new jf4.z(3, null, null, null, null, -1, -1, 0));
        }
        this.f168859n.setVisibility(8);
        this.f168858m.setVisibility(8);
        View viewFindViewById = findViewById(R.id.jqw);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/pwd/ui/WalletForgotPwdUI", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/pwd/ui/WalletForgotPwdUI", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m0 m0Var = new m0(this, this);
        this.f168856h = m0Var;
        this.f168857i.setAdapter((ListAdapter) m0Var);
        m0 m0Var2 = this.f168856h;
        m0Var2.f169019e = this.f168853e;
        m0Var2.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean getCancelable() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d6l;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168857i = (ListView) findViewById(R.id.mpu);
        this.f168859n = (LinearLayout) findViewById(R.id.gcq);
        this.f168861p = (WalletFormView) findViewById(R.id.k3n);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.b9t);
        this.f168860o = walletFormView;
        z95.p.a(walletFormView);
        if (getInput().getBoolean("key_is_paymanager", false)) {
            z95.p.i(this, this.f168861p);
        } else {
            z95.p.h(this, this.f168861p);
        }
        this.f168861p.setOnInputValidChangeListener(this);
        this.f168860o.setOnInputValidChangeListener(this);
        Button button = (Button) findViewById(R.id.kao);
        this.f168858m = button;
        button.setOnClickListener(new e0(this));
        this.f168862q = false;
        this.f168853e = me4.f1.aa().da().h();
        O6();
        findViewById(R.id.jqw).setOnClickListener(new f0(this));
        L6();
        setEditFocusListener(this.f168860o, 0, false, false);
        this.f168860o.setOnInfoIvClickListener(new g0(this));
        this.f168860o.getInfoIv().setClickable(true);
        this.f168860o.getInfoIv().setImageResource(R.raw.wallet_scan_camera);
        this.f168860o.getInfoIv().setVisibility(0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        ArrayList arrayList = this.f168853e;
        if (arrayList != null && arrayList.size() != 0) {
            return false;
        }
        rf4.v1 v1VarX0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ka().x0();
        return (x8.K0(v1VarX0.field_find_passwd_url) && x8.K0(v1VarX0.field_forget_passwd_url)) ? false : true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return !(this instanceof WalletForgotPwdBindNewUI);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i16, intent);
        if (i17 == -1 && 1 == i16) {
            this.f168860o.set3DesValStr(intent.getStringExtra("key_bankcard_id"));
            M6();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.kui);
        boolean z16 = getInput().getBoolean("key_is_force_bind", false);
        this.f168863r = z16;
        if (!z16) {
            doSceneProgress(new jf4.e0(null, 6));
            setContentViewVisibility(4);
        }
        initView();
        this.f168864s.alive();
        this.f168865t.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f168864s.dead();
        this.f168865t.dead();
        super.onDestroy();
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        setContentViewVisibility(isTransparent() ? 4 : 0);
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", " errCode: %s errMsg :  scene: ", Integer.valueOf(i17), str, n1Var);
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof jf4.z) {
                jf4.z zVar = (jf4.z) n1Var;
                Bundle bundle = new Bundle();
                if (x8.K0(zVar.f279764f)) {
                    this.f168854f = zVar.f279762d;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "scene case 1 mCardId is null", null);
                    return true;
                }
                ElementQuery elementQuery = zVar.f279763e;
                if (elementQuery == null) {
                    bundle.putString("bank_name", "");
                    bundle.putParcelable("elemt_query", new ElementQuery());
                    bundle.putString("key_card_id", this.f168860o.getText());
                    bundle.putBoolean("key_is_reset_with_new_card", true);
                    com.tencent.mm.wallet_core.a.d(this, bundle);
                } else {
                    if (elementQuery.c()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "scene case 2 mTargetElement is error", null);
                        tw4.e1.i(this, R.string.kfs, R.string.f46545yv);
                        return true;
                    }
                    Object[] objArr = new Object[1];
                    ArrayList arrayList = this.f168853e;
                    objArr[0] = Integer.valueOf(arrayList == null ? 0 : arrayList.size());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "scene case 3 bankcards size %d", objArr);
                    ArrayList arrayList2 = this.f168853e;
                    if (arrayList2 == null || arrayList2.size() == 0) {
                        N6();
                        bundle.putString("bank_name", zVar.f279763e.f169616e);
                        bundle.putParcelable("elemt_query", zVar.f279763e);
                        bundle.putString("key_card_id", this.f168860o.getText());
                        bundle.putBoolean("key_is_reset_with_new_card", true);
                        com.tencent.mm.wallet_core.a.d(this, bundle);
                        return true;
                    }
                }
            } else if (n1Var instanceof jf4.e0) {
                Object[] objArr2 = new Object[1];
                objArr2[0] = Boolean.valueOf(this.f168856h == null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "scene case queryBound adapter is null ? %s", objArr2);
                if (this.f168856h != null) {
                    ArrayList arrayListH = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma() != null ? ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().h() : null;
                    com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
                    if (hVarG != null) {
                        hVarG.f200444c.getInt("key_support_bankcard", 1);
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it = arrayListH.iterator();
                        while (it.hasNext()) {
                            Bankcard bankcard = (Bankcard) it.next();
                            int i18 = bankcard.field_bankcardTag;
                            if (i18 == 1) {
                                arrayList3.add(bankcard);
                            } else if (i18 == 2) {
                                arrayList4.add(bankcard);
                            }
                        }
                        if (arrayList3.size() > 0) {
                            this.f168853e = arrayList3;
                        } else {
                            this.f168853e = arrayList4;
                        }
                    }
                    Object[] objArr3 = new Object[1];
                    ArrayList arrayList5 = this.f168853e;
                    objArr3[0] = Integer.valueOf(arrayList5 == null ? 0 : arrayList5.size());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletForgotPwdUI", "scene case queryBound adapter update bankcardsize:  %d", objArr3);
                    this.f168856h.f169019e = this.f168853e;
                    new q3(Looper.getMainLooper()).post(new h0(this));
                }
            }
        }
        return false;
    }
}
