package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import ay2.i;
import ay2.j;
import ay2.l;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.r1;
import dy2.h;
import ey2.f;
import ey2.g;
import ey2.m;
import ey2.n;
import ey2.o;
import ey2.p;
import ey2.r;
import ey2.s;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import pb0.a3;
import rd5.t0;
import rd5.u0;
import rf4.c2;
import rf4.y1;
import rt.z;
import w90.e;
import wq4.df4;
import wq4.je4;
import wq4.kn3;
import wq4.p96;
import wq4.q45;
import wq4.sv4;
import x90.x;

/* loaded from: classes4.dex */
public class HoneyPayCardManagerUI extends HoneyPayBaseUI {
    public static final /* synthetic */ int Z = 0;
    public TextView A;
    public View B;
    public View C;
    public TextView D;
    public WcPayBannerView E;
    public s F;
    public Bankcard H;
    public sv4 I;

    /* renamed from: J */
    public sv4 f133820J;
    public String N;
    public long P;
    public long Q;
    public int R;
    public p96 S;
    public boolean T;
    public y1 U;
    public String V;
    public String W;
    public String X;
    public String Y;

    /* renamed from: g */
    public ListView f133821g;

    /* renamed from: h */
    public ViewGroup f133822h;

    /* renamed from: i */
    public ViewGroup f133823i;

    /* renamed from: m */
    public ViewGroup f133824m;

    /* renamed from: n */
    public ViewGroup f133825n;

    /* renamed from: o */
    public ImageView f133826o;

    /* renamed from: p */
    public WalletTextView f133827p;

    /* renamed from: q */
    public TextView f133828q;

    /* renamed from: r */
    public MMSwitchBtn f133829r;

    /* renamed from: s */
    public LinearLayout f133830s;

    /* renamed from: t */
    public TextView f133831t;

    /* renamed from: u */
    public TextView f133832u;

    /* renamed from: v */
    public TextView f133833v;

    /* renamed from: w */
    public TextView f133834w;

    /* renamed from: x */
    public TextView f133835x;

    /* renamed from: y */
    public TextView f133836y;

    /* renamed from: z */
    public TextView f133837z;
    public List G = new ArrayList();
    public String K = "";
    public String L = "";
    public String M = "";

    public final void M6() {
        m2.j(this.f133794e, "do qry detail", null);
        l lVar = new l(this.N);
        lVar.N(this);
        doSceneProgress(lVar, true);
    }

    public final Bankcard N6(String str) {
        Bankcard bankcard;
        Bankcard bankcardE = ((a3) n0.c(a3.class)).Ma().e(str);
        return (bankcardE == null && (bankcard = ((a3) n0.c(a3.class)).Ma().f345175m) != null && bankcard.field_bindSerial.equals(str)) ? bankcard : bankcardE;
    }

    public final void O6(q45 q45Var) {
        this.K = q45Var.f408014r;
        this.M = q45Var.f408015s;
        this.S = q45Var.f408011o;
        this.L = q45Var.f408016t;
        this.G.clear();
        this.F.notifyDataSetChanged();
        je4 je4Var = q45Var.f408017u;
        if (je4Var != null) {
            this.V = je4Var.f402312d;
            this.W = je4Var.f402314f;
            this.X = je4Var.f402315g;
            this.Y = je4Var.f402313e;
        }
        kn3 kn3Var = q45Var.f408005f;
        if (kn3Var != null) {
            setMMTitle(kn3Var.f403282s);
            this.P = q45Var.f408008i;
            this.Q = q45Var.f408007h;
            sv4 sv4Var = q45Var.f408005f.f403276m;
            if (sv4Var != null) {
                this.H = N6(sv4Var.f410233g);
                this.I = q45Var.f408005f.f403276m;
            }
            kn3 kn3Var2 = q45Var.f408005f;
            String str = r1.h(kn3Var2.f403271e, 6) + getString(R.string.fx_);
            TextView textView = this.f133831t;
            x xVar = (x) n0.c(x.class);
            float textSize = this.f133831t.getTextSize();
            ((e) xVar).getClass();
            textView.setText(a0.j(this, str, textSize));
            ((w) ((z) n0.c(z.class))).ma(this.f133826o, kn3Var2.f403271e, 0.06f);
            this.f133827p.setText(h.a(kn3Var2.f403272f));
            this.f133829r.setCheck(kn3Var2.f403275i != 0);
            P6();
            this.E.setBannerData(q45Var.f408013q);
            int i16 = q45Var.f408005f.f403273g;
            m2.j(this.f133794e, "detail state: %s", Integer.valueOf(i16));
            if (x8.K0(q45Var.f408005f.f403281r)) {
                this.f133833v.setVisibility(8);
            } else {
                this.f133833v.setText(q45Var.f408005f.f403281r);
                this.f133833v.setVisibility(0);
            }
            if (x8.K0(q45Var.f408005f.f403274h)) {
                this.f133834w.setVisibility(8);
            } else {
                this.f133834w.setText(q45Var.f408005f.f403274h);
                this.f133834w.setVisibility(0);
            }
            if (i16 == 1) {
                this.f133833v.setTextColor(getResources().getColor(R.color.a7));
                this.f133827p.setTextColor(getResources().getColor(R.color.FG_1));
                View viewFindViewById = findViewById(R.id.h2z);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f133821g.removeFooterView(this.f133823i);
                this.f133823i.setVisibility(8);
                View view = this.B;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(view, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (this.T) {
                    ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this).inflate(R.layout.bjj, (ViewGroup) null);
                    this.f133825n = viewGroup;
                    ((Button) viewGroup.findViewById(R.id.h30)).setOnClickListener(new ey2.l(this));
                    this.f133821g.addFooterView(this.f133825n);
                    showHomeBtn(false);
                    enableBackMenu(false);
                    setMMTitle("");
                }
            } else if (i16 == 2) {
                LinkedList linkedList = q45Var.f408006g;
                if (linkedList != null && !linkedList.isEmpty()) {
                    this.G = q45Var.f408006g;
                    this.F.notifyDataSetChanged();
                    this.f133821g.removeFooterView(this.f133823i);
                    this.f133823i.setVisibility(8);
                    df4 df4Var = q45Var.f408012p;
                    if (df4Var != null) {
                        ViewGroup viewGroup2 = (ViewGroup) View.inflate(this, R.layout.bjl, null);
                        this.f133824m = viewGroup2;
                        ((TextView) viewGroup2.findViewById(R.id.h2v)).setText(df4Var.f397346d);
                        this.f133824m.setOnClickListener(new m(this, df4Var));
                        this.f133821g.addFooterView(this.f133824m);
                    }
                    findViewById(R.id.h3c).setBackgroundResource(R.color.tm);
                }
                this.f133828q.setVisibility(0);
                this.f133827p.setVisibility(0);
                View view2 = this.B;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                a.f(view2, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = findViewById(R.id.h2z);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                a.f(viewFindViewById2, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i16 == 3) {
                View viewFindViewById3 = findViewById(R.id.h2z);
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                a.f(viewFindViewById3, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f133835x.setText(R.string.fwu);
                this.f133837z.setText(R.string.fxm);
                this.f133836y.setText(h.b(q45Var.f408005f.f403277n));
                this.A.setText(h.b(q45Var.f408005f.f403278o));
                this.f133821g.removeFooterView(this.f133823i);
                this.f133823i.setVisibility(8);
                View view3 = this.B;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                a.d(view3, arrayList6.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                a.f(view3, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById4 = findViewById(R.id.h3g);
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                a.d(viewFindViewById4, arrayList7.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList7.get(0)).intValue());
                a.f(viewFindViewById4, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i16 == 4) {
                this.f133828q.setVisibility(8);
                View viewFindViewById5 = findViewById(R.id.h2z);
                ArrayList arrayList8 = new ArrayList();
                ThreadLocal threadLocal4 = c.f279565a;
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                a.d(viewFindViewById5, arrayList8.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList8.get(0)).intValue());
                a.f(viewFindViewById5, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f133835x.setText(R.string.fxl);
                this.f133836y.setText(h.b(q45Var.f408005f.f403279p));
                View viewFindViewById6 = findViewById(R.id.h3d);
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                a.d(viewFindViewById6, arrayList9.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList9.get(0)).intValue());
                a.f(viewFindViewById6, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f133821g.removeFooterView(this.f133823i);
                this.f133823i.setVisibility(8);
                View view4 = this.B;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(8);
                Collections.reverse(arrayList10);
                a.d(view4, arrayList10.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList10.get(0)).intValue());
                a.f(view4, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById7 = findViewById(R.id.h3g);
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add(8);
                Collections.reverse(arrayList11);
                a.d(viewFindViewById7, arrayList11.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById7.setVisibility(((Integer) arrayList11.get(0)).intValue());
                a.f(viewFindViewById7, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                findViewById(R.id.h3c).setBackgroundResource(R.color.aaw);
            }
        }
        View view5 = this.C;
        ArrayList arrayList12 = new ArrayList();
        ThreadLocal threadLocal5 = c.f279565a;
        arrayList12.add(8);
        Collections.reverse(arrayList12);
        a.d(view5, arrayList12.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList12.get(0)).intValue());
        a.f(view5, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCardManagerUI", "onDetailSceneSuccEnd", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h.h(this, q45Var.f408009m, this.N, 2, this.S);
        p pVar = (p) component(p.class);
        pVar.getClass();
        u0 u0Var = t0.f344539d;
        r rVar = new r(pVar);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(rVar, 300L, false);
    }

    public final void P6() {
        sv4 sv4Var = this.I;
        if (sv4Var == null) {
            m2.j(this.f133794e, "reset payway view for null", null);
            this.f133832u.setText("");
            this.f133832u.setTextColor(getResources().getColor(R.color.a0c));
            this.D.setVisibility(8);
            return;
        }
        this.f133832u.setText(sv4Var.f410230d);
        if (x8.K0(this.I.f410231e)) {
            this.f133832u.setTextColor(getResources().getColor(R.color.a0c));
        } else {
            this.f133832u.setTextColor(com.tencent.mm.plugin.wallet_core.utils.y1.b(this.I.f410231e, true));
        }
        if (x8.K0(this.I.f410236m)) {
            this.D.setVisibility(8);
        } else {
            this.D.setText(this.I.f410236m);
            this.D.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjo;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this).inflate(R.layout.bjm, (ViewGroup) null);
        this.f133822h = viewGroup;
        this.f133829r = (MMSwitchBtn) viewGroup.findViewById(R.id.h37);
        this.f133830s = (LinearLayout) this.f133822h.findViewById(R.id.h38);
        this.f133832u = (TextView) this.f133822h.findViewById(R.id.h3a);
        this.f133826o = (ImageView) this.f133822h.findViewById(R.id.h2w);
        this.f133827p = (WalletTextView) this.f133822h.findViewById(R.id.h3b);
        this.f133831t = (TextView) this.f133822h.findViewById(R.id.h3k);
        this.f133828q = (TextView) this.f133822h.findViewById(R.id.h36);
        this.f133833v = (TextView) this.f133822h.findViewById(R.id.h3i);
        this.f133834w = (TextView) this.f133822h.findViewById(R.id.h3h);
        this.f133835x = (TextView) this.f133822h.findViewById(R.id.h32);
        this.f133836y = (TextView) this.f133822h.findViewById(R.id.h33);
        this.f133837z = (TextView) this.f133822h.findViewById(R.id.h3e);
        this.A = (TextView) this.f133822h.findViewById(R.id.h3f);
        this.B = this.f133822h.findViewById(R.id.h2y);
        this.D = (TextView) this.f133822h.findViewById(R.id.h39);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) this.f133822h.findViewById(R.id.pga);
        this.E = wcPayBannerView;
        wcPayBannerView.a();
        this.f133827p.b();
        this.f133829r.setSwitchListener(new ey2.e(this));
        this.f133830s.setOnClickListener(new f(this));
        String string = getString(R.string.fx_);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.append((CharSequence) getString(R.string.fxb));
        spannableStringBuilder.setSpan(new d7(1, new g(this)), string.length(), spannableStringBuilder.length(), 18);
        this.f133828q.setClickable(true);
        this.f133828q.setOnTouchListener(new w0(this));
        this.f133828q.setText(spannableStringBuilder);
        this.f133823i = (ViewGroup) LayoutInflater.from(this).inflate(R.layout.bjk, (ViewGroup) null);
        this.C = findViewById(R.id.h2x);
        ListView listView = (ListView) findViewById(R.id.h35);
        this.f133821g = listView;
        listView.addHeaderView(this.f133822h);
        this.f133821g.addFooterView(this.f133823i, null, false);
        s sVar = new s(this, null);
        this.F = sVar;
        this.f133821g.setAdapter((ListAdapter) sVar);
        this.f133821g.setOnItemClickListener(new n(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            if (i17 == -1 && intent.getBooleanExtra("key_modify_create_line_succ", false)) {
                this.f133827p.setText(h.a(intent.getLongExtra("key_credit_line", 0L)));
                setResult(-1);
            }
        } else if (i16 == 2) {
            if (i17 == -1) {
                removeAllOptionMenu();
                setResult(-1);
                finish();
            }
        } else if (i16 == 3 && i17 == -1) {
            M6();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(2876);
        addSceneEndListener(2742);
        addSceneEndListener(2941);
        this.N = getIntent().getStringExtra("key_card_no");
        this.R = getIntent().getIntExtra("key_scene", 0);
        this.T = getIntent().getBooleanExtra("key_is_create", false);
        getIntent().getStringExtra("key_card_type");
        initView();
        setMMTitle(R.string.fx5);
        if (this.R != 1) {
            M6();
            return;
        }
        q45 q45Var = new q45();
        try {
            q45Var.parseFrom(getIntent().getByteArrayExtra("key_qry_response"));
            O6(q45Var);
        } catch (IOException e16) {
            m2.n(this.f133794e, e16, "", new Object[0]);
            M6();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2876);
        removeSceneEndListener(2742);
        removeSceneEndListener(2941);
        y1 y1Var = this.U;
        if (y1Var != null) {
            c2.f344987d.d(y1Var);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof l) {
            l lVar = (l) n1Var;
            lVar.R(new o(this, lVar));
        } else if (n1Var instanceof i) {
            i iVar = (i) n1Var;
            boolean z16 = iVar.f200674i;
            boolean z17 = iVar.f200675m;
            int i18 = iVar.f10322s;
            if (z17) {
                this.f133829r.setCheck(i18 != 1);
            }
            if (iVar.f200674i) {
                this.f133829r.setCheck(i18 != 1);
            }
        } else if (n1Var instanceof j) {
            j jVar = (j) n1Var;
            if (!jVar.f200674i && !jVar.f200675m) {
                sv4 sv4Var = jVar.f10323r.f408993f;
                this.I = sv4Var;
                if (sv4Var != null) {
                    this.H = N6(sv4Var.f410233g);
                }
                P6();
            }
            if (jVar.f200675m) {
                sv4 sv4Var2 = this.f133820J;
                this.I = sv4Var2;
                if (sv4Var2 != null) {
                    this.H = N6(sv4Var2.f410233g);
                }
                P6();
            }
            if (jVar.f200674i) {
                sv4 sv4Var3 = this.f133820J;
                this.I = sv4Var3;
                if (sv4Var3 != null) {
                    this.H = N6(sv4Var3.f410233g);
                }
                P6();
            }
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(p.class);
    }
}
