package com.tencent.mm.plugin.walletlock.gesture.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.ViewFlipper;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.walletlock.gesture.ui.widget.PatternLockView;
import com.tencent.mm.plugin.walletlock.gesture.ui.widget.b;
import com.tencent.mm.plugin.walletlock.model.m;
import com.tencent.mm.plugin.walletlock.model.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.f0;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.m10;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import nt0.w1;
import o90.e;
import p90.j;
import ql3.f;
import rg0.j1;
import tw4.a;
import tw4.e1;
import wq4.lb5;
import wq4.mb5;
import wq4.nh5;
import wq4.nn4;
import wq4.on4;
import wq4.wt4;
import wq4.xt4;
import yg4.i;
import zg4.a0;
import zg4.b0;
import zg4.c;
import zg4.c0;
import zg4.d;
import zg4.d0;
import zg4.g;
import zg4.h;
import zg4.k;
import zg4.p;
import zg4.q;
import zg4.r;
import zg4.s;
import zg4.t;
import zg4.u;
import zg4.v;
import zg4.w;
import zg4.x;
import zg4.z;

@a(19)
/* loaded from: classes10.dex */
public class GestureGuardLogicUI extends MMActivity implements com.tencent.mm.plugin.walletlock.gesture.ui.widget.a, View.OnClickListener, com.tencent.mm.plugin.walletlock.ui.a {

    /* renamed from: z */
    public static final /* synthetic */ int f171275z = 0;

    /* renamed from: g */
    public int f171278g;

    /* renamed from: x */
    public String f171292x;

    /* renamed from: e */
    public int f171276e = 0;

    /* renamed from: f */
    public int f171277f = 0;

    /* renamed from: h */
    public int f171279h = 0;

    /* renamed from: i */
    public d0[] f171280i = null;

    /* renamed from: m */
    public Animation f171281m = null;

    /* renamed from: n */
    public List f171282n = null;

    /* renamed from: o */
    public List f171283o = null;

    /* renamed from: p */
    public boolean f171284p = false;

    /* renamed from: q */
    public int f171285q = 0;

    /* renamed from: r */
    public String f171286r = null;

    /* renamed from: s */
    public ViewFlipper f171287s = null;

    /* renamed from: t */
    public final q3 f171288t = new q3(Looper.getMainLooper());

    /* renamed from: u */
    public Dialog f171289u = null;

    /* renamed from: v */
    public boolean f171290v = true;

    /* renamed from: w */
    public boolean f171291w = false;

    /* renamed from: y */
    public int f171293y = -1;

    public static void K6(GestureGuardLogicUI gestureGuardLogicUI) {
        gestureGuardLogicUI.getClass();
        j jVar = (j) n0.c(j.class);
        String strS = w1.s();
        ((e) jVar).getClass();
        h1.N(strS, 9, "PatternLockUpdate", "");
        g0.INSTANCE.c(11473, new Object[0]);
    }

    public final void L6() {
        Dialog dialog = this.f171289u;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f171289u.dismiss();
    }

    public final boolean M6() {
        int i16 = this.f171278g;
        if (i16 == 20 || i16 == 0 || i16 == 2 || i16 == 1) {
            N6();
            return false;
        }
        if (this.f171290v) {
            String stringExtra = getIntent().getStringExtra("next_action");
            String string = (!"next_action.modify_pattern".equals(stringExtra) && "next_action.switch_on_pattern".equals(stringExtra)) ? getString(R.string.fr_) : getString(R.string.fr9);
            f0 f0Var = new f0(this);
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            aVar.A = false;
            aVar.f198335s = string;
            f0Var.f(R.string.fr7);
            aVar.E = new s(this);
            f0Var.e(R.string.fr5);
            aVar.F = new r(this);
            f0Var.h();
        } else {
            f0 f0Var2 = new f0(this);
            com.tencent.mm.ui.widget.dialog.a aVar2 = f0Var2.f198396b;
            aVar2.A = true;
            f0Var2.d(R.string.fra);
            f0Var2.f(R.string.fr6);
            aVar2.E = new q(this);
            f0Var2.h();
        }
        return true;
    }

    public final void N6() {
        String stringExtra = getIntent().getStringExtra("next_action");
        if (this.f171278g == 20 || "next_action.goto_protected_page".equals(stringExtra)) {
            n.INSTANCE.h();
        }
    }

    public final void O6() {
        Intent intent = (Intent) getIntent().getParcelableExtra("page_intent");
        if (intent != null) {
            n nVar = n.INSTANCE;
            nVar.j(true);
            nVar.k(true);
            intent.addFlags(131072);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/gesture/ui/GestureGuardLogicUI", "doGotoProtectedPage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/walletlock/gesture/ui/GestureGuardLogicUI", "doGotoProtectedPage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            m2.j("MicroMsg.GestureGuardLogicUI", "Protected page's intent not found, finish myself only.", null);
        }
        finish();
    }

    public final void P6() {
        d0[] d0VarArr = this.f171280i;
        if (d0VarArr == null) {
        }
        d0 d0Var = d0VarArr[this.f171279h];
        int i16 = this.f171278g;
        if (i16 == 0) {
            setMMTitle(getString(R.string.frr));
            this.f171284p = false;
            d0Var.f444730c.setEnableInput(true);
            d0Var.f444730c.setOnPatternListener(this);
            if (!"next_action.goto_protected_page".equals(getIntent().getStringExtra("next_action"))) {
                d0Var.f444729b.setText(getString(R.string.frm));
            } else if (x8.K0(this.f171292x)) {
                d0Var.f444729b.setText(getString(R.string.frn));
            } else {
                d0Var.f444729b.setText(this.f171292x);
            }
            d0Var.f444729b.setTextColor(this.f171276e);
            if (d0Var.f444731d.getVisibility() != 0) {
                d0Var.f444731d.setVisibility(0);
                return;
            }
            return;
        }
        if (i16 == 1) {
            String stringExtra = getIntent().getStringExtra("next_action");
            if ("next_action.modify_pattern".equals(stringExtra)) {
                d0Var.f444730c.b();
                S6(1, true);
                this.f171278g = 16;
                P6();
                return;
            }
            if (!"next_action.switch_off_pattern".equals(stringExtra)) {
                if ("next_action.goto_protected_page".equals(stringExtra)) {
                    i.f436637a = SystemClock.elapsedRealtime();
                    O6();
                    m.c(this.f171293y, 1, 0);
                    return;
                }
                return;
            }
            List list = this.f171283o;
            a0 a0Var = new a0(this);
            U6(new zg4.i(this));
            l lVar = new l();
            lVar.f66574a = new nn4();
            lVar.f66575b = new on4();
            lVar.f66577d = 689;
            lVar.f66576c = "/cgi-bin/micromsg-bin/oppatternlock";
            lVar.f66588o = 2;
            o oVarA = lVar.a();
            nn4 nn4Var = (nn4) oVarA.f66620a.f66594a;
            nn4Var.f405830d = 3;
            nh5 nh5Var = new nh5();
            nh5Var.d(yg4.j.c(list));
            nn4Var.f405831e = nh5Var;
            c3.d(oVarA, new zg4.j(this, a0Var), false);
            return;
        }
        b bVar = b.Wrong;
        if (i16 == 2) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            i.i(jElapsedRealtime, 0L);
            int i17 = this.f171285q;
            r2 r2VarD = j1.u().d();
            if (r2VarD != null) {
                r2VarD.w(339972, Integer.valueOf(i17));
                r2VarD.i(true);
            }
            i.f436637a = -1L;
            if (this.f171285q == 5) {
                this.f171284p = true;
                i.h(jElapsedRealtime, 0L);
                d0Var.f444730c.b();
                d0Var.f444730c.setEnableInput(false);
                this.f171278g = 20;
                P6();
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.A = false;
                aVar.f198335s = String.format(getString(R.string.fr8), 10L);
                aVar.f198338v = c05.b.a(this).getString(R.string.fr4);
                aVar.E = new zg4.o(this);
                aVar.f198339w = c05.b.a(this).getString(R.string.fr3);
                aVar.F = new p(this);
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar.f198329m;
                if (a0Var2 != null) {
                    a0Var2.a(g0Var.f198412r);
                }
                g0Var.show();
            } else {
                d0Var.f444730c.setEnableInput(false);
                d0Var.f444730c.setDisplayMode(bVar);
                T6(String.format(getResources().getString(R.string.fre), Integer.valueOf(5 - this.f171285q)), new b0(this, d0Var));
            }
            String stringExtra2 = getIntent().getStringExtra("next_action");
            m2.j("MicroMsg.GestureGuardLogicUI", "nextAction: %s", stringExtra2);
            if ("next_action.goto_protected_page".equals(stringExtra2)) {
                if (this.f171285q == 5) {
                    m.c(this.f171293y, 1, 2);
                    return;
                } else {
                    m.c(this.f171293y, 1, 1);
                    return;
                }
            }
            return;
        }
        switch (i16) {
            case 16:
                String stringExtra3 = getIntent().getStringExtra("next_action");
                if ("next_action.modify_pattern".equals(stringExtra3)) {
                    setMMTitle(getString(R.string.frp));
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct.f59182d = 5L;
                    wCPaySaftyClickReportStruct.f59183e = 1L;
                    wCPaySaftyClickReportStruct.k();
                } else if ("next_action.switch_on_pattern".equals(stringExtra3)) {
                    setMMTitle(getString(R.string.frq));
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct2 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct2.f59182d = 4L;
                    wCPaySaftyClickReportStruct2.f59183e = 1L;
                    wCPaySaftyClickReportStruct2.k();
                } else {
                    setMMTitle(getString(R.string.frp));
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct3 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct3.f59182d = 5L;
                    wCPaySaftyClickReportStruct3.f59183e = 1L;
                    wCPaySaftyClickReportStruct3.k();
                }
                this.f171284p = false;
                d0Var.f444730c.setEnableInput(true);
                d0Var.f444730c.setOnPatternListener(this);
                d0Var.f444729b.setText(getString(R.string.frl));
                d0Var.f444729b.setTextColor(getResources().getColor(R.color.a0c));
                if (d0Var.f444731d.getVisibility() != 8) {
                    d0Var.f444731d.setVisibility(8);
                    break;
                }
                break;
            case 17:
                d0Var.f444729b.setText(getResources().getString(R.string.frj));
                d0Var.f444729b.setTextColor(this.f171276e);
                d0Var.f444730c.b();
                d0Var.f444730c.setEnableInput(true);
                if (d0Var.f444731d.getVisibility() != 8) {
                    d0Var.f444731d.setVisibility(8);
                    break;
                }
                break;
            case 18:
                String stringExtra4 = getIntent().getStringExtra("next_action");
                if (!"next_action.modify_pattern".equals(stringExtra4)) {
                    if (!"next_action.switch_on_pattern".equals(stringExtra4)) {
                        if ("next_action.goto_protected_page".equals(stringExtra4)) {
                            Q6(this.f171286r, this.f171282n, new x(this));
                            break;
                        }
                    } else {
                        Q6(this.f171286r, this.f171282n, new w(this));
                        break;
                    }
                } else if (!this.f171291w) {
                    List list2 = this.f171283o;
                    List list3 = this.f171282n;
                    v vVar = new v(this);
                    l lVar2 = new l();
                    U6(new g(this));
                    lVar2.f66574a = new nn4();
                    lVar2.f66575b = new on4();
                    lVar2.f66577d = 689;
                    lVar2.f66576c = "/cgi-bin/micromsg-bin/oppatternlock";
                    lVar2.f66588o = 2;
                    o oVarA2 = lVar2.a();
                    nn4 nn4Var2 = (nn4) oVarA2.f66620a.f66594a;
                    nn4Var2.f405830d = 1;
                    nh5 nh5Var2 = new nh5();
                    nh5Var2.d(yg4.j.c(list2));
                    nn4Var2.f405831e = nh5Var2;
                    nh5 nh5Var3 = new nh5();
                    nh5Var3.d(yg4.j.c(list3));
                    nn4Var2.f405832f = nh5Var3;
                    c3.d(oVarA2, new h(this, vVar), false);
                    break;
                } else {
                    this.f171291w = false;
                    Q6(this.f171286r, this.f171282n, new u(this));
                    break;
                }
                break;
            case 19:
                d0Var.f444730c.setEnableInput(false);
                d0Var.f444730c.setDisplayMode(bVar);
                T6(getResources().getString(R.string.frk), new z(this, d0Var));
                break;
            case 20:
                setMMTitle(getString(R.string.fro));
                setMMTitle(getString(R.string.frp));
                int i18 = this.f171293y;
                if (i18 == 1) {
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct4 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct4.f59182d = 8L;
                    wCPaySaftyClickReportStruct4.f59183e = 1L;
                    wCPaySaftyClickReportStruct4.k();
                } else if (i18 == 2) {
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct5 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct5.f59182d = 10L;
                    wCPaySaftyClickReportStruct5.f59183e = 1L;
                    wCPaySaftyClickReportStruct5.k();
                }
                this.f171284p = true;
                d0Var.f444730c.setEnableInput(false);
                d0Var.f444730c.setOnPatternListener(null);
                d0Var.f444729b.setText(String.format(getString(R.string.frh), Long.valueOf((long) Math.ceil((600 - (i.a().f436642b / 1000)) / 60.0d))));
                d0Var.f444729b.setTextColor(getResources().getColor(R.color.a31));
                break;
        }
    }

    public final void Q6(String str, List list, h3 h3Var) {
        U6(new c(this));
        if (str == null) {
            L6();
            if (h3Var != null) {
                h3Var.callback(3, -6, getString(R.string.frd), null, null);
                return;
            }
            return;
        }
        l lVar = new l();
        lVar.f66574a = new lb5();
        lVar.f66575b = new mb5();
        lVar.f66577d = j31.e.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/micromsg-bin/registernewpatternlock";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        lb5 lb5Var = (lb5) oVarA.f66620a.f66594a;
        nh5 nh5Var = new nh5();
        nh5Var.d(str.getBytes());
        lb5Var.f403931d = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(yg4.j.c(list));
        lb5Var.f403932e = nh5Var2;
        c3.d(oVarA, new d(this, h3Var), false);
    }

    public final void R6(int i16, int i17, String str) {
        m2.j("MicroMsg.GestureGuardLogicUI", "gesture finishWithResult", null);
        Intent intent = new Intent();
        intent.putExtra("key_err_code", i17);
        intent.putExtra("key_err_msg", str);
        setResult(i16, intent);
        finish();
        if (i17 == 4 || i17 == 0) {
            WalletLockProtectEvent walletLockProtectEvent = new WalletLockProtectEvent();
            int i18 = i17 == 4 ? 5 : 6;
            m10 m10Var = walletLockProtectEvent.f52301g;
            m10Var.f213567a = i18;
            m10Var.f213568b = this;
            walletLockProtectEvent.e();
        }
    }

    public final void S6(int i16, boolean z16) {
        int i17 = i16 - this.f171279h;
        if (i17 == 0) {
            return;
        }
        this.f171279h = i16;
        if (!z16) {
            this.f171287s.setInAnimation(null);
            this.f171287s.setOutAnimation(null);
        } else if (i17 > 0) {
            this.f171287s.setInAnimation(this, R.anim.ea);
            this.f171287s.setOutAnimation(this, R.anim.e6);
        } else {
            this.f171287s.setInAnimation(this, R.anim.e4);
            this.f171287s.setOutAnimation(this, R.anim.ed);
        }
        if (i17 <= 0) {
            while (i17 < 0) {
                this.f171287s.showPrevious();
                i17++;
            }
        } else {
            for (int i18 = 0; i18 < i17; i18++) {
                this.f171287s.showNext();
            }
        }
    }

    public final void T6(String str, c0 c0Var) {
        TextView textView = this.f171280i[this.f171279h].f444729b;
        textView.getText().toString();
        textView.setText(str);
        textView.setTextColor(this.f171277f);
        textView.startAnimation(this.f171281m);
        this.f171281m.setAnimationListener(new zg4.n(this, c0Var));
    }

    public final void U6(DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialog = this.f171289u;
        if (dialog == null) {
            this.f171289u = e1.P(this, "", getString(R.string.frg), false, false, onCancelListener);
        } else {
            dialog.show();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bl8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        hideVKB();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f171281m = AnimationUtils.loadAnimation(this, R.anim.du);
        this.f171276e = getResources().getColor(R.color.a0c);
        this.f171277f = getResources().getColor(R.color.a31);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("action");
        intent.getStringExtra("next_action");
        if ("action.switch_on_pattern".equals(stringExtra)) {
            this.f171278g = 16;
            S6(1, false);
        } else if ("action.verify_pattern".equals(stringExtra)) {
            if (yg4.j.f()) {
                this.f171284p = true;
                this.f171278g = 20;
            } else {
                this.f171284p = false;
                this.f171278g = 0;
            }
            S6(0, false);
        }
        setBackBtn(new k(this));
        m2.j("MicroMsg.GestureGuardLogicUI", String.format("GuestureGuardLogicUI, initView done, before doRestBehavior. mStatus=%d", Integer.valueOf(this.f171278g)), null);
        P6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1) {
            if (intent == null) {
                m2.e("MicroMsg.GestureGuardLogicUI", "hy: Intent data is null.", null);
                return;
            }
            int intExtra = intent.getIntExtra("key_err_code", 0);
            if (intExtra != 0) {
                if (intExtra == -1) {
                    co.a.makeText(this, getString(R.string.frb), 0).show();
                    return;
                }
                return;
            }
            this.f171286r = intent.getStringExtra("key_token");
            intent.getStringExtra("key_type");
            String stringExtra = getIntent().getStringExtra("next_action");
            if ("next_action.goto_protected_page".equals(stringExtra) || "next_action.modify_pattern".equals(stringExtra)) {
                if ("next_action.modify_pattern".equals(stringExtra)) {
                    this.f171291w = true;
                }
                this.f171290v = false;
                setBackBtn(null);
                setBackBtnVisible(false);
                this.f171278g = 16;
                S6(1, false);
            } else if ("next_action.switch_off_pattern".equals(stringExtra)) {
                String str = this.f171286r;
                t tVar = new t(this);
                U6(new zg4.l(this));
                if (str == null) {
                    L6();
                    tVar.callback(3, -6, getString(R.string.frd), null, null);
                } else {
                    l lVar = new l();
                    lVar.f66574a = new lb5();
                    lVar.f66575b = new mb5();
                    lVar.f66577d = j31.e.CTRL_INDEX;
                    lVar.f66576c = "/cgi-bin/micromsg-bin/registernewpatternlock";
                    lVar.f66588o = 2;
                    o oVarA = lVar.a();
                    lb5 lb5Var = (lb5) oVarA.f66620a.f66594a;
                    nh5 nh5Var = new nh5();
                    nh5Var.d(str.getBytes());
                    lb5Var.f403931d = nh5Var;
                    lb5Var.f403933f = 3;
                    c3.d(oVarA, new zg4.m(this, tVar), false);
                }
            } else {
                this.f171278g = 1;
            }
            P6();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/walletlock/gesture/ui/GestureGuardLogicUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.omq) {
            Intent intent = new Intent();
            intent.putExtra("action", "action.verify_paypwd");
            intent.putExtra("key_wallet_lock_type", 1);
            oq4.l.n(this, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent, 1001);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/walletlock/gesture/ui/GestureGuardLogicUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(R.anim.ea, R.anim.e6);
        Intent intent = getIntent();
        if (!a3.f181961b.equals(intent.getPackage()) || x8.K0(intent.getStringExtra("action")) || x8.K0(intent.getStringExtra("next_action"))) {
            m2.s("MicroMsg.GestureGuardLogicUI", "Intent started this activity has no valid action desc.", null);
            finish();
            return;
        }
        this.f171287s = new ViewFlipper(this);
        d0[] d0VarArr = {new d0(this), new d0(this), new d0(this)};
        this.f171280i = d0VarArr;
        for (int i16 = 0; i16 < 3; i16++) {
            d0 d0Var = d0VarArr[i16];
            this.f171287s.addView(d0Var.f444728a);
            d0Var.f444730c.setOnPatternListener(this);
            d0Var.f444731d.setOnClickListener(this);
        }
        setContentView(this.f171287s);
        this.f171286r = getIntent().getStringExtra("token");
        getIntent().getStringExtra("type");
        this.f171292x = getIntent().getStringExtra("verify_title");
        this.f171293y = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
        if ("next_action.goto_protected_page".equals(getIntent().getStringExtra("next_action"))) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m.f171340a = jCurrentTimeMillis;
            m2.j("MicroMsg.WalletLockReportManager", "wallet lock report create session: %d", Long.valueOf(jCurrentTimeMillis));
        }
        initView();
        getWindow().addFlags(8192);
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.c0.clicfg_android_revert_overlay_hidden, false) || Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            if (u3.j.a(getContext(), "android.permission.HIDE_OVERLAY_WINDOWS") == 0) {
                getWindow().setHideOverlayWindows(true);
            } else {
                m2.j("MicroMsg.GestureGuardLogicUI", "no permission", null);
                f.INSTANCE.kvStat(28867, "100");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.GestureGuardLogicUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.f171289u;
        if (dialog != null && dialog.isShowing()) {
            this.f171289u.dismiss();
        }
        ViewFlipper viewFlipper = this.f171287s;
        if (viewFlipper != null) {
            viewFlipper.removeAllViews();
            this.f171287s = null;
        }
        int i16 = 0;
        while (true) {
            d0[] d0VarArr = this.f171280i;
            if (i16 >= d0VarArr.length) {
                this.f171280i = null;
                return;
            }
            d0 d0Var = d0VarArr[i16];
            d0Var.f444730c.setOnClickListener(null);
            d0Var.f444731d.setOnClickListener(null);
            d0Var.f444728a = null;
            d0Var.f444729b = null;
            d0Var.f444730c = null;
            d0Var.f444731d = null;
            this.f171280i[i16] = null;
            i16++;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        if (M6()) {
            return false;
        }
        R6(0, 4, "user cancel when setting gesture");
        return false;
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternCleared(PatternLockView patternLockView) {
        patternLockView.setDisplayMode(b.Correct);
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternCompleted(PatternLockView patternLockView, List list) {
        int i16 = this.f171278g;
        boolean zEquals = true;
        if (i16 == 16) {
            if (list.size() < 4) {
                patternLockView.setEnableInput(false);
                patternLockView.setDisplayMode(b.Wrong);
                T6(String.format(getString(R.string.frf), 4), new zg4.a(this, patternLockView));
                return;
            } else {
                this.f171282n = list;
                patternLockView.b();
                this.f171278g = 17;
                S6(2, true);
                P6();
                return;
            }
        }
        if (i16 != 0) {
            if (i16 == 17) {
                if (this.f171282n.equals(list)) {
                    patternLockView.b();
                    this.f171284p = false;
                    this.f171285q = 0;
                    i.g();
                    i.e();
                    i.f();
                    i.f436637a = -1L;
                    this.f171278g = 18;
                } else {
                    this.f171278g = 19;
                }
                P6();
                return;
            }
            return;
        }
        zg4.b bVar = new zg4.b(this, list);
        xt4 xt4VarC = i.c();
        wt4 wt4VarB = i.b();
        g0.INSTANCE.c(11453, new Object[0]);
        U6(new zg4.e(this));
        boolean zJ = yg4.j.j(xt4VarC);
        boolean zI = yg4.j.i(wt4VarB);
        boolean z16 = !zI || (zJ && wt4VarB.f413717e < xt4VarC.f414633d);
        m2.j("MicroMsg.GestureGuardLogicUI", String.format("isInfoValid:%b, isBuffValid:%b, verify by server:%b", Boolean.valueOf(zJ), Boolean.valueOf(zI), Boolean.valueOf(z16)), null);
        if (!z16) {
            L6();
            wt4 wt4VarB2 = i.b();
            if (wt4VarB2 != null) {
                zEquals = new String(wt4VarB2.f413718f.f405660f.f181696a).equals(rj.k.g((new rj.v(j1.b().h()).longValue() + '_' + new String(yg4.j.c(list))).getBytes()));
            }
            if (zEquals) {
                bVar.callback(3, 0, null, null, null);
                return;
            } else {
                bVar.callback(3, -3, null, null, null);
                return;
            }
        }
        l lVar = new l();
        lVar.f66574a = new nn4();
        lVar.f66575b = new on4();
        lVar.f66577d = 689;
        lVar.f66576c = "/cgi-bin/micromsg-bin/oppatternlock";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        nn4 nn4Var = (nn4) oVarA.f66620a.f66594a;
        nn4Var.f405830d = 2;
        nh5 nh5Var = new nh5();
        nh5Var.d(yg4.j.c(list));
        nn4Var.f405831e = nh5Var;
        c3.d(oVarA, new zg4.f(this, bVar), false);
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternGestureNodeJoin(PatternLockView patternLockView, List list) {
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternStart(PatternLockView patternLockView) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f171278g == 0) {
            if (!yg4.j.e()) {
                this.f171285q = 0;
                return;
            }
            int iD = i.d();
            this.f171285q = iD;
            if (iD == -1) {
                this.f171285q = 0;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        PatternLockView patternLockView = this.f171280i[this.f171279h].f444730c;
        if (patternLockView != null) {
            patternLockView.setEnableInput(z16 && !this.f171284p);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(yg4.e.class);
    }
}
