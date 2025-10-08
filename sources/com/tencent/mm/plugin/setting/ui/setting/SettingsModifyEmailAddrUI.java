package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import wq4.yz;

/* loaded from: classes6.dex */
public class SettingsModifyEmailAddrUI extends MMActivity implements com.tencent.mm.modelbase.u0, ht4.x0 {

    /* renamed from: r */
    public static final /* synthetic */ int f151140r = 0;

    /* renamed from: e */
    public ProgressDialog f151141e;

    /* renamed from: f */
    public EditText f151142f;

    /* renamed from: g */
    public String f151143g;

    /* renamed from: h */
    public String f151144h;

    /* renamed from: i */
    public TextView f151145i;

    /* renamed from: m */
    public TextView f151146m;

    /* renamed from: n */
    public String f151147n = null;

    /* renamed from: o */
    public boolean f151148o;

    /* renamed from: p */
    public boolean f151149p;

    /* renamed from: q */
    public boolean f151150q;

    public final void K6() {
        this.f151145i.setVisibility(8);
        this.f151145i.setText(getString(R.string.j0b));
        this.f151146m.setText(getString(R.string.it6));
        this.f151146m.setTextColor(getResources().getColor(R.color.bj));
        this.f151142f.setEnabled(true);
        this.f151142f.setFilters(new InputFilter[]{new ph(this)});
        addTextOptionMenu(0, getString(R.string.y6), new rh(this));
    }

    public final void L6() {
        if (this.f151148o) {
            this.f151145i.setVisibility(0);
            this.f151145i.setText(getString(R.string.j0b));
            this.f151146m.setText(getString(R.string.it6));
            this.f151146m.setTextColor(getResources().getColor(R.color.bj));
            this.f151142f.setEnabled(false);
            this.f151142f.setFilters(new InputFilter[]{new ih(this)});
            this.f151145i.setOnClickListener(new kh(this));
            hideVKB(this.f151142f);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f151143g)) {
            K6();
            return;
        }
        this.f151145i.setVisibility(0);
        this.f151145i.setText(getString(R.string.in8));
        this.f151146m.setText(getString(R.string.ija));
        this.f151146m.setTextColor(getResources().getColor(R.color.a2y));
        this.f151142f.setEnabled(false);
        this.f151142f.setFilters(new InputFilter[]{new lh(this)});
        this.f151145i.setOnClickListener(new nh(this));
        addTextOptionMenu(0, getString(R.string.te), new oh(this));
        hideVKB(this.f151142f);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        boolean z16 = false;
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
        if (y0Var != rg0.j1.u().d() || iO1 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.SettingsModifyEmailAddrUI", "onNotifyChange error obj:%d stg:%s", Integer.valueOf(iO1), y0Var);
            return;
        }
        Integer num = (Integer) rg0.j1.u().d().l(7, null);
        this.f151143g = (String) rg0.j1.u().d().l(5, null);
        if (num != null && (num.intValue() & 2) != 0) {
            z16 = true;
        }
        this.f151148o = z16;
        this.f151150q = z16;
        if (this.f151149p) {
            L6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.it5);
        this.f151142f = (EditText) findViewById(R.id.mq0);
        this.f151145i = (TextView) findViewById(R.id.orx);
        this.f151146m = (TextView) findViewById(R.id.jpr);
        String str = (String) rg0.j1.u().d().l(5, null);
        this.f151143g = str;
        this.f151142f.setText(str);
        Integer num = (Integer) rg0.j1.u().d().l(7, null);
        this.f151148o = (num == null || (num.intValue() & 2) == 0) ? false : true;
        setBackBtn(new yg(this));
        this.f151149p = true;
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsModifyEmailAddrUI", "summerunbind REQUEST_CODE_SET_PSW ok and start NetSceneCheckUnBind again oldEmail: " + this.f151143g + " newEmail: " + this.f151144h, null);
            rg0.j1.d().g(new rz0.e1(4));
            this.f151141e = tw4.e1.P(this, getString(R.string.yv), getString(R.string.irw), true, true, new hh(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        rg0.j1.d().a(138, this);
        rg0.j1.d().a(254, this);
        rg0.j1.d().a(256, this);
        rg0.j1.d().a(108, this);
        rg0.j1.d().a(255, this);
        rg0.j1.u().d().a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(138, this);
        rg0.j1.d().s(254, this);
        rg0.j1.d().s(256, this);
        rg0.j1.d().s(108, this);
        rg0.j1.d().s(255, this);
        rg0.j1.u().d().e(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        hideVKB();
        finish();
        if (this.f151150q) {
            setResult(-1);
            return true;
        }
        setResult(0);
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsModifyEmailAddrUI", "onSceneEnd: sceneType = " + n1Var.getType() + " errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f151141e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f151141e = null;
        }
        qo4.q1 q1VarA = hp3.g.a();
        AppCompatActivity context = getContext();
        ((com.tencent.mm.app.f7) q1VarA).getClass();
        if (com.tencent.mm.ui.ic.a(context, i16, i17, str, 4)) {
            return;
        }
        if (n1Var.getType() == 254) {
            if (i16 == 0 && i17 == 0) {
                rz0.e1 e1Var = (rz0.e1) n1Var;
                this.f151147n = ((yz) e1Var.f350923e.f66621b.f66604a).f415657e;
                e1Var.K();
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f151147n)) {
                    rg0.j1.d().g(new com.tencent.mm.modelsimple.w0(2));
                    return;
                } else {
                    rg0.j1.d().g(new vz0.a0(2, this.f151142f.getText().toString().trim()));
                    return;
                }
            }
            ProgressDialog progressDialog2 = this.f151141e;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
                this.f151141e = null;
            }
            if (i17 == -3) {
                tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new sh(this), new og(this));
                return;
            }
            if (i17 == -82) {
                tw4.e1.m(this, R.string.inx, R.string.yv, new pg(this));
                return;
            }
            if (i17 == -83) {
                tw4.e1.m(this, R.string.inu, R.string.yv, new qg(this));
                return;
            } else if (i17 == -84) {
                tw4.e1.m(this, R.string.inv, R.string.yv, new rg(this));
                return;
            } else {
                if (i17 == -85) {
                    tw4.e1.m(this, R.string.inq, R.string.yv, new sg(this));
                    return;
                }
                return;
            }
        }
        if (n1Var.getType() != 256) {
            if (n1Var.getType() == 138) {
                return;
            }
            if (n1Var.getType() == 108) {
                ProgressDialog progressDialog3 = this.f151141e;
                if (progressDialog3 != null) {
                    progressDialog3.dismiss();
                    this.f151141e = null;
                }
                if (i16 == 0 && i17 == 0) {
                    tw4.e1.m(getContext(), R.string.iqc, R.string.yv, new dh(this));
                    return;
                } else {
                    tw4.e1.s(getContext(), getString(R.string.iqb, Integer.valueOf(i16), Integer.valueOf(i17)), getString(R.string.yv), new eh(this));
                    return;
                }
            }
            if (n1Var.getType() == 255) {
                if (i17 == 0) {
                    rg0.j1.d().g(new vz0.a0(2, this.f151142f.getText().toString().trim()));
                    return;
                }
                ProgressDialog progressDialog4 = this.f151141e;
                if (progressDialog4 != null) {
                    progressDialog4.dismiss();
                    this.f151141e = null;
                }
                tw4.e1.B(getContext(), getString(R.string.j0f), null, getString(R.string.j0g), getString(R.string.j0e), true, new fh(this), new gh(this));
                return;
            }
            return;
        }
        ((com.tencent.mm.app.f7) hp3.g.a()).Ca();
        com.tencent.mm.protobuf.f fVar = ((vz0.a0) n1Var).f387222e.f66620a.f66594a;
        if (((wq4.lg) fVar).f404036d != 1) {
            if (((wq4.lg) fVar).f404036d == 2) {
                ProgressDialog progressDialog5 = this.f151141e;
                if (progressDialog5 != null) {
                    progressDialog5.dismiss();
                    this.f151141e = null;
                }
                if (i16 == 0 && i17 == 0) {
                    rg0.j1.u().d().w(7, Integer.valueOf(((Integer) rg0.j1.u().d().l(7, null)).intValue() | 2));
                    if (com.tencent.mm.sdk.platformtools.x8.K0(this.f151147n)) {
                        tw4.e1.m(getContext(), R.string.inr, R.string.yv, new ch(this));
                        return;
                    } else {
                        tw4.e1.x(getContext(), this.f151147n, "", getString(R.string.vj), new bh(this));
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i16 == 0 && i17 == 0) {
            tw4.e1.m(getContext(), R.string.iqc, R.string.yv, new tg(this));
            return;
        }
        ProgressDialog progressDialog6 = this.f151141e;
        if (progressDialog6 != null) {
            progressDialog6.dismiss();
            this.f151141e = null;
        }
        if (i17 == -82) {
            tw4.e1.m(this, R.string.inx, R.string.yv, new ug(this));
            return;
        }
        if (i17 == -83) {
            tw4.e1.m(this, R.string.inu, R.string.yv, new vg(this));
            return;
        }
        if (i17 == -84) {
            tw4.e1.m(this, R.string.inv, R.string.yv, new wg(this));
            return;
        }
        if (i17 == -85) {
            tw4.e1.m(this, R.string.inq, R.string.yv, new xg(this));
        } else if (i17 == -86) {
            tw4.e1.m(this, R.string.iny, R.string.yv, new zg(this));
        } else {
            tw4.e1.s(getContext(), getString(R.string.iqb, Integer.valueOf(i16), Integer.valueOf(i17)), getString(R.string.yv), new ah(this));
        }
    }
}
