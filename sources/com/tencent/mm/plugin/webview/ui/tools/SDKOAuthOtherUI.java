package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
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
public class SDKOAuthOtherUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public String A;
    public String B;

    /* renamed from: e */
    public com.tencent.mm.plugin.webview.model.f3 f173643e;

    /* renamed from: f */
    public jj5 f173644f;

    /* renamed from: g */
    public b2 f173645g;

    /* renamed from: h */
    public String f173646h;

    /* renamed from: i */
    public String f173647i;

    /* renamed from: m */
    public String f173648m;

    /* renamed from: n */
    public String f173649n;

    /* renamed from: o */
    public int f173650o;

    /* renamed from: p */
    public long f173651p;

    /* renamed from: r */
    public String f173653r;

    /* renamed from: t */
    public com.tencent.mm.ui.widget.dialog.r3 f173655t;

    /* renamed from: u */
    public SendAuth.Options f173656u;

    /* renamed from: w */
    public String f173658w;

    /* renamed from: x */
    public String f173659x;

    /* renamed from: y */
    public int f173660y;

    /* renamed from: z */
    public int f173661z;

    /* renamed from: q */
    public boolean f173652q = false;

    /* renamed from: s */
    public int f173654s = 2;

    /* renamed from: v */
    public boolean f173657v = false;
    public LinkedList C = new LinkedList();

    public final void K6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "accept go  MPGdprPolicyUtil.checkPolicy", null);
        if (z16) {
            LinkedList linkedList = this.C;
            b2 b2Var = this.f173645g;
            b2Var.getClass();
            LinkedList linkedList2 = new LinkedList();
            int i16 = 0;
            while (true) {
                LinkedList linkedList3 = b2Var.f173883d;
                if (i16 >= linkedList3.size()) {
                    break;
                }
                yl4 yl4Var = (yl4) linkedList3.get(i16);
                int i17 = yl4Var.f415318f;
                if (i17 == 2 || i17 == 3) {
                    linkedList2.add(yl4Var.f415316d);
                }
                i16++;
            }
            linkedList.addAll(linkedList2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "add scopes to userHasSelectedScopes, userHasSelectedScopes = %s", com.tencent.mm.plugin.webview.model.f3.l(this.C));
        }
        if (!com.tencent.mm.plugin.webview.model.f3.b(this.f173644f, this.f173652q).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "doAuthDirectly", null);
            if (this.C.size() <= 0) {
                this.f173643e.d(-4, this.f173656u, this.f173658w, this.f173660y, this.f173657v);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "try to send result, isFromQRCodeScan = %s, scopeSize = %s", Boolean.valueOf(this.f173652q), Integer.valueOf(this.C.size()));
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173655t;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            this.f173655t = tw4.e1.P(this, null, getString(R.string.zq), true, true, new v1(this));
            if (this.f173652q) {
                this.f173643e.i(1, this.C, this.f173650o, this.f173653r, null, false);
                return;
            }
            this.f173643e.j(1, this.C, this.f173650o, this.f173658w, this.f173660y, null, Boolean.FALSE, this.f173657v);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "go to SDKOAuthAppDataUI", null);
        jj5 jj5Var = this.f173644f;
        LinkedList linkedList4 = this.C;
        int i18 = this.f173650o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "startScopeActivity  cls:" + SDKOAuthAppDataUI.class, null);
        Intent intent = new Intent(this, (Class<?>) SDKOAuthAppDataUI.class);
        intent.putExtra("0", this.f173646h);
        intent.putExtra("1", this.f173647i);
        intent.putExtra("4", this.f173648m);
        intent.putExtra("7", this.f173649n);
        intent.putExtra("3", i18);
        intent.putExtra("auth_raw_url", this.f173653r);
        intent.putExtra("auth_from_scan", this.f173652q);
        intent.putExtra("has_selected_scope", linkedList4);
        intent.putExtra("auth_isoption1", this.f173657v);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f173658w)) {
            intent.putExtra("key_open_sdk_token", this.f173658w);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f173659x)) {
            intent.putExtra("key_open_sdk_pkg_name", this.f173659x);
        }
        intent.putExtra("key_open_sdk_authentication_result", this.f173660y);
        intent.putExtra("key_open_sdk_version", this.f173661z);
        SendAuth.Options options = this.f173656u;
        if (options != null && !com.tencent.mm.sdk.platformtools.x8.K0(options.callbackClassName)) {
            Bundle bundle = new Bundle();
            this.f173656u.toBundle(bundle);
            intent.putExtra("send_auth_option", bundle);
        }
        try {
            intent.putExtra("2", jj5Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthOtherUI", "SdkOauthAuthorizeResp toByteArray failed", null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;Ljava/util/LinkedList;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthOtherUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;Ljava/util/LinkedList;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.webview.model.f3.g(this);
    }

    public final void L6() {
        int i16 = getResources().getConfiguration().orientation;
        View viewFindViewById = findViewById(R.id.ioq);
        if (viewFindViewById != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.bottomMargin = i16 == 2 ? is4.a.b(this, 12) : i16 == 1 ? is4.a.b(this, 96) : 0;
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cip;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "onCreate", null);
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
        ((TextView) findViewById(R.id.hzy)).setOnClickListener(new w1(this));
        Intent intent = getIntent();
        this.f173646h = intent.getStringExtra("0");
        this.f173647i = intent.getStringExtra("1");
        try {
            this.f173644f = (jj5) new jj5().parseFrom(intent.getByteArrayExtra("2"));
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthOtherUI", "SdkOauthAuthorizeResp parseFrom byteArray failed", null);
        }
        this.f173648m = intent.getStringExtra("4");
        this.f173649n = intent.getStringExtra("7");
        boolean z16 = false;
        this.f173652q = intent.getBooleanExtra("auth_from_scan", false);
        this.C = new LinkedList(intent.getStringArrayListExtra("has_selected_scope"));
        if (this.f173652q) {
            this.f173654s = 3;
            String stringExtra = intent.getStringExtra("auth_raw_url");
            this.f173653r = stringExtra;
            this.f173643e = new com.tencent.mm.plugin.webview.model.f3(this, true, this.f173646h, stringExtra);
        } else {
            this.f173643e = new com.tencent.mm.plugin.webview.model.f3(this, this.f173646h, this.f173647i, this.f173648m, this.f173649n);
        }
        this.f173650o = intent.getIntExtra("3", -1);
        this.f173657v = intent.getBooleanExtra("auth_isoption1", false);
        this.f173658w = intent.getStringExtra("key_open_sdk_token");
        this.f173659x = intent.getStringExtra("key_open_sdk_pkg_name");
        this.f173660y = intent.getIntExtra("key_open_sdk_authentication_result", -1);
        this.f173661z = intent.getIntExtra("key_open_sdk_version", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "pkgName:%s, authenticationResult:%d, openSDKVersion:%d", this.f173659x, Integer.valueOf(this.f173660y), Integer.valueOf(this.f173661z));
        Bundle bundleExtra = intent.getBundleExtra("send_auth_option");
        if (bundleExtra != null) {
            SendAuth.Options options = new SendAuth.Options();
            this.f173656u = options;
            options.fromBundle(bundleExtra);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "options.callbackClassName: " + this.f173656u.callbackClassName + "  options.callbackFlags: " + this.f173656u.callbackFlags, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "SendAuth.options, bundle is null", null);
        }
        TextView textView = (TextView) findViewById(R.id.a83);
        textView.setText(R.string.h8g);
        textView.getPaint().setFakeBoldText(true);
        TextView textView2 = (TextView) findViewById(R.id.a7z);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f173644f.f402457v)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(this.f173644f.f402457v);
        }
        com.tencent.mm.plugin.webview.model.f3 f3Var = this.f173643e;
        jj5 jj5Var = this.f173644f;
        f3Var.f172843i = jj5Var.f402459x;
        this.A = jj5Var.f402444f;
        this.B = jj5Var.f402443e;
        ImageView imageView = (ImageView) findViewById(R.id.k76);
        TextView textView3 = (TextView) findViewById(R.id.k7a);
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.native_oauth_default_head_img;
        fVar.f417300u = getResources().getDimension(R.dimen.a9i);
        fVar.f417299t = true;
        vu0.a.b().h(this.f173644f.f402444f, imageView, fVar.a());
        textView3.setText(this.f173644f.f402443e);
        ListView listView = (ListView) findViewById(R.id.a82);
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f173644f.f402442d.iterator();
        while (it.hasNext()) {
            yl4 yl4Var = (yl4) it.next();
            if (!yl4Var.f415316d.equals("snsapi_userinfo") && !yl4Var.f415316d.equals("snsapi_login") && !yl4Var.f415316d.equals("group_sns_login") && !yl4Var.f415316d.equals("snsapi_friend")) {
                linkedList.add(yl4Var);
                if (yl4Var.f415318f == 3) {
                    z16 = true;
                }
            }
        }
        b2 b2Var = new b2(this, linkedList);
        this.f173645g = b2Var;
        listView.setAdapter((ListAdapter) b2Var);
        Button button = (Button) findViewById(R.id.iop);
        Button button2 = (Button) findViewById(R.id.iou);
        int intExtra = intent.getIntExtra("5", -2);
        int intExtra2 = intent.getIntExtra("6", -2);
        this.f173651p = System.currentTimeMillis();
        button.setOnClickListener(new x1(this, intExtra, intExtra2));
        button2.setOnClickListener(new y1(this, z16, intExtra, intExtra2));
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173655t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        rg0.j1.d().s(1346, this);
        rg0.j1.d().s(1137, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        vk4.b.INSTANCE.a(this.f173646h, this.f173651p, 0, this.f173654s, 4, 1, 0);
        this.f173643e.d(-2, this.f173656u, this.f173658w, this.f173660y, this.f173657v);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthOtherUI", "onResume", null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            vk4.b.INSTANCE.a(this.f173646h, this.f173651p, 2, this.f173654s, 4, 1, i17);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173655t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (n1Var instanceof com.tencent.mm.plugin.webview.model.n1) {
            this.f173643e.r(this, this.f173658w, this.f173661z, this.f173659x, this.f173660y, this.A, this.B, i16, i17, str, n1Var, this.f173656u, this.f173657v);
        } else if (n1Var instanceof com.tencent.mm.plugin.webview.model.l1) {
            this.f173643e.q(i16, i17, str, n1Var, this.f173656u);
        }
    }
}
