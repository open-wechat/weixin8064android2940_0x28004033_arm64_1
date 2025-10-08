package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class AARemittanceUI extends BaseAAPresenterActivity {
    public String A;
    public String B;
    public String C;
    public String D;
    public long E;
    public String F;
    public String G;

    /* renamed from: h */
    public int f68274h;

    /* renamed from: i */
    public ScrollView f68275i;

    /* renamed from: m */
    public WcPayKeyboard f68276m;

    /* renamed from: n */
    public TextView f68277n;

    /* renamed from: o */
    public ImageView f68278o;

    /* renamed from: p */
    public WalletFormView f68279p;

    /* renamed from: q */
    public RelativeLayout f68280q;

    /* renamed from: r */
    public TextView f68281r;

    /* renamed from: s */
    public RelativeLayout f68282s;

    /* renamed from: t */
    public LinearLayout f68283t;

    /* renamed from: u */
    public TextView f68284u;

    /* renamed from: v */
    public TextView f68285v;

    /* renamed from: w */
    public TextView f68286w;

    /* renamed from: x */
    public double f68287x;

    /* renamed from: z */
    public String f68289z;

    /* renamed from: y */
    public String f68288y = "";
    public Dialog H = null;
    public final lz0.w I = (lz0.w) this.f68293f.a(this, lz0.w.class);

    /* renamed from: J */
    public int f68273J = 0;
    public final Runnable K = new j0(this);

    public static void W6(AARemittanceUI aARemittanceUI) {
        aARemittanceUI.getClass();
        rd5.u0 u0Var = rd5.t0.f344539d;
        x0 x0Var = new x0(aARemittanceUI);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(x0Var, 300L, false);
        xf4.l.b(aARemittanceUI, aARemittanceUI.getString(R.string.aw), aARemittanceUI.f68288y, aARemittanceUI.getString(R.string.hyh), true, 20, new z0(aARemittanceUI), new b1(aARemittanceUI));
    }

    public static void Y6(AARemittanceUI aARemittanceUI, wq4.v vVar) {
        boolean z16 = aARemittanceUI.getIntent().getIntExtra("enter_scene", 0) == 1;
        String str = vVar.f412125f;
        aARemittanceUI.B = vVar.f412126g;
        aARemittanceUI.C = vVar.f412128i;
        aARemittanceUI.D = vVar.f412130n;
        iz0.o.q(aARemittanceUI, str, z16, vVar.f412127h, aARemittanceUI.f68289z, aARemittanceUI.F, 233);
    }

    public static void Z6(AARemittanceUI aARemittanceUI, String str) {
        aARemittanceUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "showErrorDialog,errMsg:%s", str);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(aARemittanceUI.getContext());
        r1Var.t("");
        r1Var.g(str);
        r1Var.a(true);
        r1Var.m(R.string.ga_);
        r1Var.l(new u0(aARemittanceUI));
        r1Var.o();
    }

    public void a7(int i16, Intent intent) {
        if (i16 != -1) {
            hideLoading();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "pay success, payMsgId: %s", this.B);
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) intent.getParcelableExtra("key_realname_guide_helper");
        if (realnameGuideHelper != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "do realname guide", null);
            Intent intent2 = new Intent();
            intent2.putExtra("key_realname_guide_helper", realnameGuideHelper);
            oq4.l.j(this, "wallet_core", ".id_verify.RealnameDialogActivity", intent2, null);
        }
        iz0.o.b(this.F);
        setResult(-1);
        finish();
        lz0.w wVar = this.I;
        lz0.u uVar = wVar.f301465d;
        String str = this.B;
        String str2 = this.f68289z;
        String str3 = this.C;
        uVar.getClass();
        ((e65.q) e65.u.g(str, str2, str3)).u(uVar).s(new s0(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(407L, 12L, 1L, false);
        String stringExtra = intent.getStringExtra("key_trans_id");
        long j16 = this.E;
        String str4 = this.D;
        lz0.s sVar = wVar.f301466e;
        sVar.getClass();
        ((e65.q) e65.u.g(Long.valueOf(j16), str4, stringExtra)).u(sVar);
    }

    public final void b7() {
        int iB = is4.a.b(getContext(), 16);
        int iB2 = is4.a.b(getContext(), 0);
        int iB3 = is4.a.b(getContext(), 0);
        int iB4 = is4.a.b(getContext(), 4);
        if (x8.K0(this.f68288y)) {
            String string = !x8.K0(this.G) ? getString(R.string.ax) : getString(R.string.aw);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f68286w, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new v0(this), true), getContext());
            this.f68286w.setVisibility(0);
            oj.q0(this.f68286w.getPaint());
            this.f68285v.setVisibility(8);
        } else {
            String string2 = getString(R.string.hgt);
            String string3 = getString(R.string.b9z, this.f68288y, string2);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f68285v, string3, spannableStringI.length() - string2.length(), spannableStringI.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new w0(this), true), getContext());
            this.f68285v.setVisibility(0);
            oj.q0(this.f68285v.getPaint());
            this.f68286w.setVisibility(8);
        }
        if (x8.K0(this.G)) {
            this.f68284u.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f68283t.getLayoutParams();
            layoutParams.removeRule(3);
            layoutParams.addRule(3, R.id.pco);
            this.f68286w.setPadding(iB2, iB3, iB, iB);
            this.f68285v.setPadding(iB2, iB3, iB, iB);
            return;
        }
        this.f68284u.setVisibility(0);
        this.f68284u.setText(this.G);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f68283t.getLayoutParams();
        layoutParams2.removeRule(3);
        layoutParams2.addRule(3, R.id.b4);
        this.f68286w.setPadding(iB2, iB4, iB, iB);
        this.f68285v.setPadding(iB2, iB4, iB, iB);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aa;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void hideLoading() {
        Dialog dialog = this.H;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.H.dismiss();
        this.H = null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        this.f68275i = (ScrollView) findViewById(R.id.root_view);
        this.f68276m = (WcPayKeyboard) findViewById(R.id.pok);
        this.f68277n = (TextView) findViewById(R.id.b8);
        this.f68278o = (ImageView) findViewById(R.id.b5);
        this.f68279p = (WalletFormView) findViewById(R.id.b7);
        this.f68280q = (RelativeLayout) findViewById(R.id.pcn);
        this.f68281r = (TextView) findViewById(R.id.pcq);
        this.f68282s = (RelativeLayout) findViewById(R.id.pcl);
        int intExtra = getIntent().getIntExtra("amount_remind_bit", 4);
        if (com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK")) {
            this.f68280q.post(new h0(this));
            this.f68279p.setmWalletFormViewListener(new i0(this, intExtra));
        } else {
            this.f68282s.setVisibility(8);
        }
        this.f68276m.h();
        this.f68276m.setActionText(getString(R.string.av));
        ((RelativeLayout.LayoutParams) this.f68276m.getLayoutParams()).addRule(12);
        this.f68276m.e(false);
        setWPKeyboard(this.f68279p.getContentEt(), true, false);
        this.f68279p.setmContentAbnormalMoneyCheck(true);
        this.f68279p.post(new g0(this));
        com.tencent.mm.wallet_core.ui.r1.x0(this.f68279p.getContentEt());
        this.f68279p.getContentEt().setOnEditorActionListener(new e1(this, new d1(this)));
        this.f68279p.b(new f1(this));
        this.f68279p.r(7, 2);
        this.f68284u = (TextView) findViewById(R.id.b4);
        this.f68283t = (LinearLayout) findViewById(R.id.b2);
        this.f68285v = (TextView) findViewById(R.id.lv4);
        this.f68286w = (TextView) findViewById(R.id.lu);
        b7();
        setMMTitle("");
        hideActionbarLine();
        this.f68275i.setOnTouchListener(new c1(this));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f68278o, this.f68289z);
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str = this.f68289z;
        ((o53.a) u0Var).getClass();
        String strC = nt0.x1.c(str);
        String string = getString(R.string.gxe, this.A);
        this.f68277n.setText(strC + string);
        ImageView imageView = (ImageView) findViewById(R.id.pck);
        if (oj.C()) {
            View viewFindViewById = findViewById(R.id.pcp);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.pcm);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chv);
            return;
        }
        View viewFindViewById3 = findViewById(R.id.pcp);
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById4 = findViewById(R.id.pcm);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "initOtherView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setBackgroundResource(R.drawable.chu);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        return this.f68276m.o();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 233) {
            a7(i17, intent);
            return;
        }
        if (i16 == 222 && i17 == -1) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "select chatroom\uff1a%s", stringExtra);
            if (x8.K0(stringExtra)) {
                return;
            }
            Intent intent2 = new Intent(getContext(), (Class<?>) LaunchAAUI.class);
            intent2.putExtra("enter_scene", 3);
            intent2.putExtra("chatroom_name", stringExtra);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/aa/ui/AARemittanceUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f68289z = getIntent().getStringExtra("user_name");
        this.A = getIntent().getStringExtra("user_real_name");
        this.F = getIntent().getStringExtra("chatroom");
        this.G = getIntent().getStringExtra("user_group_solitatire_content");
        initView();
        addSceneEndListener(2878);
        this.f68273J = 1;
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2878);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "onDialogDismiss()", null);
        com.tencent.mm.sdk.platformtools.x3.i(this.K, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard = this.f68276m;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, keyEvent)) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "onPause()", null);
        if (this.f68276m.p()) {
            return;
        }
        this.f68273J = 3;
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "onResume()", null);
        if (this.f68273J == 3 && isHandleAutoShowNormalStWcKb()) {
            showNormalStWcKb();
        }
        this.f68273J = 2;
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(iz0.b.class);
    }
}
