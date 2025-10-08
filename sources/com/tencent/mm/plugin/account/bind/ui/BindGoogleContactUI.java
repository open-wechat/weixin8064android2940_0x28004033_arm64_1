package com.tencent.mm.plugin.account.bind.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.r2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.d;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import qz0.h;
import qz0.i;
import qz0.j;
import qz0.m;
import qz0.n;
import qz0.o;
import rg0.j1;
import rz0.a1;
import rz0.b1;
import rz0.q0;
import tw4.e1;

/* loaded from: classes6.dex */
public class BindGoogleContactUI extends MMActivity implements u0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f68702t = 0;

    /* renamed from: f, reason: collision with root package name */
    public MMWebView f68704f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f68705g;

    /* renamed from: h, reason: collision with root package name */
    public String f68706h;

    /* renamed from: i, reason: collision with root package name */
    public String f68707i;

    /* renamed from: m, reason: collision with root package name */
    public String f68708m;

    /* renamed from: n, reason: collision with root package name */
    public String f68709n;

    /* renamed from: o, reason: collision with root package name */
    public ProgressDialog f68710o;

    /* renamed from: p, reason: collision with root package name */
    public b1 f68711p;

    /* renamed from: r, reason: collision with root package name */
    public int f68713r;

    /* renamed from: e, reason: collision with root package name */
    public boolean f68703e = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f68712q = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f68714s = false;

    public final void K6(int i16) {
        this.f68711p = new b1(a1.MM_BIND_GCONTACT_OPCODE_BIND, this.f68706h, i16);
        j1.d().g(this.f68711p);
        m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "doScene mAppToken:%s, mWebToke:%s", this.f68707i, this.f68708m);
    }

    public final void L6() {
        ProgressDialog progressDialog = this.f68710o;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f68710o.dismiss();
    }

    public final void M6() {
        O6();
        this.f68704f.getSettings().E(true);
        this.f68704f.setWebViewClient(new i(this));
        this.f68704f.setWebChromeClient(new j(this));
        MMWebView mMWebView = this.f68704f;
        m2.j("MicroMsg.GoogleContactLogic", "getRequestCodeUrl:%s", "https://accounts.google.com/o/oauth2/auth?scope=https://www.googleapis.com/auth/userinfo.email https://www.google.com/m8/feeds&redirect_uri=urn:ietf:wg:oauth:2.0:oob&response_type=code&client_id=369820936870.apps.googleusercontent.com");
        mMWebView.loadUrl("https://accounts.google.com/o/oauth2/auth?scope=https://www.googleapis.com/auth/userinfo.email https://www.google.com/m8/feeds&redirect_uri=urn:ietf:wg:oauth:2.0:oob&response_type=code&client_id=369820936870.apps.googleusercontent.com");
    }

    public final void N6() {
        MMWebView mMWebView = this.f68704f;
        if (mMWebView != null) {
            mMWebView.setVisibility(4);
        }
        TextView textView = this.f68705g;
        if (textView != null) {
            textView.setVisibility(0);
        }
        this.f68705g.setText(!w4.s(this) ? getString(R.string.fqw) : getString(R.string.fqo));
    }

    public final void O6() {
        ProgressDialog progressDialog = this.f68710o;
        if (progressDialog == null || !progressDialog.isShowing()) {
            this.f68710o = e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, true, new o(this));
        }
    }

    public void P6() throws ClassNotFoundException {
        if (this.f68703e) {
            this.f68704f.setVisibility(8);
            O6();
            startActivityForResult(new Intent("com.tencent.mm.gms.ACTION_CHOOSE_ACCOUNT"), 1003);
        } else {
            this.f68705g.setVisibility(4);
            this.f68704f.setVisibility(0);
            M6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44301k9;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.fqn);
        setBackBtn(new h(this));
        MMWebView mMWebView = (MMWebView) findViewById(R.id.gqc);
        mMWebView.getClass();
        this.f68704f = mMWebView;
        this.f68705g = (TextView) findViewById(R.id.dez);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            if (i16 == 1005) {
                this.f68703e = intent.getBooleanExtra("gpservices", false);
                P6();
                return;
            } else {
                L6();
                N6();
            }
        }
        switch (i16) {
            case 1003:
                int intExtra = intent.getIntExtra(StateEvent.Name.ERROR_CODE, -1);
                m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "errorCode:%d ", Integer.valueOf(intExtra));
                if (intExtra != 0) {
                    L6();
                    N6();
                    break;
                } else {
                    this.f68706h = intent.getStringExtra("account");
                    if (!this.f68712q) {
                        Intent intent2 = new Intent("com.tencent.mm.gms.ACTION_GET_TOKEN");
                        intent2.putExtra("gmail", this.f68706h);
                        intent2.putExtra("scope", "oauth2:https://www.googleapis.com/auth/userinfo.email https://www.google.com/m8/feeds");
                        startActivityForResult(intent2, 1004);
                        break;
                    } else {
                        L6();
                        break;
                    }
                }
            case 1004:
                int intExtra2 = intent.getIntExtra(StateEvent.Name.ERROR_CODE, -1);
                m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "errorCode:%d errorMsg:%s", Integer.valueOf(intExtra2), intent.getStringExtra("error_msg"));
                if (intExtra2 != 0) {
                    if (intExtra2 != -3) {
                        L6();
                        N6();
                        break;
                    } else {
                        L6();
                        N6();
                        break;
                    }
                } else {
                    this.f68707i = intent.getStringExtra("token");
                    K6(0);
                    break;
                }
            case 1005:
                this.f68703e = intent.getBooleanExtra("gpservices", false);
                P6();
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        this.f68713r = getIntent().getIntExtra("enter_scene", 0);
        this.f68714s = getIntent().getBooleanExtra("KEnterFromBanner", false);
        this.f68703e = q0.b(this);
        this.f68706h = (String) j1.u().d().l(208903, null);
        initView();
        if (this.f68703e) {
            startActivityForResult(new Intent("com.tencent.mm.gms.CHECK_GP_SERVICES"), 1005);
        } else {
            P6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        j1.d().s(487, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j1.d().a(487, this);
        r2 r2VarD = j1.u().d();
        Boolean bool = Boolean.FALSE;
        if (((Boolean) r2VarD.l(208905, bool)).booleanValue()) {
            try {
                d.g().e();
            } catch (Exception unused) {
            }
            j1.u().d().w(208905, bool);
        }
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
        m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "[onSceneEnd] errType:%d,errCode:%d,errMsg:%s", objArr);
        L6();
        if (i16 != 0 || i17 != 0) {
            if (i17 == -85) {
                e1.t(this, getString(R.string.fqu), "", new m(this), new n(this));
                return;
            } else {
                N6();
                return;
            }
        }
        if (this.f68703e) {
            j1.u().d().w(208903, this.f68706h);
            j1.u().d().w(208901, this.f68707i);
        } else {
            j1.u().d().w(208903, this.f68706h);
            j1.u().d().w(208902, this.f68708m);
            j1.u().d().w(208904, this.f68709n);
        }
        j1.u().d().i(true);
        Intent intent = new Intent(this, (Class<?>) GoogleFriendUI.class);
        intent.putExtra("enter_scene", this.f68713r);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/bind/ui/BindGoogleContactUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        a.f(this, "com/tencent/mm/plugin/account/bind/ui/BindGoogleContactUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        if (this.f68714s) {
            g0.INSTANCE.c(11002, 6, 6);
        }
    }
}
