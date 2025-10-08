package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.vf;
import com.tencent.mm.ui.widget.dialog.r3;
import cv0.a;
import cv0.b;
import dr.h0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import nz0.i;
import qo4.q1;
import qz0.a1;
import qz0.b1;
import qz0.c1;
import qz0.d1;
import qz0.g1;
import qz0.h1;
import qz0.i0;
import qz0.j0;
import qz0.k0;
import qz0.l0;
import qz0.m0;
import qz0.o0;
import qz0.q0;
import qz0.r0;
import qz0.s0;
import qz0.t0;
import qz0.v0;
import qz0.x0;
import qz0.y0;
import qz0.z0;
import rg0.j1;
import rz0.e1;
import rz0.p0;
import sz0.l1;
import sz0.m1;
import ur.d;
import vr.v1;
import wq4.yz;
import yy0.i1;
import yz0.e;

/* loaded from: classes7.dex */
public class BindMContactIntroUI extends MMWizardActivity implements u0 {

    /* renamed from: x */
    public static final /* synthetic */ int f68734x = 0;

    /* renamed from: f */
    public TextView f68735f;

    /* renamed from: g */
    public TextView f68736g;

    /* renamed from: h */
    public TextView f68737h;

    /* renamed from: i */
    public TextView f68738i;

    /* renamed from: m */
    public Button f68739m;

    /* renamed from: n */
    public Button f68740n;

    /* renamed from: o */
    public h0 f68741o;

    /* renamed from: p */
    public String f68742p;

    /* renamed from: r */
    public m1 f68744r;

    /* renamed from: v */
    public int f68748v;

    /* renamed from: q */
    public r3 f68743q = null;

    /* renamed from: s */
    public String f68745s = null;

    /* renamed from: t */
    public boolean f68746t = false;

    /* renamed from: u */
    public boolean f68747u = false;

    /* renamed from: w */
    public int f68749w = 0;

    public final void Q6(boolean z16) {
        a aVarA;
        Intent intent = new Intent(this, (Class<?>) BindMContactUI.class);
        if (z16) {
            intent.putExtra("bind_scene", 3);
        } else {
            intent.putExtra("bind_scene", 0);
        }
        T6(intent);
        String simCountryIso = ((TelephonyManager) getSystemService("phone")).getSimCountryIso();
        if (!x8.K0(simCountryIso) && (aVarA = b.a(simCountryIso)) != null) {
            intent.putExtra("country_name", aVarA.f206380c);
            intent.putExtra("couttry_code", aVarA.f206379b);
        }
        MMWizardActivity.O6(this, intent);
    }

    public void R6() {
        hideVKB();
        setResult(0, getIntent());
        if (this.f68748v != 2) {
            M6();
        } else {
            K6();
            finish();
        }
    }

    public void S6() {
        int iOrdinal = this.f68741o.ordinal();
        if (iOrdinal == 0) {
            Q6(false);
            return;
        }
        if (iOrdinal == 1) {
            String str = this.f68742p;
            m2.j("MicroMsg.BindMContactIntroUI", "bindBy sms %s", str);
            if (this.f68744r == null) {
                this.f68744r = new m1(l1.BINDMOBILE, this, new qz0.l1(this, str));
            }
            m1 m1Var = this.f68744r;
            int i16 = this.f68748v;
            m1Var.f359759n = i16 == 0 || i16 == 3;
            m1Var.d(str);
            return;
        }
        if (iOrdinal == 2) {
            Intent intent = new Intent(this, (Class<?>) MobileFriendUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/bind/ui/BindMContactIntroUI", "onClickMainButton", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactIntroUI", "onClickMainButton", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        p0.j(false);
        e eVar = (e) n0.c(e.class);
        z0 z0Var = new z0(this);
        int i17 = this.f68749w;
        ((i) eVar).getClass();
        i1.b(this, z0Var, true, i17);
    }

    public void T6(Intent intent) {
    }

    public final void U6(int i16) {
        TextView textView = this.f68738i;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        String strA = vf.a(this.f68742p);
        this.f68735f.setText(String.format(getString(i16), strA));
        TextView textView2 = this.f68738i;
        if (textView2 != null) {
            textView2.setVisibility(0);
            this.f68738i.setOnClickListener(new qz0.i1(this, i16, strA));
        }
    }

    public void V6() {
        int iOrdinal = this.f68741o.ordinal();
        if (iOrdinal == 0) {
            showOptionMenu(1, false);
            this.f68737h.setVisibility(0);
            TextView textView = this.f68736g;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f68738i;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            this.f68740n.setVisibility(8);
            this.f68735f.setText(getString(R.string.agk));
            this.f68737h.setText(getString(R.string.agj));
            this.f68739m.setText(R.string.afs);
            return;
        }
        if (iOrdinal == 1) {
            showOptionMenu(1, false);
            this.f68737h.setVisibility(8);
            TextView textView3 = this.f68736g;
            if (textView3 != null) {
                textView3.setVisibility(0);
                this.f68736g.setText(R.string.ahb);
            }
            this.f68740n.setVisibility(0);
            U6(R.string.agq);
            this.f68739m.setText(R.string.ahf);
            this.f68740n.setText(R.string.ag2);
            this.f68740n.setTextColor(getResources().getColor(R.color.ac));
            return;
        }
        if (iOrdinal == 2) {
            showOptionMenu(1, true);
            this.f68737h.setVisibility(0);
            TextView textView4 = this.f68736g;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            this.f68740n.setVisibility(0);
            U6(R.string.ahl);
            this.f68737h.setText(R.string.afy);
            this.f68739m.setText(R.string.age);
            this.f68740n.setText(R.string.ag0);
            this.f68740n.post(new h1(this));
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        showOptionMenu(1, true);
        this.f68737h.setVisibility(0);
        TextView textView5 = this.f68736g;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        this.f68740n.setVisibility(0);
        U6(R.string.ahl);
        this.f68737h.setText(R.string.ahc);
        this.f68739m.setText(R.string.ahd);
        this.f68740n.setText(R.string.ag0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.kc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68748v = getIntent().getIntExtra("bind_scene", 0);
        this.f68746t = getIntent().getBooleanExtra("KEnterFromBanner", false);
        this.f68749w = getIntent().getIntExtra("key_upload_scene", 0);
        h0 h0VarB = p0.b();
        this.f68741o = h0VarB;
        Objects.toString(h0VarB);
        String str = (String) j1.u().d().l(6, null);
        this.f68742p = str;
        if (str == null || str.equals("")) {
            this.f68742p = (String) j1.u().d().l(4097, null);
        }
        this.f68735f = (TextView) findViewById(R.id.moa);
        this.f68736g = (TextView) findViewById(R.id.mo_);
        this.f68737h = (TextView) findViewById(R.id.mo9);
        this.f68738i = (TextView) findViewById(R.id.ci9);
        this.f68739m = (Button) findViewById(R.id.mo8);
        this.f68740n = (Button) findViewById(R.id.moc);
        this.f68739m.setOnClickListener(new r0(this));
        this.f68740n.setOnClickListener(new b1(this));
        if (getIntent().getBooleanExtra("skip", false)) {
            addTextOptionMenu(0, getString(R.string.vm), new c1(this));
        } else {
            setBackBtn(new d1(this), this.f68749w == 9 ? R.raw.actionbar_icon_close_black : 0);
        }
        h0 h0Var = this.f68741o;
        if (h0Var == h0.SUCC_UNLOAD || h0Var == h0.SUCC) {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ShowUnbindPhone");
            int iD1 = !x8.K0(strD) ? x8.D1(strD, 0) : 2;
            if (iD1 != 0) {
                addIconOptionMenu(1, R.raw.icons_outlined_more, new g1(this, iD1));
            }
        }
        V6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            m2.j("MicroMsg.BindMContactIntroUI", "summerunbind REQUEST_CODE_SET_PSW ok and start NetSceneCheckUnBind again mobile: " + this.f68742p, null);
            j1.d().g(new e1(2));
            this.f68743q = tw4.e1.P(this, getString(R.string.yv), getString(R.string.vx), true, true, new a1(this));
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(255, this);
        j1.d().a(254, this);
        setActionbarColor(getContext().getResources().getColor(R.color.c));
        hideActionbarLine();
        setNavigationbarColor(getContext().getResources().getColor(R.color.c));
        setMMTitle(R.string.ah3);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(255, this);
        j1.d().s(254, this);
        m1 m1Var = this.f68744r;
        if (m1Var != null) {
            m1Var.b();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        R6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initView();
        j1.d().a(132, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16;
        m2.j("MicroMsg.BindMContactIntroUI", "summerunbind onSceneEnd type: " + n1Var.getType() + " errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() == 132 && i16 == 0 && i17 == 0) {
            r3 r3Var = this.f68743q;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f68743q = null;
            }
            if (((rz0.d1) n1Var).L() == 3) {
                ((e) n0.c(e.class)).getClass();
                if (x8.K0(this.f68745s)) {
                    MMWizardActivity.O6(this, new Intent(this, (Class<?>) BindMContactStatusUI.class));
                    return;
                } else {
                    tw4.e1.x(this, this.f68745s, "", getString(R.string.vj), new qz0.h0(this));
                    return;
                }
            }
            return;
        }
        ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
        if (ic.a(this, i16, i17, str, 4)) {
            z16 = true;
        } else {
            if (i17 == -214) {
                tl.a aVarB = tl.a.b(str);
                if (aVarB != null) {
                    aVarB.c(this, null, null);
                }
            } else if (i17 == -43) {
                co.a.makeText(this, R.string.ag4, 0).show();
            } else if (i17 != -41) {
                switch (i17) {
                    case -36:
                        co.a.makeText(this, R.string.ag9, 0).show();
                        break;
                    case -35:
                        co.a.makeText(this, R.string.ag5, 0).show();
                        break;
                    case -34:
                        co.a.makeText(this, R.string.ag7, 0).show();
                        break;
                    default:
                        z16 = false;
                        break;
                }
            } else {
                co.a.makeText(this, R.string.ag6, 0).show();
            }
            z16 = true;
        }
        if (z16) {
            r3 r3Var2 = this.f68743q;
            if (r3Var2 != null) {
                r3Var2.dismiss();
                this.f68743q = null;
                return;
            }
            return;
        }
        if (n1Var.getType() == 254) {
            r3 r3Var3 = this.f68743q;
            if (r3Var3 != null) {
                r3Var3.dismiss();
                this.f68743q = null;
            }
            if (i16 == 0 && i17 == 0) {
                String str2 = ((yz) ((e1) n1Var).f350923e.f66621b.f66604a).f415657e;
                this.f68745s = str2;
                if (x8.K0(str2)) {
                    j1.d().g(new w0(2));
                    return;
                } else {
                    rz0.d1 d1Var = new rz0.d1(this.f68742p, 3, "", 0, "", "");
                    j1.d().g(d1Var);
                    this.f68743q = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.aha), true, true, new i0(this, d1Var));
                    return;
                }
            }
            if (i17 == -3) {
                tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new j0(this), new k0(this));
            } else if (i17 == -81) {
                tw4.e1.m(this, R.string.inw, R.string.yv, new l0(this));
            } else if (i17 == -82) {
                tw4.e1.m(this, R.string.inx, R.string.yv, new m0(this));
            } else if (i17 == -83) {
                tw4.e1.m(this, R.string.inu, R.string.yv, new qz0.n0(this));
            } else if (i17 == -84) {
                tw4.e1.m(this, R.string.inv, R.string.yv, new o0(this));
            } else if (i17 == -85) {
                tw4.e1.m(this, R.string.ins, R.string.yv, new qz0.p0(this));
            } else if (i17 == -86) {
                tw4.e1.m(this, R.string.iny, R.string.yv, new q0(this));
            }
        }
        if (n1Var.getType() == 255) {
            r3 r3Var4 = this.f68743q;
            if (r3Var4 != null) {
                r3Var4.dismiss();
                this.f68743q = null;
            }
            if (i17 == 0) {
                rz0.d1 d1Var2 = new rz0.d1(this.f68742p, 3, "", 0, "", "");
                j1.d().g(d1Var2);
                this.f68743q = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.aha), true, true, new s0(this, d1Var2));
            } else {
                m2.j("MicroMsg.BindMContactIntroUI", "summerunbind old err_password", null);
                tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new t0(this), new qz0.u0(this));
            }
        }
        if (n1Var.getType() == 132) {
            r3 r3Var5 = this.f68743q;
            if (r3Var5 != null) {
                r3Var5.dismiss();
                this.f68743q = null;
            }
            if (((rz0.d1) n1Var).L() == 3) {
                if (i17 == -82) {
                    tw4.e1.m(this, R.string.inx, R.string.yv, new v0(this));
                    return;
                }
                if (i17 == -83) {
                    tw4.e1.m(this, R.string.inu, R.string.yv, new qz0.w0(this));
                    return;
                }
                if (i17 == -84) {
                    tw4.e1.m(this, R.string.inv, R.string.yv, new x0(this));
                    return;
                }
                if (i17 == -85) {
                    tw4.e1.m(this, R.string.ins, R.string.yv, new y0(this));
                    return;
                }
                q1 q1VarAa = ((d) ((v1) n0.c(v1.class))).aa();
                AppCompatActivity context = getContext();
                ((f7) q1VarAa).getClass();
                if (ic.a(context, i16, i17, str, 4)) {
                    return;
                }
                co.a.makeText(this, getString(R.string.ah8, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        j1.d().s(132, this);
        super.onStop();
    }
}
