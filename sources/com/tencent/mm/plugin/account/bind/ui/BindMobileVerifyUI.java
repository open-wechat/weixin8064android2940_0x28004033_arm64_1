package com.tencent.mm.plugin.account.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.UpdateLocalVerifySwitchEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.BindWordingContent;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.widget.dialog.r3;
import cv0.c;
import dl.wz;
import nt0.w1;
import nz0.i;
import oq4.l;
import org.chromium.net.NetError;
import qz0.r2;
import qz0.t2;
import qz0.u2;
import qz0.v2;
import qz0.w2;
import rg0.j1;
import rz0.d1;
import tl.a;
import tw4.e1;
import ur.d;
import vr.v1;
import yz0.e;

/* loaded from: classes7.dex */
public class BindMobileVerifyUI extends MMWizardActivity implements u0 {

    /* renamed from: f */
    public EditText f68818f;

    /* renamed from: g */
    public String f68819g;

    /* renamed from: i */
    public TextView f68821i;

    /* renamed from: m */
    public TextView f68822m;

    /* renamed from: n */
    public Button f68823n;

    /* renamed from: p */
    public int f68825p;

    /* renamed from: q */
    public e4 f68826q;

    /* renamed from: r */
    public BindWordingContent f68827r;

    /* renamed from: s */
    public int f68828s;

    /* renamed from: t */
    public boolean f68829t;

    /* renamed from: u */
    public boolean f68830u;

    /* renamed from: h */
    public r3 f68820h = null;

    /* renamed from: o */
    public Integer f68824o = 15;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ke;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68819g = (String) j1.u().d().l(4097, null);
        this.f68818f = (EditText) findViewById(R.id.aid);
        this.f68821i = (TextView) findViewById(R.id.aic);
        this.f68822m = (TextView) findViewById(R.id.ai8);
        Button button = (Button) findViewById(R.id.aia);
        String str = this.f68819g;
        if (str == null || str.equals("")) {
            this.f68819g = (String) j1.u().d().l(6, null);
        }
        String str2 = this.f68819g;
        if (str2 != null && str2.length() > 0) {
            this.f68821i.setVisibility(0);
            this.f68821i.setText(this.f68819g);
        }
        this.f68818f.setFilters(new InputFilter[]{new r2(this)});
        this.f68823n = (Button) findViewById(R.id.aif);
        button.setVisibility(8);
        this.f68822m.setText(getResources().getQuantityString(R.plurals.v, this.f68824o.intValue(), this.f68824o));
        if (this.f68826q == null) {
            e4 e4Var = new e4(Looper.getMainLooper(), (d4) new w2(this), true);
            this.f68826q = e4Var;
            e4Var.c(1000L, 1000L);
        }
        addTextOptionMenu(0, getString(R.string.ww), new t2(this));
        setBackBtn(new u2(this));
        this.f68823n.setVisibility(c.b(this.f68819g) ? 0 : 8);
        this.f68823n.setOnClickListener(new v2(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(132, this);
        setMMTitle(R.string.ah4);
        this.f68827r = (BindWordingContent) getIntent().getParcelableExtra("kstyle_bind_wording");
        this.f68828s = getIntent().getIntExtra("kstyle_bind_recommend_show", 0);
        this.f68829t = getIntent().getBooleanExtra("Kfind_friend_by_mobile_flag", false);
        this.f68830u = getIntent().getBooleanExtra("Krecom_friends_by_mobile_flag", false);
        this.f68825p = getIntent().getIntExtra("bind_scene", 0);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(132, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6(1);
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.BindMobileVerifyUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        d1 d1Var = (d1) n1Var;
        if (d1Var.L() != 2) {
            return;
        }
        r3 r3Var = this.f68820h;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f68820h = null;
        }
        boolean z16 = true;
        if (i16 != 0 || i17 != 0) {
            ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
            if (!ic.a(this, i16, i17, str, 4)) {
                if (i17 == -214) {
                    a aVarB = a.b(str);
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
                        case -33:
                            e1.m(this, R.string.ahi, R.string.aho, null);
                            break;
                        case NetError.ERR_BLOCKED_BY_ORB /* -32 */:
                            e1.m(this, R.string.ahj, R.string.aho, null);
                            break;
                        default:
                            z16 = false;
                            break;
                    }
                } else {
                    co.a.makeText(this, R.string.ag6, 0).show();
                }
            }
            if (z16) {
                return;
            }
            ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
            if (ic.a(this, i16, i17, str, 4)) {
                return;
            }
            co.a.makeText(this, getString(R.string.ahh, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
            return;
        }
        if (d1Var.L() == 2) {
            int i18 = this.f68825p;
            if (i18 == 1) {
                if (!((w1.p() & 16384) != 0)) {
                    UpdateLocalVerifySwitchEvent updateLocalVerifySwitchEvent = new UpdateLocalVerifySwitchEvent();
                    wz wzVar = updateLocalVerifySwitchEvent.f52259g;
                    wzVar.f214512a = true;
                    wzVar.f214513b = true;
                    updateLocalVerifySwitchEvent.e();
                }
                N6(1);
                Intent intent = new Intent();
                intent.addFlags(67108864);
                ((d) ((v1) n0.c(v1.class))).f375172d.getClass();
                l.j(this, "account", ".security.ui.MySafeDeviceListUI", intent, null);
                return;
            }
            if (i18 == 6) {
                BindMobileStatusUI.Q6(this, !this.f68829t, !this.f68830u);
                L6(-1);
                return;
            }
            if (i18 == 0 || i18 == 3) {
                ((i) ((e) n0.c(e.class))).getClass();
                yy0.e.a(yy0.e.f440397b);
            }
            Intent intent2 = new Intent(this, (Class<?>) BindMobileStatusUI.class);
            intent2.putExtra("kstyle_bind_wording", this.f68827r);
            intent2.putExtra("kstyle_bind_recommend_show", this.f68828s);
            intent2.putExtra("Kfind_friend_by_mobile_flag", this.f68829t);
            intent2.putExtra("Krecom_friends_by_mobile_flag", this.f68830u);
            intent2.putExtra("bind_scene", this.f68825p);
            MMWizardActivity.O6(this, intent2);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        e4 e4Var = this.f68826q;
        if (e4Var != null && !e4Var.e()) {
            this.f68826q.d();
        }
        this.f68826q = null;
        super.onStop();
    }
}
