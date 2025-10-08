package com.tencent.mm.plugin.qqmail.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import bh3.d3;
import bh3.e3;
import bh3.f3;
import bh3.g3;
import bh3.h3;
import bh3.i3;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import nt0.w1;
import rg0.j1;
import tw4.a;
import tw4.e1;
import xg3.c0;
import xg3.f;

@a(3)
/* loaded from: classes7.dex */
public class PrepareBindXMailUI extends MMActivity implements u0 {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f145700q = 0;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f145701e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f145702f;

    /* renamed from: g, reason: collision with root package name */
    public Button f145703g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f145704h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f145705i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressDialog f145706m;

    /* renamed from: n, reason: collision with root package name */
    public String f145707n;

    /* renamed from: o, reason: collision with root package name */
    public String f145708o;

    /* renamed from: p, reason: collision with root package name */
    public String f145709p;

    public static void K6(PrepareBindXMailUI prepareBindXMailUI) {
        j1.d().g(new c0(2, prepareBindXMailUI.f145707n, "", "", ""));
        prepareBindXMailUI.f145706m = e1.P(prepareBindXMailUI, "", prepareBindXMailUI.getString(R.string.f46576zq), false, false, null);
    }

    public final void L6(String str, String str2, String str3, String str4) {
        j1.d().g(new c0(3, str, str2, str3, str4));
        this.f145706m = e1.P(this, "", getString(R.string.f46576zq), false, false, null);
    }

    public final void M6(String str, String str2, String str3) {
        View viewInflate = View.inflate(this, R.layout.f45447cj3, null);
        e1.p(this, getString(R.string.f46941bg0), viewInflate, new g3(this, (EditText) viewInflate.findViewById(R.id.mgd), str, str2, str3));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c_t;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        showMMLogo();
        getSupportActionBar().o();
        getController().W0(this, getContext().getResources().getColor(R.color.aaw));
        this.f145701e = (ImageView) findViewById(R.id.a_4);
        this.f145702f = (TextView) findViewById(R.id.prd);
        this.f145703g = (Button) findViewById(R.id.ais);
        this.f145704h = (TextView) findViewById(R.id.b5i);
        this.f145705i = (TextView) findViewById(R.id.aij);
        if (x8.K0(this.f145707n)) {
            this.f145703g.setEnabled(false);
        } else {
            this.f145702f.setText(this.f145707n);
        }
        this.f145703g.setOnClickListener(new d3(this));
        this.f145704h.setOnClickListener(new e3(this));
        this.f145705i.setOnClickListener(new f3(this));
        x05.a.a(this.f145701e, w1.s());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 293) {
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("result_data") : null;
            if (bundleExtra != null) {
                String string = bundleExtra.getString("key_qq_mail");
                String string2 = bundleExtra.getString("key_bind_ticket");
                boolean z16 = bundleExtra.getBoolean("key_need_second_pwd", false);
                String string3 = bundleExtra.getString("key_second_pwd_key");
                m2.j("MicroMsg.PrepareBindXMailUI", "mail %s, ticket %s, needSecondPwd %s, secPwdKey %s", string, string2, Boolean.valueOf(z16), string3);
                if (x8.N0(string, string2)) {
                    return;
                }
                if (!z16) {
                    if (x8.K0(this.f145708o) || this.f145708o.equals(string)) {
                        L6(string, string2, "", "");
                        return;
                    } else {
                        e1.t(this, getString(R.string.bfx), "", new i3(this, string, string2), null);
                        return;
                    }
                }
                if (x8.K0(string3)) {
                    co.a.makeText(this, getString(R.string.is6), 1).show();
                } else if (x8.K0(this.f145708o) || this.f145708o.equals(string)) {
                    M6(string, string2, string3);
                } else {
                    e1.t(this, getString(R.string.bfx), "", new h3(this, string, string2, string3), null);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f145707n = getIntent().getStringExtra("Key_WeXin_Mail");
        this.f145709p = getIntent().getStringExtra("Key_QQMail_Login_Url");
        String stringExtra = getIntent().getStringExtra("Key_Last_Bind_Mail");
        this.f145708o = stringExtra;
        m2.j("MicroMsg.PrepareBindXMailUI", "wxMail %s, loginQQ %s, lastBindMail %s", this.f145707n, this.f145709p, stringExtra);
        initView();
        j1.d().a(586, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(586, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.PrepareBindXMailUI", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f145706m;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        c0 c0Var = (c0) n1Var;
        int i18 = ((f) c0Var.f423412d.f66621b.f66604a).f423432e;
        String str2 = c0Var.f423414f;
        if (i16 == 0 && i17 == 0 && i18 == 0) {
            co.a.makeText(this, getString(R.string.is7), 0).show();
            Intent intent = new Intent();
            intent.putExtra("Key_Bind_XMail", str2);
            setResult(-1, intent);
            finish();
            return;
        }
        if (i18 != -39006) {
            if (x8.K0(str)) {
                str = getString(R.string.is6);
            }
            co.a.makeText(this, str, 1).show();
        } else {
            if (x8.K0(str)) {
                str = getString(R.string.hou);
            }
            co.a.makeText(this, str, 0).show();
            M6(str2, c0Var.f423415g, c0Var.f423416h);
        }
    }
}
