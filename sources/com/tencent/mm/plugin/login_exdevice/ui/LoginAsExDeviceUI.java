package com.tencent.mm.plugin.login_exdevice.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import com.tencent.mm.autogen.mmdata.rpt.FoldingPhoneLoginTypeStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import nt0.l8;
import nt0.n8;
import nt0.p8;
import nt0.z9;
import oq4.l;
import rd5.t0;
import rg0.j1;
import rg0.m;
import tq4.ig;
import tw4.e1;
import wq4.ly;
import wq4.qe6;
import wq4.r24;
import wq4.v83;
import yy0.c1;
import yy0.i1;

/* loaded from: classes10.dex */
public class LoginAsExDeviceUI extends MMActivity implements u0 {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f136304z = 0;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f136305e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f136306f;

    /* renamed from: g, reason: collision with root package name */
    public Button f136307g;

    /* renamed from: h, reason: collision with root package name */
    public View f136308h;

    /* renamed from: i, reason: collision with root package name */
    public View f136309i;

    /* renamed from: m, reason: collision with root package name */
    public View f136310m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f136311n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f136312o;

    /* renamed from: p, reason: collision with root package name */
    public Button f136313p;

    /* renamed from: q, reason: collision with root package name */
    public ProgressDialog f136314q;

    /* renamed from: r, reason: collision with root package name */
    public ProgressBar f136315r;

    /* renamed from: s, reason: collision with root package name */
    public String f136316s;

    /* renamed from: t, reason: collision with root package name */
    public byte[] f136317t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f136318u = false;

    /* renamed from: v, reason: collision with root package name */
    public final IListener f136319v;

    /* renamed from: w, reason: collision with root package name */
    public final IListener f136320w;

    /* renamed from: x, reason: collision with root package name */
    public int f136321x;

    /* renamed from: y, reason: collision with root package name */
    public final c1 f136322y;

    public LoginAsExDeviceUI() {
        b0 b0Var = b0.f50648d;
        this.f136319v = new IListener<WebViewExWindowCloseEvent>(b0Var) { // from class: com.tencent.mm.plugin.login_exdevice.ui.LoginAsExDeviceUI.8
            {
                this.__eventId = 1684674094;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewExWindowCloseEvent webViewExWindowCloseEvent = (WebViewExWindowCloseEvent) iEvent;
                m2.j("MicroMsg.LoginAsExDeviceUI", "WebViewExWindowCloseEvent callback : %s", webViewExWindowCloseEvent.f52330g.f213809a);
                if (webViewExWindowCloseEvent.f52330g.f213809a.equals("continue_check")) {
                    m2.j("MicroMsg.LoginAsExDeviceUI", "continue check", null);
                    LoginAsExDeviceUI loginAsExDeviceUI = LoginAsExDeviceUI.this;
                    loginAsExDeviceUI.f136318u = false;
                    loginAsExDeviceUI.K6();
                }
                return false;
            }
        };
        this.f136320w = new IListener<WebViewUIDestroyEvent>(b0Var) { // from class: com.tencent.mm.plugin.login_exdevice.ui.LoginAsExDeviceUI.9
            {
                this.__eventId = -1681666147;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LoginAsExDeviceUI loginAsExDeviceUI = LoginAsExDeviceUI.this;
                m2.j("MicroMsg.LoginAsExDeviceUI", "WebViewUIDestroyEventEventListener!! %s", Boolean.valueOf(loginAsExDeviceUI.f136318u));
                if (loginAsExDeviceUI.f136318u) {
                    loginAsExDeviceUI.f136318u = false;
                    View view = loginAsExDeviceUI.f136308h;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$9", "callback", "(Lcom/tencent/mm/autogen/events/WebViewUIDestroyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$9", "callback", "(Lcom/tencent/mm/autogen/events/WebViewUIDestroyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = loginAsExDeviceUI.f136310m;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$9", "callback", "(Lcom/tencent/mm/autogen/events/WebViewUIDestroyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$9", "callback", "(Lcom/tencent/mm/autogen/events/WebViewUIDestroyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = loginAsExDeviceUI.f136309i;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$9", "callback", "(Lcom/tencent/mm/autogen/events/WebViewUIDestroyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI$9", "callback", "(Lcom/tencent/mm/autogen/events/WebViewUIDestroyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    loginAsExDeviceUI.M6(0L);
                }
                return false;
            }
        };
        this.f136321x = 200;
        this.f136322y = new c1();
    }

    public final void K6() {
        long j16;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.LoginAsExDeviceUI", "doCheckLogin %s", new c4());
        a aVar = new a(this);
        int i16 = this.f136321x;
        if (i16 > 2000) {
            j16 = 2000;
        } else {
            int i17 = i16 + 200;
            this.f136321x = i17;
            j16 = i17;
        }
        x3.i(aVar, j16);
    }

    public final void L6() {
        if (!x8.K0(this.f136316s) && this.f136317t != null) {
            this.f136307g.setText(R.string.ghs);
            ImageView imageView = this.f136306f;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        this.f136307g.setVisibility(0);
        ImageView imageView2 = this.f136306f;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        this.f136307g.setText(R.string.gha);
        this.f136307g.setOnClickListener(new b(this));
    }

    public final void M6(long j16) {
        this.f136313p.setVisibility(8);
        this.f136305e.setVisibility(8);
        this.f136315r.setVisibility(0);
        ImageView imageView = this.f136306f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        x3.i(new g(this), j16);
    }

    public final void N6() {
        this.f136316s = null;
        this.f136317t = null;
        this.f136305e.setImageResource(R.drawable.byz);
        this.f136305e.setOnClickListener(new h(this));
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        int i16 = getResources().getConfiguration().orientation;
        String str = z.f182616a;
        return i16 == 2 ? R.layout.bsw : R.layout.bsv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.ipc);
        this.f136308h = viewFindViewById;
        this.f136305e = (ImageView) viewFindViewById.findViewById(R.id.ioi);
        this.f136315r = (ProgressBar) this.f136308h.findViewById(R.id.tqc);
        this.f136307g = (Button) this.f136308h.findViewById(R.id.ioh);
        this.f136306f = (ImageView) this.f136308h.findViewById(R.id.lfh);
        View viewFindViewById2 = findViewById(R.id.ip5);
        this.f136309i = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ioe);
        this.f136310m = viewFindViewById3;
        this.f136311n = (ImageView) viewFindViewById3.findViewById(R.id.ioy);
        this.f136312o = (TextView) this.f136310m.findViewById(R.id.ioz);
        Button button = (Button) findViewById(R.id.b5o);
        this.f136313p = button;
        button.setOnClickListener(new e(this));
        setActionbarColor(getResources().getColor(R.color.f35332c));
        hideActionbarLine();
        setMMTitle("");
        setBackBtn(new f(this), R.raw.actionbar_icon_close_black);
        if (!x8.N0(null, null, null, null)) {
            throw null;
        }
        M6(0L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n7.b(0);
        initView();
        this.f136319v.alive();
        this.f136320w.alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f136319v.dead();
        this.f136320w.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        n7.b(-1);
        finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34677co);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        this.f136322y.c(this, i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j1.d().a(502, this);
        j1.d().a(503, this);
        j1.d().a(701, this);
        j1.d().a(252, this);
        j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch.c.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        r24 r24Var;
        m2.j("MicroMsg.LoginAsExDeviceUI", "errType %d, errCode %d, errMsg %s, sceneType:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        ProgressDialog progressDialog = this.f136314q;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (n1Var.getType() == 502) {
            this.f136315r.setVisibility(8);
            this.f136305e.setVisibility(0);
            if (i16 != 0 || i17 != 0) {
                m2.j("MicroMsg.LoginAsExDeviceUI", "get login qrcode failed!", null);
                N6();
                g0.INSTANCE.I(1570L, 5L);
                return;
            }
            d13.b bVar = (d13.b) n1Var;
            this.f136305e.setImageBitmap(x.C(yy0.j1.d(((v83) bVar.f207461e.f66621b.f66604a).f412334d)));
            this.f136317t = yy0.j1.d(((v83) bVar.f207461e.f66621b.f66604a).f412337g);
            String str2 = ((v83) bVar.f207461e.f66621b.f66604a).f412335e;
            this.f136316s = str2;
            m2.j("MicroMsg.LoginAsExDeviceUI", "get UUID %s", str2);
            L6();
            this.f136321x = 200;
            K6();
            return;
        }
        boolean z16 = true;
        if (n1Var.getType() != 503) {
            if (n1Var.getType() != 252 && n1Var.getType() != 701) {
                if (n1Var.getType() == 654) {
                    if (i16 == 0 && i17 == 0) {
                        ((d13.c) n1Var).getClass();
                        throw null;
                    }
                    m2.j("MicroMsg.LoginAsExDeviceUI", "push loginurl failed", null);
                    View view = this.f136308h;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = this.f136309i;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    N6();
                    return;
                }
                return;
            }
            if (i16 == 4 && (i17 == -16 || i17 == -17)) {
                n8.e().g(new z9(new c(this), null));
            } else {
                z16 = false;
            }
            if (!z16 && (i16 != 0 || i17 != 0)) {
                m2.j("MicroMsg.LoginAsExDeviceUI", "login failed!", null);
                tl.a aVarB = tl.a.b(str);
                if (aVarB == null || !aVarB.c(this, null, null)) {
                    N6();
                    return;
                }
                return;
            }
            m.F();
            v0 v0Var = (v0) n1Var;
            String str3 = v0Var.f67284h;
            l8 l8Var = l8.f314322c;
            l8Var.d("last_login_exdevice_weixin_username", str3);
            byte[] bArrD = yy0.j1.d(((ig) ((p8) v0Var.f67281e).f314421c).f366612a.f408226e.f394575g);
            if (bArrD != null && bArrD.length > 0) {
                l8Var.d("last_login_exdevice_auth_key", Base64.encodeToString(bArrD, 0));
            }
            if (d3.y3(str3)) {
                qe6 qe6Var = ((ig) ((p8) v0Var.f67281e).f314421c).f366612a;
                if (!x8.K0(qe6Var != null ? qe6Var.f408227f.f401235i : null)) {
                    qe6 qe6Var2 = ((ig) ((p8) v0Var.f67281e).f314421c).f366612a;
                    str3 = qe6Var2 != null ? qe6Var2.f408227f.f401235i : null;
                }
            }
            i1.a(this, str3);
            if (oj.Q() || oj.A()) {
                FoldingPhoneLoginTypeStruct foldingPhoneLoginTypeStruct = new FoldingPhoneLoginTypeStruct();
                foldingPhoneLoginTypeStruct.f55374d = 1L;
                foldingPhoneLoginTypeStruct.k();
            }
            this.f136322y.a(this, new d(this));
            return;
        }
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.LoginAsExDeviceUI", "check login qrcode failed!", null);
            N6();
            g0.INSTANCE.I(1570L, 6L);
            return;
        }
        d13.a aVar = (d13.a) n1Var;
        byte[] bArrD2 = yy0.j1.d(((ly) aVar.f207458e.f66621b.f66604a).f404507d.f409540d);
        byte[] bArr = aVar.f207459f;
        if (bArr == null || bArr.length <= 0) {
            r24Var = null;
        } else {
            byte[] bArrAesDecrypt = MMProtocalJni.aesDecrypt(bArrD2, bArr);
            m2.j("MicroMsg.NetSceneCheckLoginQRCode", "decrypt notifyData %s %s %s", Integer.valueOf(bArr.length), Integer.valueOf(bArrD2.length), Integer.valueOf(bArrAesDecrypt.length));
            r24Var = new r24();
            try {
                r24Var.parseFrom(bArrAesDecrypt);
            } catch (IOException e16) {
                m2.n("MicroMsg.NetSceneCheckLoginQRCode", e16, "", new Object[0]);
            }
        }
        if (r24Var == null) {
            m2.j("MicroMsg.LoginAsExDeviceUI", "check login qrcode failed! loginnotify invalid", null);
            N6();
            g0.INSTANCE.I(1570L, 6L);
            return;
        }
        m2.j("MicroMsg.LoginAsExDeviceUI", "uuid %s, UUID %s, imgurl:%s, nickName:%s, status:%s, expire %d", r24Var.f408657d, this.f136316s, r24Var.f408661h, r24Var.f408663m, Integer.valueOf(r24Var.f408658e), Integer.valueOf(r24Var.f408664n));
        if (x8.N0(r24Var.f408657d, this.f136316s) || !this.f136316s.equals(r24Var.f408657d)) {
            m2.j("MicroMsg.LoginAsExDeviceUI", "check login qrcode failed! uuid invalid", null);
            N6();
            g0.INSTANCE.I(1570L, 6L);
            return;
        }
        int i18 = r24Var.f408658e;
        if (i18 == 1) {
            View view3 = this.f136310m;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f136308h;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f136309i;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f136312o.setText(r24Var.f408663m);
            this.f136313p.setVisibility(0);
            if (!x8.K0(r24Var.f408661h)) {
                ((t0) t0.f344539d).g(new j(this, r24Var.f408661h));
            }
            if (x8.K0(r24Var.f408665o)) {
                K6();
                return;
            }
            String str4 = r24Var.f408665o;
            this.f136318u = true;
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str4);
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            intent.putExtra("needRedirect", false);
            intent.putExtra("neverGetA8Key", true);
            intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
            intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
            l.j(this, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
            return;
        }
        if (i18 != 2) {
            if (i18 == 3) {
                N6();
                g0.INSTANCE.I(1570L, 6L);
                return;
            }
            if (i18 != 4) {
                K6();
                return;
            }
            this.f136318u = false;
            View view6 = this.f136308h;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view7 = this.f136310m;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = this.f136309i;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            M6(0L);
            return;
        }
        String str5 = r24Var.f408659f;
        String str6 = r24Var.f408660g;
        if (x8.N0(str5, str6)) {
            m2.e("MicroMsg.LoginAsExDeviceUI", "login error when confirm, usename and pwd is empty or null", null);
            return;
        }
        View view9 = this.f136310m;
        ArrayList arrayList9 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList9.add(0);
        Collections.reverse(arrayList9);
        ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(view9, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view10 = this.f136308h;
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(8);
        Collections.reverse(arrayList10);
        ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(view10, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view11 = this.f136309i;
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(8);
        Collections.reverse(arrayList11);
        ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
        ie0.a.f(view11, "com/tencent/mm/plugin/login_exdevice/ui/LoginAsExDeviceUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        j1.d().g(new v0(str5, str6, 0, "", "", "", 0, "", true, false));
        ProgressDialog progressDialog2 = this.f136314q;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
        this.f136314q = e1.P(this, "", getString(R.string.gic), false, true, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        j1.d().s(502, this);
        j1.d().s(503, this);
        j1.d().s(701, this);
        j1.d().s(252, this);
        j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch.c.CTRL_INDEX, this);
        super.onStop();
    }
}
