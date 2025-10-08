package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;
import vj.q8;

@p55.d(0)
/* loaded from: classes.dex */
public class SettingsTeenModeMain extends MMActivity {
    public static final /* synthetic */ int H = 0;
    public int A = 0;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public boolean E = false;
    public View F;
    public View G;

    /* renamed from: e, reason: collision with root package name */
    public View f162950e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f162951f;

    /* renamed from: g, reason: collision with root package name */
    public RelativeLayout f162952g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f162953h;

    /* renamed from: i, reason: collision with root package name */
    public RelativeLayout f162954i;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f162955m;
    private s35.k mStatusBarHeightCallback;

    /* renamed from: n, reason: collision with root package name */
    public RelativeLayout f162956n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f162957o;

    /* renamed from: p, reason: collision with root package name */
    public View f162958p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f162959q;

    /* renamed from: r, reason: collision with root package name */
    public RelativeLayout f162960r;

    /* renamed from: s, reason: collision with root package name */
    public RelativeLayout f162961s;

    /* renamed from: t, reason: collision with root package name */
    public RelativeLayout f162962t;

    /* renamed from: u, reason: collision with root package name */
    public RelativeLayout f162963u;

    /* renamed from: v, reason: collision with root package name */
    public RelativeLayout f162964v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f162965w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f162966x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f162967y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f162968z;

    public final void K6() {
        findViewById(R.id.gvh).setOnClickListener(new r4(this));
        com.tencent.mm.storage.d3 d3VarHd = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
        TextView textView = (TextView) findViewById(R.id.gvi);
        if (d3VarHd == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(d3VarHd.l2());
            textView.setVisibility(0);
        }
    }

    public final void L6(boolean z16) {
        View view = this.G;
        if (view != null) {
            if (this.E) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.f162965w != null) {
            int iX7 = ((l44.a0) bv4.n0.c(l44.a0.class)).X7();
            if (z16) {
                this.A = iX7;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTeenModeMain", "[updateView] finder, rangeVal:$rangeVal finderOldVal:$finderOldVal", null);
            if (nt0.b2.X() && iX7 == 1) {
                iX7 = 0;
            }
            if (iX7 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTeenModeMain", "doSaveConfig: write teenMode range", null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_TEEN_MODE_FINDER_RANGE_INT_SYNC, 2);
            } else if (iX7 == 1) {
                this.f162965w.setText(SettingsTeenModeMainFinder.K6());
            } else if (iX7 != 2) {
                this.f162965w.setText("");
            }
            this.f162965w.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.jsy));
        }
        if (this.f162966x != null) {
            int iD3 = ((l44.a0) bv4.n0.c(l44.a0.class)).D3();
            if (z16) {
                this.B = iD3;
            }
            if (iD3 == 0) {
                this.f162966x.setText(R.string.jss);
            } else if (iD3 == 1) {
                this.f162966x.setText(R.string.jsu);
            } else if (iD3 != 2) {
                this.f162966x.setText("");
            } else {
                this.f162966x.setText(R.string.jsy);
            }
        }
        if (this.f162967y != null) {
            int iOb = ((l44.a0) bv4.n0.c(l44.a0.class)).Ob();
            if (z16) {
                this.C = iOb;
            }
            if (iOb == 0) {
                this.f162967y.setText(R.string.jry);
            } else if (iOb == 1) {
                this.f162967y.setText(R.string.jsu);
            } else if (iOb != 2) {
                this.f162967y.setText("");
            } else {
                this.f162967y.setText(R.string.jrx);
            }
        }
        if (this.f162968z != null) {
            int iDe = ((l44.a0) bv4.n0.c(l44.a0.class)).De();
            if (z16) {
                this.D = iDe;
            }
            if (iDe == 0) {
                this.f162968z.setText(R.string.ls9);
            } else if (iDe != 2) {
                this.f162968z.setText(R.string.jsy);
            } else {
                this.f162968z.setText(R.string.jsy);
            }
        }
        this.f162961s.setVisibility(0);
        this.f162962t.setVisibility(8);
        if (this.f162963u != null) {
            if (((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ca()) {
                this.f162963u.setVisibility(0);
            } else {
                this.f162963u.setVisibility(8);
            }
        }
    }

    public final void M6() {
        String strJ = qy1.d.g().j("clicfg_teenager_mode_pay_limit_open_android", "", false, false);
        if (!(!(!x8.K0(strJ) && x8.O(strJ, 0) != 0) ? false : nt0.w1.H())) {
            this.f162956n.setVisibility(8);
        } else {
            this.f162956n.setVisibility(0);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startTeenagerPayGetDetail(this, new SettingsTeenModeMain$$b(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cm8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsTeenModeMain", "ticket : %s", ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h);
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).d4();
        }
        sj.b((TextView) findViewById(R.id.tzj));
        TextView textView = (TextView) findViewById(R.id.tzi);
        if (this.E) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.f39435li);
        this.f162952g = relativeLayout;
        relativeLayout.setOnClickListener(new s4(this));
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.n9z);
        this.f162953h = relativeLayout2;
        relativeLayout2.setOnClickListener(new t4(this));
        this.f162965w = (TextView) findViewById(R.id.f43428o00);
        ((RelativeLayout) findViewById(R.id.fro)).setOnClickListener(new q3(this));
        this.f162954i = (RelativeLayout) findViewById(R.id.f7n);
        this.f162955m = (RelativeLayout) findViewById(R.id.f7o);
        if (((g12.h) ((op2.e) bv4.n0.c(op2.e.class))).fa()) {
            this.f162954i.setVisibility(8);
            this.f162955m.setVisibility(0);
        } else {
            this.f162954i.setVisibility(0);
            this.f162955m.setVisibility(8);
        }
        this.f162954i.setOnClickListener(new r3(this));
        this.f162955m.setOnClickListener(new s3(this));
        this.f162956n = (RelativeLayout) findViewById(R.id.kqv);
        this.f162957o = (TextView) findViewById(R.id.o07);
        View viewFindViewById = findViewById(R.id.o0c);
        this.f162958p = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f162957o.setVisibility(8);
        M6();
        this.f162956n.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.teenmode.ui.SettingsTeenModeMain$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = SettingsTeenModeMain.H;
                SettingsTeenModeMain settingsTeenModeMain = this.f162969d;
                settingsTeenModeMain.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", settingsTeenModeMain, array);
                ((mq4.p) bv4.n0.c(mq4.p.class)).startTeenagerPay(settingsTeenModeMain, settingsTeenModeMain.f162959q, new t3(settingsTeenModeMain));
                ie0.a.h(settingsTeenModeMain, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f162966x = (TextView) findViewById(R.id.f43432o04);
        ((RelativeLayout) findViewById(R.id.jsb)).setOnClickListener(new u3(this));
        this.f162967y = (TextView) findViewById(R.id.nzx);
        ((RelativeLayout) findViewById(R.id.f39903yb)).setOnClickListener(new v3(this));
        ((RelativeLayout) findViewById(R.id.oge)).setOnClickListener(new w3(this));
        ((RelativeLayout) findViewById(R.id.d0p)).setOnClickListener(new x3(this));
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(R.id.f41589gj0);
        this.f162960r = relativeLayout3;
        relativeLayout3.setOnClickListener(new y3(this));
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(R.id.k6c);
        this.f162961s = relativeLayout4;
        relativeLayout4.setOnClickListener(new z3(this));
        RelativeLayout relativeLayout5 = (RelativeLayout) findViewById(R.id.k6d);
        this.f162962t = relativeLayout5;
        relativeLayout5.setOnClickListener(new b4(this));
        RelativeLayout relativeLayout6 = (RelativeLayout) findViewById(R.id.r16);
        this.f162963u = relativeLayout6;
        relativeLayout6.setOnClickListener(new c4(this));
        RelativeLayout relativeLayout7 = (RelativeLayout) findViewById(R.id.muw);
        this.f162964v = relativeLayout7;
        relativeLayout7.setOnClickListener(new d4(this));
        this.f162968z = (TextView) findViewById(R.id.nzz);
        ((RelativeLayout) findViewById(R.id.deb)).setOnClickListener(new e4(this));
        ((RelativeLayout) findViewById(R.id.pkh)).setOnClickListener(new f4(this));
        if (nt0.b2.X()) {
            this.f162954i.setVisibility(8);
            this.f162960r.setVisibility(8);
            this.f162964v.setVisibility(8);
        } else {
            this.f162952g.setVisibility(8);
            this.f162953h.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.bzq);
        this.f162950e = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new g4(this));
        setBackBtn(new h4(this));
        L6(true);
        K6();
        addIconOptionMenu(0, 0, R.raw.icons_outlined_more, new l4(this));
        if (!getIntent().getBooleanExtra("intent_from_sys_to_inner", false) || this.E) {
            return;
        }
        u7.h(this, getString(R.string.o_c));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        customfixStatusbar(true);
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.f39176ei);
        this.F = viewFindViewById;
        if (viewFindViewById != null && s35.m.f351716g) {
            this.G = viewFindViewById.findViewById(R.id.coy);
            s35.m mVarB = s35.m.b(this);
            q4 q4Var = new q4(this);
            this.mStatusBarHeightCallback = q4Var;
            mVarB.d(q4Var);
            getWindow().getDecorView().requestApplyInsets();
            s35.n.e(getWindow());
        }
        getWindow().getDecorView().setSystemUiVisibility(1280);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.a9e));
        setActionbarElementColor(getContext().getResources().getColor(R.color.FG_0));
        this.E = getIntent().getBooleanExtra("intent_is_sys_teen", false);
        initView();
        if (getIntent().getBooleanExtra("intent_close_me", false)) {
            finish();
        }
        supportLightStatusBar();
        ((ScrollView) findViewById(R.id.cgf)).setOnScrollChangeListener(new a4(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        boolean z16 = true;
        if (!(((this.A != ((l44.a0) bv4.n0.c(l44.a0.class)).X7()) || this.B != ((l44.a0) bv4.n0.c(l44.a0.class)).D3()) || this.C != ((l44.a0) bv4.n0.c(l44.a0.class)).D3()) && this.D == ((l44.a0) bv4.n0.c(l44.a0.class)).De()) {
            z16 = false;
        }
        if (z16) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).m(3);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        L6(false);
        K6();
        ((l44.a0) bv4.n0.c(l44.a0.class)).fe();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        super.setActionbarColor(i16);
        View view = this.F;
        if (view != null) {
            view.setBackgroundColor(getWindow().getStatusBarColor());
            s35.n.e(getWindow());
        }
    }
}
