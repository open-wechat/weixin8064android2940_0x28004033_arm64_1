package com.tencent.mm.plugin.wallet.wecoin.ui;

import af4.i;
import af4.n;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.c1;
import androidx.lifecycle.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.wallet_core.ui.r1;
import df4.i0;
import df4.j;
import df4.j0;
import df4.l0;
import df4.m0;
import df4.n0;
import df4.y;
import ef4.f3;
import ef4.g3;
import ef4.j3;
import ef4.l2;
import ef4.n2;
import ef4.o2;
import ef4.p2;
import ef4.q2;
import ef4.r2;
import ef4.s2;
import ef4.t2;
import ef4.u2;
import ef4.v2;
import ef4.w2;
import ef4.x2;
import ef4.y2;
import ef4.z2;
import ff4.f;
import ff4.h;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lq1.v;
import rg0.j1;
import wq4.ey6;
import wq4.qi3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class WeCoinRechargeView extends MMActivity {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f169167x = 0;

    /* renamed from: e, reason: collision with root package name */
    public n0 f169168e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f169169f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f169170g;

    /* renamed from: h, reason: collision with root package name */
    public View f169171h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f169172i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f169173m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f169174n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f169175o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f169176p;

    /* renamed from: q, reason: collision with root package name */
    public WcPayMoneyLoadingView f169177q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f169178r;

    /* renamed from: s, reason: collision with root package name */
    public Button f169179s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f169180t;

    /* renamed from: u, reason: collision with root package name */
    public View f169181u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f169182v;

    /* renamed from: w, reason: collision with root package name */
    public r3 f169183w;

    public static final void K6(WeCoinRechargeView weCoinRechargeView) {
        n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var.f211035q = true;
        n nVar = new n();
        nVar.f2916a = 0;
        nVar.f2919d = new f3(weCoinRechargeView);
        ((y) ((i) j1.s(i.class))).d(weCoinRechargeView.getContext(), nVar);
    }

    public static final void L6(WeCoinRechargeView weCoinRechargeView) {
        ey6 ey6Var;
        n0 n0Var = weCoinRechargeView.f169168e;
        if (n0Var == null) {
            o.o("mViewModel");
            throw null;
        }
        j0 j0Var = (j0) n0Var.f211032n.getValue();
        if (j0Var == null || (ey6Var = j0Var.f210993a) == null) {
            return;
        }
        n0 n0Var2 = weCoinRechargeView.f169168e;
        if (n0Var2 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var2.B3(9);
        o3 o3Var = new o3(weCoinRechargeView.getContext(), 2, 0);
        LinearLayout linearLayout = new LinearLayout(weCoinRechargeView.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(weCoinRechargeView.getContext());
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(textView.getLayoutParams());
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.topMargin = a.f(weCoinRechargeView.getContext(), R.dimen.f36530db);
        layoutParams.bottomMargin = a.f(weCoinRechargeView.getContext(), R.dimen.f36518cz);
        textView.setTextColor(weCoinRechargeView.getResources().getColor(R.color.f35557fa));
        textView.setTextSize(1, 17.0f);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(ey6Var.f398630d);
        textView.setLayoutParams(layoutParams);
        Iterator it = ey6Var.f398631e.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            TextView textView2 = new TextView(weCoinRechargeView.getContext());
            linearLayout.addView(textView2);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(textView2.getLayoutParams());
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            layoutParams2.bottomMargin = a.f(weCoinRechargeView.getContext(), R.dimen.f36550dv);
            textView2.setTextColor(weCoinRechargeView.getResources().getColor(R.color.f35704ji));
            textView2.setTextSize(1, 17.0f);
            textView2.setText(str);
            textView2.setLayoutParams(layoutParams2);
        }
        o3Var.j(linearLayout);
        o3Var.w(weCoinRechargeView.getString(R.string.l_6));
        o3Var.v(1);
        o3Var.F = new g3(weCoinRechargeView, o3Var);
        o3Var.A();
    }

    public final void M6(Boolean bool) {
        Button button = this.f169179s;
        if (button == null) {
            o.o("mWeCoinRechargeButton");
            throw null;
        }
        button.setEnabled(true);
        if (a0.c()) {
            Button button2 = this.f169179s;
            if (button2 == null) {
                o.o("mWeCoinRechargeButton");
                throw null;
            }
            button2.setVisibility(4);
        }
        Button button3 = this.f169179s;
        if (button3 != null) {
            button3.setOnClickListener(new j3(this));
        } else {
            o.o("mWeCoinRechargeButton");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44048ce;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView textView;
        setContentViewVisibility(0);
        setActionbarColor(getResources().getColor(R.color.f35385af));
        View viewFindViewById = findViewById(R.id.pjy);
        o.f(viewFindViewById, "findViewById(...)");
        this.f169169f = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ph8);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f169170g = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.pkk);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f169171h = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ph6);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f169178r = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.pkq);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f169180t = (TextView) viewFindViewById5;
        String strG = r1.G(0);
        try {
            textView = this.f169178r;
        } catch (Exception e16) {
            m2.e("MicroMsg.WeCoinRechargeView", "setTypeface() Exception:%s", e16.getMessage());
        }
        if (textView == null) {
            o.o("mWeCoinBalanceView");
            throw null;
        }
        textView.setTypeface(Typeface.createFromAsset(getContext().getAssets(), strG));
        View viewFindViewById6 = findViewById(R.id.f43769pa4);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f169177q = (WcPayMoneyLoadingView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.pcr);
        o.f(viewFindViewById7, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewFindViewById7;
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.f169177q;
        if (wcPayMoneyLoadingView == null) {
            o.o("mBalanceView");
            throw null;
        }
        wcPayMoneyLoadingView.setLoadingPb(progressBar);
        WcPayMoneyLoadingView wcPayMoneyLoadingView2 = this.f169177q;
        if (wcPayMoneyLoadingView2 == null) {
            o.o("mBalanceView");
            throw null;
        }
        wcPayMoneyLoadingView2.setPrefixSymbol(getString(R.string.kyi));
        androidx.lifecycle.o lifecycle = getLifecycle();
        WcPayMoneyLoadingView wcPayMoneyLoadingView3 = this.f169177q;
        if (wcPayMoneyLoadingView3 == null) {
            o.o("mBalanceView");
            throw null;
        }
        lifecycle.a(wcPayMoneyLoadingView3);
        View viewFindViewById8 = findViewById(R.id.f43848pk3);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f169172i = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.f43849pk4);
        o.f(viewFindViewById9, "findViewById(...)");
        oj.o0(((TextView) viewFindViewById9).getPaint(), 0.8f);
        View viewFindViewById10 = findViewById(R.id.f43850pk5);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f169173m = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.pk6);
        o.f(viewFindViewById11, "findViewById(...)");
        this.f169174n = (TextView) viewFindViewById11;
        LinearLayout linearLayout = this.f169173m;
        if (linearLayout == null) {
            o.o("mTutorialClickLl");
            throw null;
        }
        linearLayout.setOnClickListener(new w2(this));
        TextView textView2 = this.f169174n;
        if (textView2 == null) {
            o.o("mTutorialClickTv");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        View viewFindViewById12 = findViewById(R.id.pk7);
        o.f(viewFindViewById12, "findViewById(...)");
        this.f169175o = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.pk8);
        o.f(viewFindViewById13, "findViewById(...)");
        this.f169176p = (TextView) viewFindViewById13;
        LinearLayout linearLayout2 = this.f169175o;
        if (linearLayout2 == null) {
            o.o("mCloseClickLl");
            throw null;
        }
        linearLayout2.setOnClickListener(new x2(this));
        TextView textView3 = this.f169176p;
        if (textView3 == null) {
            o.o("mCloseClickTv");
            throw null;
        }
        oj.o0(textView3.getPaint(), 0.8f);
        hideActionbarLine();
        setBackBtn(new y2(this));
        setMMTitle("");
        View viewFindViewById14 = findViewById(R.id.pkl);
        o.f(viewFindViewById14, "findViewById(...)");
        this.f169179s = (Button) viewFindViewById14;
        getWindow().getDecorView().post(new z2(this));
        WcPayMoneyLoadingView wcPayMoneyLoadingView4 = this.f169177q;
        if (wcPayMoneyLoadingView4 == null) {
            o.o("mBalanceView");
            throw null;
        }
        wcPayMoneyLoadingView4.e("0", false);
        M6(Boolean.FALSE);
        View viewFindViewById15 = findViewById(R.id.pkn);
        o.f(viewFindViewById15, "findViewById(...)");
        this.f169181u = viewFindViewById15;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById15, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById15.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById15, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinRechargeView", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById16 = findViewById(R.id.pkp);
        o.f(viewFindViewById16, "findViewById(...)");
        this.f169182v = (TextView) viewFindViewById16;
        v vVar = (v) bv4.n0.c(v.class);
        View view = this.f169181u;
        if (view == null) {
            o.o("wecoin_subscription_list");
            throw null;
        }
        ((kq1.a) vVar).pe(view, "pay_coin_service_notice");
        v vVar2 = (v) bv4.n0.c(v.class);
        View view2 = this.f169181u;
        if (view2 != null) {
            ((kq1.a) vVar2).ae(view2, 8, 25955);
        } else {
            o.o("wecoin_subscription_list");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        n0 n0Var = this.f169168e;
        if (n0Var == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var.B3(8);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qi3 qi3Var;
        super.onCreate(bundle);
        initView();
        c1 c1VarA = k1.a(this, null).a(n0.class);
        o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        this.f169168e = n0Var;
        n0Var.f211025d.observe(this, new n2(this));
        n0 n0Var2 = this.f169168e;
        if (n0Var2 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var2.f211027f.observe(this, new o2(this));
        n0 n0Var3 = this.f169168e;
        if (n0Var3 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var3.f211026e.observe(this, new p2(this));
        n0 n0Var4 = this.f169168e;
        if (n0Var4 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var4.f211029h.observe(this, new q2(this));
        n0 n0Var5 = this.f169168e;
        if (n0Var5 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var5.f211028g.observe(this, new r2(this));
        n0 n0Var6 = this.f169168e;
        if (n0Var6 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var6.f211031m.observe(this, new s2(this));
        n0 n0Var7 = this.f169168e;
        if (n0Var7 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var7.f211030i.observe(this, new t2(this));
        n0 n0Var8 = this.f169168e;
        if (n0Var8 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var8.f211032n.observe(this, new u2(this));
        n0 n0Var9 = this.f169168e;
        if (n0Var9 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var9.f211034p.observe(this, new v2(this));
        n0 n0Var10 = this.f169168e;
        if (n0Var10 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var10.f211037s.observe(this, new l2(this));
        n0 n0Var11 = this.f169168e;
        if (n0Var11 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var11.f211036r.observe(this, new ef4.m2(this));
        n0 n0Var12 = this.f169168e;
        if (n0Var12 == null) {
            o.o("mViewModel");
            throw null;
        }
        String str = (String) j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WECOIN_PAGE_INFO_RESPONSE_STRING_SYNC, "");
        if (str == null || str.length() == 0) {
            qi3Var = null;
        } else {
            qi3Var = new qi3();
            byte[] bytes = str.getBytes(wk5.c.f393262c);
            o.f(bytes, "getBytes(...)");
            try {
                qi3Var.parseFrom(bytes);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (qi3Var != null) {
            m2.j("MicroMsg.WeCoinRechargeViewModel", "load wecoin page info snapshot", null);
            h.k("MicroMsg.WeCoinRechargeViewModel", qi3Var);
            n0Var12.f211027f.postValue(new j(qi3Var.f408289h, qi3Var.f408286e));
            n0Var12.f211026e.postValue(Long.valueOf(qi3Var.f408285d));
            n0Var12.f211028g.postValue(qi3Var.f408290i);
            n0Var12.f211029h.postValue(qi3Var.f408287f);
            n0Var12.f211032n.postValue(new j0(qi3Var.f408292n, qi3Var.f408293o));
            n0Var12.f211030i.postValue(qi3Var.f408291m);
            n0Var12.f211033o = qi3Var;
            n0Var12.f211034p.postValue(Boolean.valueOf(((y) ((i) j1.s(i.class))).c()));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n0 n0Var = this.f169168e;
        if (n0Var == null) {
            o.o("mViewModel");
            throw null;
        }
        qi3 qi3Var = n0Var.f211033o;
        if (qi3Var != null) {
            ah0.v.J(null, new f(qi3Var));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f169168e == null) {
            o.o("mViewModel");
            throw null;
        }
        Object objM = j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WECOIN_PAGE_HAS_SHOW_TUTORIAL_BOOLEAN_SYNC, Boolean.FALSE);
        o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        ((Boolean) objM).booleanValue();
        n0 n0Var = this.f169168e;
        if (n0Var == null) {
            o.o("mViewModel");
            throw null;
        }
        i0.f210986e.b(this, new m0(n0Var));
        n0 n0Var2 = this.f169168e;
        if (n0Var2 == null) {
            o.o("mViewModel");
            throw null;
        }
        n0Var2.A3(1, 0, "");
        new bf4.f().j().s(new l0(n0Var2)).m(this);
    }
}
