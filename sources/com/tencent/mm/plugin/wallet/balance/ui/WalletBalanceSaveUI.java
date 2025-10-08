package com.tencent.mm.plugin.wallet.balance.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

@tw4.a(2)
/* loaded from: classes10.dex */
public class WalletBalanceSaveUI extends WalletBaseUI implements v95.v {
    public static final /* synthetic */ int B = 0;
    public final HashMap A;

    /* renamed from: e */
    public double f167803e;

    /* renamed from: f */
    public ArrayList f167804f;

    /* renamed from: g */
    public Bankcard f167805g;

    /* renamed from: h */
    public String f167806h;

    /* renamed from: i */
    public WalletFormView f167807i;

    /* renamed from: m */
    public LinearLayout f167808m;

    /* renamed from: n */
    public ViewGroup f167809n;

    /* renamed from: o */
    public LinearLayout f167810o;

    /* renamed from: p */
    public TextView f167811p;

    /* renamed from: q */
    public TextView f167812q;

    /* renamed from: r */
    public WcPayBannerView f167813r;

    /* renamed from: s */
    public jf4.m0 f167814s;

    /* renamed from: t */
    public boolean f167815t;

    /* renamed from: u */
    public ye4.d f167816u;

    /* renamed from: v */
    public String f167817v;

    /* renamed from: w */
    public boolean f167818w;

    /* renamed from: x */
    public int f167819x;

    /* renamed from: y */
    public final Runnable f167820y;

    /* renamed from: z */
    public final Runnable f167821z;

    public WalletBalanceSaveUI() {
        is4.a.b(a3.f181960a, 270);
        this.f167815t = false;
        this.f167818w = false;
        this.f167819x = 0;
        this.f167820y = new b2(this);
        this.f167821z = new c2(this);
        this.A = new HashMap();
    }

    public void L6() {
        if (this.f167805g != null) {
            if (N6()) {
                double d16 = this.f167803e;
                Bankcard bankcard = this.f167805g;
                O6(d16, "CNY", bankcard.field_bindSerial, bankcard.field_bankcardType);
                return;
            } else {
                double d17 = this.f167803e;
                Bankcard bankcard2 = this.f167805g;
                doSceneProgress(new ie4.d(d17, "CNY", bankcard2.field_bindSerial, bankcard2.field_bankcardType));
                return;
            }
        }
        rf4.n nVarA = rf4.n.a();
        if (nVarA.b()) {
            tw4.e1.r(this, nVarA.f345073b, getString(R.string.yv));
        } else if (N6()) {
            O6(this.f167803e, "CNY", "", "");
        } else {
            doSceneProgress(new ie4.d(this.f167803e, "CNY", "", ""));
        }
    }

    public final void M6() {
        if (this.f167814s == null) {
            this.f167810o.setVisibility(8);
            return;
        }
        this.f167810o.setVisibility(0);
        this.f167811p.setText(this.f167814s.f279724a);
        this.f167812q.setText(this.f167814s.f279725b);
        this.f167810o.setOnClickListener(new v1(this));
    }

    public final boolean N6() {
        com.tencent.mm.wallet_core.b.a().getClass();
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        boolean zD = bVarA.d(iw1.d0.clicfg_open_kinda_wallet_balance_save, true);
        m2.j("MicroMsg.WalletBalanceSaveUI", "wallet balance save isOpenKinda isKindaEnable: %s\uff0cisKindaWalletBalanceSave: %s", Boolean.TRUE, Boolean.valueOf(zD));
        return zD;
    }

    public final void O6(double d16, String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putInt("payScene", 11);
        bundle.putString("totalFee", com.tencent.mm.wallet_core.ui.r1.j0("" + d16, "100", 0, RoundingMode.HALF_UP).toString());
        bundle.putString("feeType", str);
        bundle.putString("bankType", str3);
        bundle.putString("bindSerial", str2);
        bundle.putString("reportSessionId", this.f167817v);
        m2.j("MicroMsg.WalletBalanceSaveUI", "startWalletBalanceSaveUseCase totalFee\uff1a%s reportSessionId %s", com.tencent.mm.wallet_core.ui.r1.j0("" + d16, "100", 0, RoundingMode.HALF_UP).toString(), this.f167817v);
        this.f167818w = true;
        ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceSaveUseCase(this, bundle);
    }

    public final void P6() {
        if (x8.F(this.f167807i.getText(), 0.0d) <= 0.0d || !this.f167807i.n()) {
            this.mWcKeyboard.e(false);
        } else {
            this.mWcKeyboard.e(true);
        }
    }

    public final void Q6() throws Throwable {
        LinearLayout linearLayout = this.f167808m;
        if (linearLayout != null) {
            if (this.f167805g != null) {
                ImageView imageView = (ImageView) linearLayout.findViewById(R.id.ael);
                Bankcard bankcard = this.f167805g;
                rf4.k kVarC = uf4.b.c(this, bankcard.field_bankcardType, bankcard.L0());
                String str = kVarC != null ? kVarC.f345049a : "";
                imageView.setImageBitmap(null);
                if (this.f167805g.E0()) {
                    imageView.setBackgroundResource(R.drawable.ch9);
                } else {
                    s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
                    xf4.c1 c1Var = new xf4.c1(str);
                    ((r20.e) fVar).getClass();
                    Bitmap bitmapD = yy0.w0.d(c1Var);
                    ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new u1(this, imageView));
                    if (bitmapD != null) {
                        imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.x.N(bitmapD, getResources().getDimensionPixelOffset(R.dimen.ae9), getResources().getDimensionPixelOffset(R.dimen.ae9), true, false));
                    }
                }
                TextView textView = (TextView) this.f167808m.findViewById(R.id.acd);
                Bankcard bankcard2 = this.f167805g;
                textView.setText(getString(R.string.kfi, bankcard2.field_bankName, bankcard2.field_bankcardTail));
                if (x8.K0(this.f167805g.field_avail_save_wording)) {
                    m2.j("MicroMsg.WalletBalanceSaveUI", "hy: wording's missing. use default", null);
                    ((TextView) this.f167808m.findViewById(R.id.h0a)).setText("");
                } else {
                    ((TextView) this.f167808m.findViewById(R.id.h0a)).setText(this.f167805g.field_avail_save_wording);
                    ((TextView) this.f167808m.findViewById(R.id.h0a)).setVisibility(0);
                }
            } else {
                ((TextView) linearLayout.findViewById(R.id.acd)).setText(this.f167806h);
                ((TextView) this.f167808m.findViewById(R.id.h0a)).setText("");
                ((ImageView) this.f167808m.findViewById(R.id.ael)).setImageBitmap(null);
            }
            ((TextView) this.f167808m.findViewById(R.id.pf5)).setText(R.string.kfh);
        }
    }

    public final void fetchData() {
        rf4.x1 x1VarDa = me4.f1.aa().da();
        ArrayList arrayListJ = x1VarDa.j();
        this.f167804f = arrayListJ;
        Bankcard bankcardK = x1VarDa.k(arrayListJ, null, false, true);
        this.f167805g = bankcardK;
        if (bankcardK != null && x8.K0(bankcardK.field_forbidWord)) {
            this.f167805g = null;
            int i16 = 0;
            while (true) {
                if (i16 >= this.f167804f.size()) {
                    break;
                }
                if (this.f167804f.get(i16) != null && x8.K0(((Bankcard) this.f167804f.get(i16)).field_forbidWord)) {
                    this.f167805g = (Bankcard) this.f167804f.get(i16);
                    break;
                }
                i16++;
            }
        }
        Bankcard bankcard = this.f167805g;
        if (bankcard != null && !x8.K0(bankcard.field_forbidWord)) {
            this.f167805g = null;
        }
        ArrayList arrayList = this.f167804f;
        if (arrayList == null) {
            return;
        }
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            String str = ((Bankcard) arrayList.get(i17)).field_forbidWord;
        }
    }

    @Override // v95.v
    public void g4(float f16) {
        ViewGroup viewGroup = this.f167809n;
        if (viewGroup != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup.getLayoutParams();
            layoutParams.bottomMargin = (int) f16;
            this.f167809n.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5b;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.kfo);
        this.f167809n = (ViewGroup) findViewById(R.id.m9s);
        this.f167807i = (WalletFormView) findViewById(R.id.jq4);
        this.f167810o = (LinearLayout) findViewById(R.id.iw9);
        this.f167811p = (TextView) findViewById(R.id.iw_);
        this.f167812q = (TextView) findViewById(R.id.iw8);
        this.mWcKeyboard = new WcPayKeyboard(this);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f167813r = wcPayBannerView;
        wcPayBannerView.a();
        z95.p.g(this.f167807i);
        this.f167807i.getTitleTv().setText(com.tencent.mm.wallet_core.model.c2.b());
        this.mWcKeyboard.d(this, -1);
        setWPKeyboard(this.f167807i.getContentEt(), true, false);
        this.mWcKeyboard.setActionText(getString(R.string.kf8));
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((fe4.c) d05.z.f207384a.a(activity).a(fe4.c.class)).setValue("keyboard_title_key", getString(R.string.kf8));
        final WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "19";
        walletGetBulletinEvent.f181874d = new Runnable() { // from class: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceSaveUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f167822d.f167813r.setBannerData(walletGetBulletinEvent.f52297h.f213119e);
            }
        };
        walletGetBulletinEvent.e();
        this.f167807i.b(new d2(this));
        this.f167807i.getContentEt().setOnEditorActionListener(new h1(this, new e2(this)));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.acc);
        this.f167808m = linearLayout;
        if (linearLayout != null) {
            com.tencent.mm.wallet_core.ui.r1.d((TextView) linearLayout.findViewById(R.id.acd));
            this.f167808m.setOnClickListener(new i1(this));
        }
        setTenpayKBStateListener(new j1(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        this.mWcKeyboard.o();
        return this.mWcKeyboard.o();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        getWindow().setSoftInputMode(2);
        this.f167817v = UUID.randomUUID().toString();
        if (!nt0.w1.J()) {
            doSceneProgress(new jf4.h0(null, 3), false);
        }
        setActionbarColor(getResources().getColor(R.color.BW_BG_95));
        hideActionbarLine();
        fetchData();
        this.f167806h = getString(R.string.kfk);
        initView();
        String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(y2.USERINFO_BALANCE_LQT_OPERATION_STRING_SYNC, "");
        if (!x8.K0(str)) {
            try {
                this.f167814s = jf4.m0.a(new JSONObject(str));
                M6();
            } catch (JSONException e16) {
                m2.n("MicroMsg.WalletBalanceSaveUI", e16, "", new Object[0]);
            }
        }
        Q6();
        com.tencent.mm.wallet_core.model.n1.d(3, 0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        x3.l(this.f167820y);
        x3.l(this.f167821z);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        m2.j("MicroMsg.WalletBalanceSaveUI", "onDialogDismiss()", null);
        x3.i(this.f167820y, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard = this.mWcKeyboard;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, keyEvent)) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.mWcKeyboard.p()) {
            return;
        }
        this.f167819x = 3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f167815t) {
            doSceneProgress(new jf4.h0(null, 3), false);
        }
        if (this.f167819x == 3 && isHandleAutoShowNormalStWcKb() && !this.f167818w) {
            x3.i(this.f167821z, 300L);
        }
        this.f167819x = 2;
        P6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        String str2;
        ie4.d dVar;
        boolean zG;
        if (i16 != 0 || i17 != 0) {
            if (!(n1Var instanceof ie4.d)) {
                return false;
            }
            com.tencent.mm.wallet_core.model.a2.b(11, "", i17);
            x3.i(this.f167820y, 300L);
            return false;
        }
        if (!(n1Var instanceof ie4.d)) {
            if (!(n1Var instanceof jf4.h0)) {
                return false;
            }
            jf4.h0 h0Var = (jf4.h0) n1Var;
            if (!this.f167815t) {
                fetchData();
                Q6();
            }
            this.f167815t = false;
            this.f167814s = h0Var.D;
            M6();
            return false;
        }
        ie4.d dVar2 = (ie4.d) n1Var;
        if ("1".equals(dVar2.f269609e)) {
            m2.j("MicroMsg.WalletBalanceSaveUI", "need realname verify", null);
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".balance.ui.WalletBalanceSaveUI");
            bundle.putString("realname_verify_process_jump_plugin", "wallet");
            str2 = null;
            dVar = dVar2;
            zG = qf4.q.g(this, dVar2.f269610f, 0, dVar2.f269611g, dVar2.f269612h, bundle, isTransparent(), null, null, 0, 2);
        } else {
            str2 = null;
            dVar = dVar2;
            if ("2".equals(dVar.f269609e)) {
                m2.j("MicroMsg.WalletBalanceSaveUI", "need upload credit", null);
                qf4.q.h(this, dVar.f269610f, dVar.f269613i, dVar.f269611g, dVar.f269612h, isTransparent(), null);
                zG = true;
            } else {
                m2.j("MicroMsg.WalletBalanceSaveUI", "realnameGuideFlag =  " + dVar.f269609e, null);
                zG = false;
            }
        }
        if (zG) {
            return false;
        }
        String str3 = dVar.f269608d;
        com.tencent.mm.wallet_core.model.a2.b(11, str3, i17);
        Bankcard bankcard = this.f167805g;
        String str4 = bankcard == null ? "" : bankcard.field_bindSerial;
        if (x8.K0(str3)) {
            return false;
        }
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str3;
        payInfo.f181656o = "";
        payInfo.f181657p = str2;
        payInfo.f181649e = 11;
        payInfo.f181661t = str2;
        payInfo.f181651g = 0;
        mq4.z.f(this, true, str4, payInfo, null, new Intent(), 1);
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.c.class);
    }
}
