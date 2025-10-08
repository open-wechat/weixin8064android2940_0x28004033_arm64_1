package com.tencent.mm.plugin.account.bind.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.rtmp.TXLiveConstants;
import qz0.b;
import qz0.e;
import qz0.f;
import rg0.j1;
import rz0.b1;
import rz0.q0;
import tw4.e1;

/* loaded from: classes3.dex */
public class BindGoogleContactIntroUI extends MMActivity implements u0 {

    /* renamed from: e */
    public ImageView f68691e;

    /* renamed from: f */
    public TextView f68692f;

    /* renamed from: g */
    public Button f68693g;

    /* renamed from: h */
    public Button f68694h;

    /* renamed from: m */
    public String f68696m;

    /* renamed from: n */
    public ProgressDialog f68697n;

    /* renamed from: o */
    public b1 f68698o;

    /* renamed from: p */
    public int f68699p;

    /* renamed from: i */
    public boolean f68695i = false;

    /* renamed from: q */
    public final View.OnClickListener f68700q = new b(this);

    /* renamed from: r */
    public final View.OnClickListener f68701r = new e(this);

    public final void K6() {
        this.f68694h.setVisibility(8);
        this.f68693g.setVisibility(0);
        this.f68691e.setVisibility(0);
        this.f68692f.setVisibility(0);
        this.f68692f.setText(R.string.afo);
        this.f68693g.setText(R.string.afm);
        this.f68693g.setOnClickListener(this.f68700q);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.k_;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new f(this));
        this.f68691e = (ImageView) findViewById(R.id.mo0);
        this.f68692f = (TextView) findViewById(R.id.mo1);
        this.f68693g = (Button) findViewById(R.id.mnz);
        this.f68694h = (Button) findViewById(R.id.mon);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.GoogleContact.BindGoogleContactIntroUI", "requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == -1) {
            if (i16 == 2005) {
                intent.getBooleanExtra("gpservices", false);
            }
        } else if (i16 == 2005) {
            intent.getBooleanExtra("gpservices", false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        setMMTitle(R.string.afp);
        this.f68699p = getIntent().getIntExtra("enter_scene", 0);
        if (q0.b(this)) {
            startActivityForResult(new Intent("com.tencent.mm.gms.CHECK_GP_SERVICES"), TXLiveConstants.PLAY_EVT_PLAY_PROGRESS);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        String str = (String) j1.u().d().l(208903, null);
        this.f68696m = str;
        if (TextUtils.isEmpty(str)) {
            this.f68695i = false;
        } else {
            this.f68695i = true;
        }
        initView();
        if (this.f68695i) {
            this.f68694h.setVisibility(0);
            this.f68693g.setVisibility(8);
            this.f68692f.setVisibility(0);
            this.f68692f.setText(getString(R.string.afn, this.f68696m));
            this.f68694h.setOnClickListener(this.f68701r);
        } else {
            K6();
        }
        j1.d().a(487, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        objArr[2] = str;
        m2.j("MicroMsg.GoogleContact.BindGoogleContactIntroUI", "[onSceneEnd] errType:%d,errCode:%d,errMsg:%s", objArr);
        ProgressDialog progressDialog = this.f68697n;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f68697n.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.GoogleContact.BindGoogleContactIntroUI", "unbind failed", null);
            a.makeText(this, R.string.fqz, 0).show();
            return;
        }
        j1.u().d().w(208903, "");
        j1.u().d().w(208901, "");
        j1.u().d().w(208902, "");
        j1.u().d().w(208905, Boolean.TRUE);
        j1.u().d().i(true);
        K6();
        e1.S(this, getString(R.string.k2e));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        j1.d().s(487, this);
    }
}
