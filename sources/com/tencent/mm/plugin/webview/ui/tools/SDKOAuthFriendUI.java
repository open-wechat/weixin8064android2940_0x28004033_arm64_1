package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jj5;
import wq4.yl4;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes6.dex */
public class SDKOAuthFriendUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public int A;
    public String B;
    public String C;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.webview.model.f3 f173616e;

    /* renamed from: f, reason: collision with root package name */
    public jj5 f173617f;

    /* renamed from: g, reason: collision with root package name */
    public String f173618g;

    /* renamed from: h, reason: collision with root package name */
    public String f173619h;

    /* renamed from: i, reason: collision with root package name */
    public String f173620i;

    /* renamed from: m, reason: collision with root package name */
    public String f173621m;

    /* renamed from: n, reason: collision with root package name */
    public String f173622n;

    /* renamed from: o, reason: collision with root package name */
    public int f173623o;

    /* renamed from: p, reason: collision with root package name */
    public long f173624p;

    /* renamed from: r, reason: collision with root package name */
    public String f173626r;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f173628t;

    /* renamed from: v, reason: collision with root package name */
    public SendAuth.Options f173630v;

    /* renamed from: x, reason: collision with root package name */
    public String f173632x;

    /* renamed from: y, reason: collision with root package name */
    public String f173633y;

    /* renamed from: z, reason: collision with root package name */
    public int f173634z;

    /* renamed from: q, reason: collision with root package name */
    public boolean f173625q = false;

    /* renamed from: s, reason: collision with root package name */
    public int f173627s = 2;

    /* renamed from: u, reason: collision with root package name */
    public LinkedList f173629u = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public boolean f173631w = false;

    public static void K6(SDKOAuthFriendUI sDKOAuthFriendUI, boolean z16, yl4 yl4Var) {
        if (z16) {
            sDKOAuthFriendUI.f173629u.add(sDKOAuthFriendUI.f173619h);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "add scopes to userHasSelectedScopes, userHasSelectedScopes = %s", com.tencent.mm.plugin.webview.model.f3.l(sDKOAuthFriendUI.f173629u));
        } else {
            sDKOAuthFriendUI.getClass();
            if (yl4Var.f415318f == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "user disagree + but must agree => cancel", null);
                sDKOAuthFriendUI.f173616e.d(-4, sDKOAuthFriendUI.f173630v, sDKOAuthFriendUI.f173632x, sDKOAuthFriendUI.f173634z, sDKOAuthFriendUI.f173631w);
                return;
            }
        }
        if (com.tencent.mm.plugin.webview.model.f3.m(sDKOAuthFriendUI.f173617f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "go to SDKOAuthOtherUI", null);
            sDKOAuthFriendUI.N6(sDKOAuthFriendUI.f173617f, SDKOAuthOtherUI.class, sDKOAuthFriendUI.f173623o);
            com.tencent.mm.plugin.webview.model.f3.g(sDKOAuthFriendUI);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "only page 2", null);
        if (com.tencent.mm.plugin.webview.model.f3.b(sDKOAuthFriendUI.f173617f, sDKOAuthFriendUI.f173625q).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "go to SDKOAuthAppDataUI", null);
            sDKOAuthFriendUI.N6(sDKOAuthFriendUI.f173617f, SDKOAuthAppDataUI.class, sDKOAuthFriendUI.f173623o);
            com.tencent.mm.plugin.webview.model.f3.g(sDKOAuthFriendUI);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "doAuthDirectly", null);
        if (sDKOAuthFriendUI.f173629u.size() <= 0) {
            sDKOAuthFriendUI.f173616e.d(-4, sDKOAuthFriendUI.f173630v, sDKOAuthFriendUI.f173632x, sDKOAuthFriendUI.f173634z, sDKOAuthFriendUI.f173631w);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "try to send result, isFromQRCodeScan = %s, scopeSize = %s", Boolean.valueOf(sDKOAuthFriendUI.f173625q), Integer.valueOf(sDKOAuthFriendUI.f173629u.size()));
        com.tencent.mm.ui.widget.dialog.r3 r3Var = sDKOAuthFriendUI.f173628t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        sDKOAuthFriendUI.f173628t = tw4.e1.P(sDKOAuthFriendUI, null, sDKOAuthFriendUI.getString(R.string.f46576zq), true, true, new m1(sDKOAuthFriendUI));
        if (sDKOAuthFriendUI.f173625q) {
            sDKOAuthFriendUI.f173616e.i(1, sDKOAuthFriendUI.f173629u, sDKOAuthFriendUI.f173623o, sDKOAuthFriendUI.f173626r, null, false);
            return;
        }
        sDKOAuthFriendUI.f173616e.j(1, sDKOAuthFriendUI.f173629u, sDKOAuthFriendUI.f173623o, sDKOAuthFriendUI.f173632x, sDKOAuthFriendUI.f173634z, null, Boolean.FALSE, sDKOAuthFriendUI.f173631w);
    }

    public final int L6() {
        return "snsapi_friend".equals(this.f173619h) ? 3 : 4;
    }

    public final void M6() {
        int i16 = getResources().getConfiguration().orientation;
        View viewFindViewById = findViewById(R.id.ioq);
        if (viewFindViewById != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.bottomMargin = i16 == 2 ? is4.a.b(this, 12) : i16 == 1 ? is4.a.b(this, 96) : 0;
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    public final void N6(jj5 jj5Var, Class cls, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "startScopeActivity  cls:" + cls, null);
        Intent intent = new Intent(this, (Class<?>) cls);
        intent.putExtra("0", this.f173618g);
        intent.putExtra("1", this.f173620i);
        intent.putExtra("4", this.f173621m);
        intent.putExtra("7", this.f173622n);
        intent.putExtra("3", i16);
        intent.putExtra("auth_raw_url", this.f173626r);
        intent.putExtra("has_selected_scope", this.f173629u);
        intent.putExtra("auth_from_scan", this.f173625q);
        intent.putExtra("auth_isoption1", this.f173631w);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f173632x)) {
            intent.putExtra("key_open_sdk_token", this.f173632x);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f173633y)) {
            intent.putExtra("key_open_sdk_pkg_name", this.f173633y);
        }
        intent.putExtra("key_open_sdk_authentication_result", this.f173634z);
        intent.putExtra("key_open_sdk_version", this.A);
        SendAuth.Options options = this.f173630v;
        if (options != null && !com.tencent.mm.sdk.platformtools.x8.K0(options.callbackClassName)) {
            Bundle bundle = new Bundle();
            this.f173630v.toBundle(bundle);
            intent.putExtra("send_auth_option", bundle);
        }
        try {
            intent.putExtra("2", jj5Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthFriendUI", "SdkOauthAuthorizeResp toByteArray failed", null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthFriendUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthFriendUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cio;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "onCreate", null);
        super.onCreate(bundle);
        rg0.j1.d().a(1346, this);
        rg0.j1.d().a(1137, this);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        com.tencent.mm.ui.y9 controller = getController();
        Object obj = u3.j.f369215a;
        controller.X0(this, u3.f.a(this, R.color.aaw));
        getController().F0(u3.f.a(this, R.color.aaw));
        ((TextView) findViewById(R.id.hzy)).setOnClickListener(new n1(this));
        Intent intent = getIntent();
        this.f173618g = intent.getStringExtra("0");
        this.f173619h = intent.getStringExtra("auth_scope");
        this.f173620i = intent.getStringExtra("1");
        this.f173629u = new LinkedList(intent.getStringArrayListExtra("has_selected_scope"));
        try {
            this.f173617f = (jj5) new jj5().parseFrom(intent.getByteArrayExtra("2"));
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthFriendUI", "SdkOauthAuthorizeResp parseFrom byteArray failed", null);
        }
        this.f173621m = intent.getStringExtra("4");
        this.f173622n = intent.getStringExtra("7");
        this.f173625q = intent.getBooleanExtra("auth_from_scan", false);
        this.f173632x = intent.getStringExtra("key_open_sdk_token");
        this.f173633y = intent.getStringExtra("key_open_sdk_pkg_name");
        this.f173634z = intent.getIntExtra("key_open_sdk_authentication_result", -1);
        this.A = intent.getIntExtra("key_open_sdk_version", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "pkgName:%s, authenticationResult:%d, openSDKVersion:%d", this.f173633y, Integer.valueOf(this.f173634z), Integer.valueOf(this.A));
        if (this.f173625q) {
            this.f173627s = 3;
            String stringExtra = intent.getStringExtra("auth_raw_url");
            this.f173626r = stringExtra;
            this.f173616e = new com.tencent.mm.plugin.webview.model.f3(this, true, this.f173618g, stringExtra);
        } else {
            this.f173616e = new com.tencent.mm.plugin.webview.model.f3(this, this.f173618g, this.f173620i, this.f173621m, this.f173622n);
        }
        this.f173623o = intent.getIntExtra("3", -1);
        this.f173631w = intent.getBooleanExtra("auth_isoption1", false);
        Bundle bundleExtra = intent.getBundleExtra("send_auth_option");
        if (bundleExtra != null) {
            SendAuth.Options options = new SendAuth.Options();
            this.f173630v = options;
            options.fromBundle(bundleExtra);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "options.callbackClassName: " + this.f173630v.callbackClassName + "  options.callbackFlags: " + this.f173630v.callbackFlags, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "SendAuth.options, bundle is null", null);
        }
        TextView textView = (TextView) findViewById(R.id.f40022a80);
        Iterator it = this.f173617f.f402442d.iterator();
        while (it.hasNext()) {
            yl4 yl4Var = (yl4) it.next();
            if (yl4Var.f415316d.equals(this.f173619h)) {
                textView.setText(yl4Var.f415317e);
            }
        }
        textView.getPaint().setFakeBoldText(true);
        TextView textView2 = (TextView) findViewById(R.id.a7z);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f173617f.f402457v)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(this.f173617f.f402457v);
        }
        com.tencent.mm.plugin.webview.model.f3 f3Var = this.f173616e;
        jj5 jj5Var = this.f173617f;
        f3Var.f172843i = jj5Var.f402459x;
        this.B = jj5Var.f402444f;
        this.C = jj5Var.f402443e;
        ImageView imageView = (ImageView) findViewById(R.id.f42462k75);
        TextView textView3 = (TextView) findViewById(R.id.k7_);
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.native_oauth_default_head_img;
        fVar.f417300u = getResources().getDimension(R.dimen.a9i);
        fVar.f417299t = true;
        vu0.a.b().h(this.f173617f.f402444f, imageView, fVar.a());
        textView3.setText(this.f173617f.f402443e);
        Button button = (Button) findViewById(R.id.ion);
        Button button2 = (Button) findViewById(R.id.ios);
        yl4 yl4VarN = com.tencent.mm.plugin.webview.model.f3.n(this.f173619h, this.f173617f.f402442d);
        this.f173624p = System.currentTimeMillis();
        button.setOnClickListener(new o1(this, yl4VarN));
        button2.setOnClickListener(new p1(this, yl4VarN));
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173628t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        rg0.j1.d().s(1346, this);
        rg0.j1.d().s(1137, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f173616e.d(-2, this.f173630v, this.f173632x, this.f173634z, this.f173631w);
        vk4.b.INSTANCE.a(this.f173618g, this.f173624p, 0, this.f173627s, L6(), 1, 0);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthFriendUI", "onResume", null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            vk4.b.INSTANCE.a(this.f173618g, this.f173624p, 2, this.f173627s, L6(), 1, i17);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173628t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (n1Var instanceof com.tencent.mm.plugin.webview.model.n1) {
            this.f173616e.r(this, this.f173632x, this.A, this.f173633y, this.f173634z, this.B, this.C, i16, i17, str, n1Var, this.f173630v, this.f173631w);
        } else if (n1Var instanceof com.tencent.mm.plugin.webview.model.l1) {
            this.f173616e.q(i16, i17, str, n1Var, this.f173630v);
        }
    }
}
