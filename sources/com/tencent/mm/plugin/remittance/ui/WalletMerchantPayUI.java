package com.tencent.mm.plugin.remittance.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ja4;

/* loaded from: classes10.dex */
public class WalletMerchantPayUI extends WalletBaseUI implements v95.v {
    public static final /* synthetic */ int Y = 0;
    public int B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public TextView H;
    public LinearLayout I;

    /* renamed from: J, reason: collision with root package name */
    public RelativeLayout f148283J;
    public RelativeLayout K;
    public RelativeLayout L;
    public TextView M;
    public int N;
    public long P;
    public String Q;
    public View R;
    public TextView S;
    public TextView T;
    public TextView U;
    public Button V;

    /* renamed from: e, reason: collision with root package name */
    public int f148284e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f148285f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f148286g;

    /* renamed from: h, reason: collision with root package name */
    public CdnImageView f148287h;

    /* renamed from: i, reason: collision with root package name */
    public WalletFormView f148288i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f148289m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f148290n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f148291o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f148292p;

    /* renamed from: q, reason: collision with root package name */
    public RemittanceRemarkInputHalfPage f148293q;

    /* renamed from: r, reason: collision with root package name */
    public EditText f148294r;

    /* renamed from: t, reason: collision with root package name */
    public String f148296t;

    /* renamed from: u, reason: collision with root package name */
    public ScrollView f148297u;

    /* renamed from: v, reason: collision with root package name */
    public WcPayKeyboard f148298v;

    /* renamed from: w, reason: collision with root package name */
    public String f148299w;

    /* renamed from: y, reason: collision with root package name */
    public double f148301y;

    /* renamed from: z, reason: collision with root package name */
    public String f148302z;

    /* renamed from: s, reason: collision with root package name */
    public boolean f148295s = false;

    /* renamed from: x, reason: collision with root package name */
    public String f148300x = "";
    public int A = 4;
    public int W = 0;
    public final Runnable X = new i9(this);

    public static void L6(WalletMerchantPayUI walletMerchantPayUI) {
        walletMerchantPayUI.f148288i.clearFocus();
        if (walletMerchantPayUI.f148293q == null) {
            walletMerchantPayUI.f148293q = new RemittanceRemarkInputHalfPage(walletMerchantPayUI, 60, "", f7.f148412f);
        }
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage = walletMerchantPayUI.f148293q;
        String title = walletMerchantPayUI.getContext().getString(R.string.hyf);
        remittanceRemarkInputHalfPage.getClass();
        kotlin.jvm.internal.o.g(title, "title");
        remittanceRemarkInputHalfPage.f148254n = title;
        walletMerchantPayUI.f148293q.a(walletMerchantPayUI.f148302z, com.tencent.mm.sdk.platformtools.x8.K0(walletMerchantPayUI.f148296t) ? "" : walletMerchantPayUI.f148296t, new e9(walletMerchantPayUI));
    }

    public void Q6(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "do check pay", null);
        com.tencent.mm.plugin.remittance.model.b0 b0Var = new com.tencent.mm.plugin.remittance.model.b0(str, i16, this.f148299w);
        b0Var.setProcessName("MerchantPay");
        doSceneProgress(b0Var, false);
    }

    public final double R6() {
        if (this.f148284e == 0) {
            this.f148301y = com.tencent.mm.sdk.platformtools.x8.F(this.f148288i.getText(), 0.0d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "mMoneyEt.getText\uff1a%s", this.f148288i.getText());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "mTotalAmt\uff1a%s", Double.valueOf(this.f148301y));
        return this.f148301y;
    }

    public void S6(com.tencent.mm.plugin.remittance.model.d0 d0Var) {
        String str = d0Var.f147494f.f402202g;
        Bundle bundle = new Bundle();
        bundle.putString("prepayId", str);
        bundle.putInt("payScene", 73);
        bundle.putInt("payChannel", this.B);
        bundle.putString("qrCodeUrl", getIntent().getStringExtra("qrcodeUrl"));
        bundle.putInt("chatType", getIntent().getIntExtra("chat_type", 0));
        bundle.putInt("sendType", getIntent().getIntExtra("send_type", 0));
        bundle.putInt("qrCodeSessionType", getIntent().getIntExtra("qrcodeSessionType", 0));
        bundle.putString("qrCodeSessionName", getIntent().getStringExtra("qrcodeSessionName"));
        bundle.putString("qrCodeTimelineObjId", getIntent().getStringExtra("qrcodeTimelineObjId"));
        bundle.putString("qrcodeSenderName", getIntent().getStringExtra("qrcode_sender_username"));
        bundle.putString("qrcodeSenderMsgId", getIntent().getStringExtra("msg_svr_id"));
        ((mq4.p) bv4.n0.c(mq4.p.class)).startInWxAppPayUseCase(this, bundle);
    }

    public final void T6() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f148302z)) {
            this.f148291o.setVisibility(8);
            this.f148292p.setVisibility(0);
            String string = getString(R.string.hyf);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f148292p, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new d9(this), true), getContext());
            return;
        }
        this.f148291o.setVisibility(0);
        this.f148292p.setVisibility(8);
        String string2 = getString(R.string.f48623i05);
        String string3 = getString(R.string.b9z, this.f148302z, string2);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3);
        com.tencent.mm.wallet_core.ui.r1.y0(this.f148291o, spannableStringI.toString(), spannableStringI.length() - string2.length(), spannableStringI.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new c9(this), true), getContext());
    }

    public final void U6() {
        double dR6 = R6();
        this.f148301y = dR6;
        if (dR6 <= 0.0d) {
            WcPayKeyboard wcPayKeyboard = this.f148298v;
            if (wcPayKeyboard != null) {
                wcPayKeyboard.e(false);
            }
            this.V.setEnabled(false);
            return;
        }
        WcPayKeyboard wcPayKeyboard2 = this.f148298v;
        if (wcPayKeyboard2 != null) {
            wcPayKeyboard2.e(true);
        }
        if (!this.f148295s) {
            this.V.setEnabled(true);
        } else if (this.V.getVisibility() != 0 || com.tencent.mm.sdk.platformtools.x8.J0(this.f148294r.getText())) {
            this.V.setEnabled(false);
        } else {
            this.V.setEnabled(true);
        }
    }

    @Override // v95.v
    public void g4(float f16) {
        ScrollView scrollView = this.f148297u;
        if (scrollView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) scrollView.getLayoutParams();
            layoutParams.bottomMargin = (int) f16;
            this.f148297u.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bxk;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        boolean z16;
        hideActionbarLine();
        this.f148297u = (ScrollView) findViewById(R.id.root_view);
        this.f148285f = (TextView) findViewById(R.id.f42290ji5);
        this.f148286g = (TextView) findViewById(R.id.f42288ji3);
        this.f148287h = (CdnImageView) findViewById(R.id.f42289ji4);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.f42285ji0);
        this.f148288i = walletFormView;
        walletFormView.getHint();
        this.I = (LinearLayout) findViewById(R.id.jhu);
        this.H = (TextView) findViewById(R.id.jhv);
        this.f148289m = (LinearLayout) findViewById(R.id.jhr);
        this.f148292p = (TextView) findViewById(R.id.jho);
        this.f148291o = (TextView) findViewById(R.id.jhq);
        this.f148290n = (LinearLayout) findViewById(R.id.jhs);
        this.f148294r = (EditText) findViewById(R.id.jht);
        this.K = (RelativeLayout) findViewById(R.id.pco);
        this.f148298v = (WcPayKeyboard) findViewById(R.id.pok);
        this.R = (LinearLayout) findViewById(R.id.jhw);
        this.S = (TextView) findViewById(R.id.jhl);
        this.T = (TextView) findViewById(R.id.jhm);
        this.U = (TextView) findViewById(R.id.jhk);
        this.V = (Button) findViewById(R.id.jhn);
        if (this.f148284e == 1) {
            View view = this.R;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initFixedModeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initFixedModeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.I.setVisibility(8);
            this.K.setVisibility(8);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.Q)) {
                TextView textView = this.S;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str = this.Q;
                float textSize = this.S.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str, textSize));
            }
            this.T.setText(com.tencent.mm.wallet_core.ui.r1.o(this.f148301y));
            this.U.setTextSize(1, 56.0f);
            this.T.setTextSize(1, 56.0f);
            this.V.setVisibility(0);
            this.f148297u.setOnTouchListener(new g9(this, false));
        } else {
            View view2 = this.R;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initNormalModeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initNormalModeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.I.setVisibility(0);
            this.K.setVisibility(0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.Q)) {
                TextView textView2 = this.H;
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String str2 = this.Q;
                float textSize2 = this.H.getTextSize();
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str2, textSize2));
            }
            this.f148288i.getContentEt().setTextSize(1, 52.0f);
            this.f148288i.getContentEt().setMinHeight(is4.a.b(getContext(), 56));
            this.f148288i.getTitleTv().setTextSize(1, 52.0f);
            if (this.f148295s) {
                this.V.setVisibility(0);
                this.V.setEnabled(false);
                this.f148297u.setOnTouchListener(new g9(this, false));
                z16 = false;
            } else {
                this.V.setVisibility(8);
                this.f148297u.setOnTouchListener(new g9(this, true));
                z16 = true;
            }
            if (!z16) {
                this.f148288i.getContentEt().clearFocus();
            }
            setWPKeyboard(this.f148288i.getContentEt(), z16, true);
            this.f148288i.setmContentAbnormalMoneyCheck(true);
            if (eo.h.c(28)) {
                this.f148288i.getContentEt().post(new x8(this, z16));
            }
            if (this.f148295s) {
                this.f148298v.setActionText(getString(R.string.f46478x1));
                AppCompatActivity activity = getContext();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((com.tencent.mm.plugin.remittance.model.r1) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("keyboard_title_key", getString(R.string.f46478x1));
            } else {
                this.f148298v.setActionText(getString(R.string.hys));
                AppCompatActivity activity2 = getContext();
                kotlin.jvm.internal.o.g(activity2, "activity");
                ((com.tencent.mm.plugin.remittance.model.r1) d05.z.f207384a.a(activity2).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("keyboard_title_key", getString(R.string.hys));
            }
            setWcKbHeightListener(this);
            ((RelativeLayout.LayoutParams) this.f148298v.getLayoutParams()).addRule(12);
            this.f148288i.setOnFocusChangeListener(new y8(this));
            this.f148288i.b(new z8(this));
            this.f148288i.r(7, 2);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new o9(this));
        if (this.f148295s) {
            this.f148289m.setVisibility(8);
            this.f148290n.setVisibility(0);
            this.f148294r.setHint(this.f148296t);
            this.f148294r.addTextChangedListener(new a9(this));
            this.f148294r.setOnFocusChangeListener(new b9(this));
        } else {
            this.f148290n.setVisibility(8);
            this.f148289m.setVisibility(0);
            T6();
        }
        j9 j9Var = new j9(this);
        this.V.setOnClickListener(j9Var);
        this.f148288i.getContentEt().setOnEditorActionListener(new k9(this, j9Var));
        ImageView imageView = (ImageView) findViewById(R.id.pck);
        if (oj.C()) {
            View viewFindViewById = findViewById(R.id.pcp);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.pcm);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chv);
        } else {
            View viewFindViewById3 = findViewById(R.id.pcp);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = findViewById(R.id.pcm);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chu);
        }
        setTenpayKBStateListener(new l9(this));
        this.f148283J = (RelativeLayout) findViewById(R.id.pcl);
        if (com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK")) {
            this.L = (RelativeLayout) findViewById(R.id.pcn);
            this.M = (TextView) findViewById(R.id.pcq);
            this.L.post(new m9(this));
            this.f148288i.setmWalletFormViewListener(new n9(this));
        } else {
            this.f148283J.setVisibility(8);
        }
        com.tencent.mm.ui.tools.s6.b(this, this.f148297u, findViewById(R.id.jhz), findViewById(R.id.jhz), findViewById(R.id.jhy), 24, 0.0f, false);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        return this.f148284e == 0 && this.f148298v.o();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        super.onCreate(bundle);
        getSupportActionBar().w(new ColorDrawable(getResources().getColor(R.color.a07)));
        View viewJ = getSupportActionBar().j();
        if (viewJ != null && (viewFindViewById = viewJ.findViewById(android.R.id.text1)) != null && (viewFindViewById instanceof TextView)) {
            ((TextView) viewFindViewById).setTextColor(getResources().getColor(R.color.a0c));
        }
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.a07));
        if (eo.h.c(21) && !eo.h.c(23)) {
            getWindow().setStatusBarColor(getContext().getResources().getColor(R.color.BW_93));
        }
        setBackBtn(new f9(this), R.raw.actionbar_icon_dark_back);
        addSceneEndListener(4954);
        addSceneEndListener(4839);
        setMMTitle(R.string.hys);
        setBackBtn(new h9(this));
        this.A = 4;
        this.C = getIntent().getStringExtra("shopName");
        this.f148299w = getIntent().getStringExtra("scanId");
        this.E = getIntent().getStringExtra("shopAddress");
        this.D = getIntent().getStringExtra("shopAdName");
        this.F = getIntent().getStringExtra("shopHeadImgURL");
        this.B = getIntent().getIntExtra("payChannel", 0);
        this.G = getIntent().getStringExtra("qrcode_sender_username");
        this.Q = getIntent().getStringExtra("key_shop_desc");
        this.P = getIntent().getLongExtra("key_shop_amount", 0L);
        this.f148295s = getIntent().getBooleanExtra("merchantPayPayerDescRequired", false);
        String stringExtra = getIntent().getStringExtra("merchantPayPayerDescPlaceholder");
        this.f148296t = stringExtra;
        if (this.f148295s && com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.f148296t = getString(R.string.hyv);
        }
        double dJ = com.tencent.mm.wallet_core.ui.r1.j("" + this.P, "100", 2, RoundingMode.HALF_UP);
        this.f148301y = dJ;
        if (dJ > 0.0d) {
            this.f148284e = 1;
        } else {
            this.f148284e = 0;
        }
        initView();
        U6();
        if (this.f148284e == 0) {
            this.W = 1;
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(4954);
        removeSceneEndListener(4839);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "onDestroy()", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "onDialogDismiss()", null);
        com.tencent.mm.sdk.platformtools.x3.i(this.X, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard = this.f148298v;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, keyEvent)) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "onPause()", null);
        if (this.f148284e != 0 || this.f148298v.p()) {
            return;
        }
        this.W = 3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MerchantPayUI", "onResume()", null);
        r1.d();
        q1.f148592a.a(this);
        if (this.W == 3 && isHandleAutoShowNormalStWcKb() && !this.f148295s) {
            showNormalStWcKb();
        }
        if (this.f148284e == 0) {
            this.W = 2;
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof com.tencent.mm.plugin.remittance.model.d0) {
            com.tencent.mm.plugin.remittance.model.d0 d0Var = (com.tencent.mm.plugin.remittance.model.d0) n1Var;
            hideLoading();
            if (i16 == 0 && i17 == 0) {
                ja4 ja4Var = d0Var.f147494f;
                if (ja4Var.f402199d == 0) {
                    String str2 = ja4Var.f402202g;
                    this.f148300x = ja4Var.f402201f;
                    if (com.tencent.mm.plugin.wallet_core.utils.k0.e(ja4Var.f402203h)) {
                        new com.tencent.mm.plugin.wallet_core.utils.k0(this).c(ja4Var.f402203h, new w8(this, d0Var));
                        return true;
                    }
                    S6(d0Var);
                } else {
                    String str3 = ja4Var.f402200e;
                    Object[] objArr = new Object[2];
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    objArr[0] = str3 == null ? "" : str3;
                    objArr[1] = "";
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MerchantPayUI", "showAlert3() msg:%s, title:%s", objArr);
                    tw4.e1.F(this, str3, "", true, null);
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean shouldEnsureSoterConnection() {
        return true;
    }
}
