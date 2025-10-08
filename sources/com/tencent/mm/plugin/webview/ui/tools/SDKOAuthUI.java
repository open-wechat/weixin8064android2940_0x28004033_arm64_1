package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetAppSettingEvent;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import wq4.jj5;
import wq4.vl4;
import wq4.yl4;
import wq4.zp4;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes6.dex */
public final class SDKOAuthUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static int K;
    public String B;
    public String C;
    public int D;
    public int E;
    public String F;
    public String G;
    public SendAuth.Options H;

    /* renamed from: e */
    public String f173663e;

    /* renamed from: f */
    public SendAuth.Req f173664f;

    /* renamed from: g */
    public int f173665g;

    /* renamed from: h */
    public int f173666h;

    /* renamed from: i */
    public int f173667i;

    /* renamed from: m */
    public com.tencent.mm.ui.widget.dialog.r3 f173668m;

    /* renamed from: n */
    public r2 f173669n;

    /* renamed from: o */
    public o55.r f173670o;

    /* renamed from: p */
    public OpenSdkFaceDetectInfoLayout f173671p;

    /* renamed from: q */
    public View f173672q;

    /* renamed from: r */
    public boolean f173673r;

    /* renamed from: t */
    public boolean f173675t;

    /* renamed from: u */
    public com.tencent.mm.plugin.webview.model.f3 f173676u;

    /* renamed from: v */
    public long f173677v;

    /* renamed from: y */
    public String f173680y;

    /* renamed from: z */
    public String f173681z;

    /* renamed from: s */
    public int f173674s = 0;

    /* renamed from: w */
    public final boolean f173678w = true;

    /* renamed from: x */
    public boolean f173679x = false;
    public int A = 2;
    public final LinkedList I = new LinkedList();

    /* renamed from: J */
    public final tw4.t4 f173662J = new g2(this);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static void K6(SDKOAuthUI sDKOAuthUI, yl4 yl4Var, jj5 jj5Var, boolean z16) {
        boolean z17;
        ?? r46;
        ?? r06;
        String str;
        String str2;
        sDKOAuthUI.getClass();
        if (yl4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "fillNewOauthPage: do not get scope request for user info", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "disagreeBtnCallback click", null);
        Iterator it = jj5Var.f402442d.iterator();
        while (true) {
            z17 = true;
            if (!it.hasNext()) {
                r46 = false;
                break;
            } else if (com.tencent.mm.plugin.webview.model.f3.p((yl4) it.next())) {
                r46 = true;
                break;
            }
        }
        if (r46 == true) {
            LinkedList linkedList = sDKOAuthUI.I;
            if (z16) {
                com.tencent.mm.plugin.webview.model.f3.a(jj5Var, linkedList);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "add scopes to userHasSelectedScopes, userHasSelectedScopes = %s", com.tencent.mm.plugin.webview.model.f3.l(linkedList));
            }
            if (!z16 && yl4Var.f415318f == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "user disagree + but must agree => cancel", null);
                sDKOAuthUI.L6(-4);
                sDKOAuthUI.finish();
                return;
            }
            Iterator it5 = jj5Var.f402442d.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    r06 = false;
                    break;
                }
                yl4 yl4Var2 = (yl4) it5.next();
                if ((yl4Var2 != null && ("snsapi_friend".equals(yl4Var2.f415316d) || "snsapi_wxaapp_info".equals(yl4Var2.f415316d))) != false) {
                    r06 = true;
                    break;
                }
            }
            if (r06 != true && !com.tencent.mm.plugin.webview.model.f3.m(jj5Var)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "only show page 1", null);
                if (com.tencent.mm.plugin.webview.model.f3.b(jj5Var, sDKOAuthUI.f173679x).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "go to SDKOAuthAppDataUI", null);
                    sDKOAuthUI.a7(jj5Var, SDKOAuthAppDataUI.class, sDKOAuthUI.f173669n.f176647h, 7, "snsapi_friend");
                    com.tencent.mm.plugin.webview.model.f3.g(sDKOAuthUI);
                    return;
                }
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "only page 1 + no need to show appDataUI => cancel", null);
                    sDKOAuthUI.L6(-4);
                    sDKOAuthUI.finish();
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "check policy and try to send result", null);
                LinkedList linkedList2 = new LinkedList();
                com.tencent.mm.plugin.webview.model.f3.a(jj5Var, linkedList2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "try to send result, isFromQRCodeScan = %s, scopeSize = %s", Boolean.valueOf(sDKOAuthUI.f173679x), Integer.valueOf(linkedList.size()));
                sDKOAuthUI.N6();
                sDKOAuthUI.f173668m = tw4.e1.P(sDKOAuthUI, null, sDKOAuthUI.getString(R.string.zq), true, true, new f2(sDKOAuthUI));
                if (sDKOAuthUI.f173679x) {
                    sDKOAuthUI.f173676u.i(1, linkedList2, sDKOAuthUI.f173669n.f176647h, sDKOAuthUI.f173681z, null, false);
                    return;
                } else {
                    SendAuth.Req req = sDKOAuthUI.f173664f;
                    sDKOAuthUI.f173676u.j(1, linkedList2, sDKOAuthUI.f173669n.f176647h, sDKOAuthUI.B, sDKOAuthUI.D, null, Boolean.FALSE, req != null ? req.isOption1 : false);
                    return;
                }
            }
            vk4.b.INSTANCE.a(sDKOAuthUI.f173663e, sDKOAuthUI.f173677v, z16 ? 1 : 0, sDKOAuthUI.A, 2, 1, 0);
            Iterator it6 = jj5Var.f402442d.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    z17 = false;
                    break;
                } else {
                    yl4 yl4Var3 = (yl4) it6.next();
                    if ((yl4Var3 != null && ("snsapi_friend".equals(yl4Var3.f415316d) || "snsapi_wxaapp_info".equals(yl4Var3.f415316d))) != false) {
                        break;
                    }
                }
            }
            if (z17) {
                if (com.tencent.mm.plugin.webview.model.f3.n("snsapi_friend", jj5Var.f402442d) != null) {
                    str2 = "snsapi_friend";
                } else if (com.tencent.mm.plugin.webview.model.f3.n("snsapi_wxaapp_info", jj5Var.f402442d) != null) {
                    str2 = "snsapi_wxaapp_info";
                } else {
                    str = "";
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "has friend info, scope = %s", str);
                    sDKOAuthUI.a7(jj5Var, SDKOAuthFriendUI.class, sDKOAuthUI.f173669n.f176647h, 0, str);
                }
                str = str2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "has friend info, scope = %s", str);
                sDKOAuthUI.a7(jj5Var, SDKOAuthFriendUI.class, sDKOAuthUI.f173669n.f176647h, 0, str);
            } else if (com.tencent.mm.plugin.webview.model.f3.m(jj5Var)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "has other info", null);
                sDKOAuthUI.a7(jj5Var, SDKOAuthOtherUI.class, sDKOAuthUI.f173669n.f176647h, 0, "");
            }
            com.tencent.mm.plugin.webview.model.f3.g(sDKOAuthUI);
        }
    }

    public final void L6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "dealWithCancel", null);
        if (this.f173679x) {
            rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.l1(2, this.f173681z, null, 0));
            return;
        }
        if (this.f173664f == null) {
            return;
        }
        String strP6 = P6(this.f173663e);
        String str = this.f173663e;
        SendAuth.Req req = this.f173664f;
        rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.n1(2, str, req.state, strP6, null, 0, req.extData, this.f173676u.f172843i, this.B, this.D, req.isOption1));
        SendAuth.Resp resp = new SendAuth.Resp();
        SendAuth.Req req2 = this.f173664f;
        resp.transaction = req2.transaction;
        resp.errCode = i16;
        resp.lang = "zh_CN";
        resp.country = "";
        resp.state = req2.state;
        O6(strP6, resp);
    }

    public final void M6(int i16, String str) {
        String strP6 = P6(this.f173663e);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strP6)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "dealWithError pkg nil", null);
            return;
        }
        SendAuth.Resp resp = new SendAuth.Resp();
        SendAuth.Req req = this.f173664f;
        resp.transaction = req.transaction;
        resp.errCode = i16;
        resp.errStr = str;
        resp.lang = "zh_CN";
        resp.country = "";
        resp.state = req.state;
        O6(strP6, resp);
    }

    public final void N6() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173668m;
        if (r3Var != null && r3Var.isShowing()) {
            this.f173668m.dismiss();
        }
    }

    public final void O6(String str, SendAuth.Resp resp) {
        if (this.f173673r) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "doCallback has callback", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "doCallback pkg is empty", null);
            return;
        }
        this.f173673r = true;
        this.f173676u.f172840f = true;
        Bundle bundle = new Bundle();
        resp.toBundle(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = str;
        args.bundle = bundle;
        SendAuth.Options options = this.H;
        if (options != null && !com.tencent.mm.sdk.platformtools.x8.K0(options.callbackClassName)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "doCallback options.callbackClassName:" + this.H.callbackClassName + "  options.callbackFlags:" + this.H.callbackFlags, null);
            SendAuth.Options options2 = this.H;
            args.targetClassName = options2.callbackClassName;
            args.flags = options2.callbackFlags;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "doCallback pkg:" + str, null);
        MMessageActV2.send(this, args);
    }

    public final String P6(String str) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (mVarI != null) {
            return mVarI.field_packageName;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SdkOAuthUI", "dealWithCancel getAppInfo null; appid: %s", str);
        return null;
    }

    public final int Q6() {
        return this.f173678w ? 2 : 1;
    }

    public final void R6() {
        if (this.f173675t) {
            return;
        }
        if (this.f173669n.getCount() >= K) {
            View viewFindViewById = findViewById(R.id.cm4);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.otw);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = findViewById(R.id.otx);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById4 = findViewById(R.id.cm4);
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById5 = findViewById(R.id.otw);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById6 = findViewById(R.id.otx);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "handleAvatarBound", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void S6() throws NoSuchAlgorithmException {
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        com.tencent.mm.ui.y9 controller = getController();
        Object obj = u3.j.f369215a;
        controller.X0(this, u3.f.a(this, R.color.aaw));
        getController().F0(u3.f.a(this, R.color.aaw));
        String strG = null;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "start, hasSetUin fail", null);
            co.a.makeText(this, R.string.c_, 1).show();
            return;
        }
        this.f173673r = false;
        Intent intent = getIntent();
        this.f173679x = intent.getBooleanExtra("auth_from_scan", false);
        this.f173677v = System.currentTimeMillis();
        SendAuth.Options options = new SendAuth.Options();
        this.H = options;
        options.fromBundle(intent.getExtras());
        this.B = intent.getStringExtra("key_open_sdk_token");
        this.C = intent.getStringExtra("key_open_sdk_pkg_name");
        this.D = intent.getIntExtra("key_open_sdk_authentication_result", -1);
        this.E = intent.getIntExtra("key_open_sdk_version", 0);
        Boolean boolValueOf = Boolean.valueOf(this.f173679x);
        SendAuth.Options options2 = this.H;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "init isFromQRCodeScan %b  options.callbackClassName:%s, options.callbackFlags:%d, pkgName:%s, authenticationResult:%d, openSDKVersion:%d", boolValueOf, options2.callbackClassName, Integer.valueOf(options2.callbackFlags), this.C, Integer.valueOf(this.D), Integer.valueOf(this.E));
        boolean z16 = this.f173679x;
        vk4.b bVar = vk4.b.INSTANCE;
        if (z16) {
            this.A = 3;
            String stringExtra = intent.getStringExtra("auth_raw_url");
            this.f173681z = stringExtra;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "doQRCodeOauthAuthorize url: %s", stringExtra);
            if (!U6()) {
                Z6();
            }
            zp4 zp4Var = new zp4();
            int i16 = this.f173674s;
            zp4Var.f416312e = i16;
            zp4Var.f416311d = i16 > 0;
            rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.k1(stringExtra, zp4Var));
            if (this.f173676u == null) {
                this.f173676u = new com.tencent.mm.plugin.webview.model.f3(this, true, null, this.f173681z);
            }
            bVar.c(3, "");
        } else {
            Bundle extras = getIntent().getExtras();
            String string = extras.getString(ConstantsAPI.CONTENT);
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "init content is nil", null);
                return;
            }
            String queryParameter = Uri.parse(string).getQueryParameter("appid");
            this.f173663e = queryParameter;
            if (com.tencent.mm.sdk.platformtools.x8.K0(queryParameter)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "parseAppId try case not sensitive, content:%s", string);
                this.f173663e = Uri.parse(string.toLowerCase()).getQueryParameter("appid");
            }
            if (this.f173664f == null) {
                String str = this.f173663e;
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
                if (mVarI != null && com.tencent.mm.sdk.platformtools.x8.K0(mVarI.field_openId)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "checkGetAppSetting appId: %s ", str);
                    GetAppSettingEvent getAppSettingEvent = new GetAppSettingEvent();
                    getAppSettingEvent.f51726g.f213031a = str;
                    getAppSettingEvent.e();
                }
                this.f173664f = new SendAuth.Req(extras);
            }
            bVar.c(2, this.f173664f.extData);
            if (this.f173676u == null) {
                String str2 = this.f173663e;
                SendAuth.Req req = this.f173664f;
                this.f173676u = new com.tencent.mm.plugin.webview.model.f3(this, str2, req.transaction, req.state, req.extData);
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f173664f.scope) || !this.f173664f.scope.contains("snsapi_wxaapp_info") || this.f173664f.scope.equals("snsapi_wxaapp_info")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "init success, doSDKOauthAuthorize", null);
                String str3 = this.f173663e;
                String strP6 = P6(str3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "doSDKOauthAuthorize appid: %s, extData\uff1a%s", str3, this.f173664f.extData);
                if (!U6()) {
                    Z6();
                }
                SendAuth.Req req2 = this.f173664f;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strP6)) {
                    Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(this, strP6, false);
                    if (signatureArrA == null || signatureArrA.length == 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "getSignature signatures failed", null);
                    } else {
                        strG = rj.k.g(signatureArrA[0].toByteArray());
                    }
                }
                String str4 = strG;
                String str5 = this.B;
                int i17 = this.D;
                zp4 zp4Var2 = new zp4();
                int i18 = this.f173674s;
                zp4Var2.f416312e = i18;
                zp4Var2.f416311d = i18 > 0;
                rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.m1(str3, req2, strP6, str4, str5, i17, zp4Var2));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "init check SCOPE_GET_WXAAPP_INFO fail", null);
                M6(-1000, String.format(getContext().getResources().getString(R.string.l8d), "snsapi_wxaapp_info"));
                finish();
            }
        }
        W6();
    }

    public final boolean T6(int i16) {
        if (i16 == 1 || i16 == 2 || i16 == 7 || i16 == 8) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "isNetworkAvailable false, errType = " + i16, null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "isNetworkAvailable false, not connected", null);
        return false;
    }

    public final boolean U6() {
        int i16 = this.f173674s;
        return i16 == 3 || i16 == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V6(int r23, int r24, java.lang.String r25, wq4.jj5 r26) {
        /*
            Method dump skipped, instructions count: 1375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.SDKOAuthUI.V6(int, int, java.lang.String, wq4.jj5):void");
    }

    public final void W6() {
        int i16 = getResources().getConfiguration().orientation;
        View viewFindViewById = findViewById(R.id.ioq);
        if (viewFindViewById != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.bottomMargin = i16 == 2 ? is4.a.b(this, 12) : i16 == 1 ? is4.a.b(this, 96) : 0;
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    public final void X6() {
        View view = this.f173672q;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        k2 k2Var = new k2(this);
        int i16 = getResources().getConfiguration().orientation;
        if (i16 == 2) {
            k2Var.invoke(Integer.valueOf(R.id.u2r), Integer.valueOf(R.dimen.aod));
            k2Var.invoke(Integer.valueOf(R.id.si1), Integer.valueOf(R.dimen.aoh));
            k2Var.invoke(Integer.valueOf(R.id.u2s), Integer.valueOf(R.dimen.aof));
        } else if (i16 == 1) {
            k2Var.invoke(Integer.valueOf(R.id.u2r), Integer.valueOf(R.dimen.aoc));
            k2Var.invoke(Integer.valueOf(R.id.si1), Integer.valueOf(R.dimen.aog));
            k2Var.invoke(Integer.valueOf(R.id.u2s), Integer.valueOf(R.dimen.aoe));
        }
    }

    public final void Y6(String str, boolean z16) {
        tw4.e1.s(this, str, getString(R.string.l8b), new d2(this, str, z16));
    }

    public final void Z6() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173668m;
        if (r3Var == null || r3Var.isShowing()) {
            this.f173668m = tw4.e1.P(this, null, getString(R.string.hdm), true, true, new e2(this));
        } else {
            this.f173668m.show();
        }
    }

    public final void a7(jj5 jj5Var, Class cls, int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "startScopeActivity  cls:" + cls + "  scope:" + str, null);
        Intent intent = new Intent(this, (Class<?>) cls);
        intent.putExtra("0", this.f173663e);
        SendAuth.Req req = this.f173664f;
        if (req != null) {
            intent.putExtra("1", req.transaction);
            intent.putExtra("4", this.f173664f.state);
            intent.putExtra("7", this.f173664f.extData);
            intent.putExtra("auth_isoption1", this.f173664f.isOption1);
        }
        intent.putExtra("3", i16);
        intent.putExtra("5", i17);
        intent.putExtra("auth_from_scan", this.f173679x);
        intent.putExtra("auth_raw_url", this.f173681z);
        intent.putExtra("has_selected_scope", this.I);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.B)) {
            intent.putExtra("key_open_sdk_token", this.B);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.C)) {
            intent.putExtra("key_open_sdk_pkg_name", this.C);
        }
        intent.putExtra("key_open_sdk_authentication_result", this.D);
        intent.putExtra("key_open_sdk_version", this.E);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("auth_scope", str);
        }
        SendAuth.Options options = this.H;
        if (options != null && !com.tencent.mm.sdk.platformtools.x8.K0(options.callbackClassName)) {
            Bundle bundle = new Bundle();
            this.H.toBundle(bundle);
            intent.putExtra("send_auth_option", bundle);
        }
        try {
            intent.putExtra("2", jj5Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "SdkOauthAuthorizeResp toByteArray failed", null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;IILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;IILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void b7(jj5 jj5Var, Class cls, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "startScopeActivity %s", cls.getSimpleName());
        Intent intent = new Intent(this, (Class<?>) cls);
        intent.putExtra("0", this.f173663e);
        intent.putExtra("has_selected_scope", this.I);
        SendAuth.Req req = this.f173664f;
        if (req != null) {
            intent.putExtra("1", req.transaction);
            intent.putExtra("4", this.f173664f.state);
            intent.putExtra("7", this.f173664f.extData);
            intent.putExtra("auth_isoption1", this.f173664f.isOption1);
        }
        intent.putExtra("auth_from_scan", this.f173679x);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("auth_scope", str);
        }
        intent.putExtra("auth_raw_url", this.f173681z);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.B)) {
            intent.putExtra("key_open_sdk_token", this.B);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.C)) {
            intent.putExtra("key_open_sdk_pkg_name", this.C);
        }
        intent.putExtra("key_open_sdk_authentication_result", this.D);
        intent.putExtra("key_open_sdk_version", this.E);
        SendAuth.Options options = this.H;
        if (options != null && !com.tencent.mm.sdk.platformtools.x8.K0(options.callbackClassName)) {
            Bundle bundle = new Bundle();
            this.H.toBundle(bundle);
            intent.putExtra("send_auth_option", bundle);
        }
        try {
            intent.putExtra("2", jj5Var.toByteArray());
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "SdkOauthAuthorizeResp toByteArray failed", null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthUI", "startScopeActivity", "(Lcom/tencent/mm/protocal/protobuf/SdkOauthAuthorizeResp;Ljava/lang/Class;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cil;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet();
        hashSet.add(t2.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws NoSuchAlgorithmException {
        LinkedList linkedList;
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 6) {
            if (i16 != 9) {
                return;
            }
            HashMap map = (HashMap) gj4.a.a(intent != null ? intent.getExtras() : null);
            String str = map.get("err_msg") instanceof String ? (String) map.get("err_msg") : "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "face detect errCode %s, errMsg=%s", map.get("err_code"), str);
            if (i17 == -1) {
                this.f173674s = 1;
                this.f173671p.setVisibility(8);
                S6();
                return;
            } else {
                if (i17 == 1) {
                    this.f173674s = 2;
                    if (!this.f173679x) {
                        M6(-1, str);
                    }
                    S6();
                    finish();
                    return;
                }
                if (i17 == 0) {
                    this.f173674s = 3;
                    L6(-2);
                    S6();
                    finish();
                    return;
                }
                return;
            }
        }
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "Create avatar cancel or failed", null);
            return;
        }
        vl4 vl4Var = new vl4();
        vl4Var.f412615d = intent.getIntExtra(gl.d4.COL_ID, -1);
        vl4Var.f412616e = intent.getStringExtra("nickname");
        vl4Var.f412617f = intent.getStringExtra("avatarurl");
        vl4Var.f412618g = null;
        r2 r2Var = this.f173669n;
        if (r2Var != null) {
            r2Var.getClass();
            if (vl4Var.f412615d == -1 || (linkedList = r2Var.f176643d) == null || linkedList.size() >= K) {
                z16 = false;
            } else {
                linkedList.add(vl4Var);
                z16 = true;
            }
            if (z16) {
                this.f173669n.f176647h = vl4Var.f412615d;
                R6();
                this.f173669n.notifyDataSetChanged();
                return;
            }
        }
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f173669n == null);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SdkOAuthUI", "onActivityResult mAvatarAdapter == null:%b", objArr);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        W6();
        X6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "onCreate", null);
        super.onCreate(bundle);
        rg0.j1.d().a(1346, this);
        rg0.j1.d().a(1388, this);
        rg0.j1.d().a(2700, this);
        rg0.j1.d().a(2543, this);
        rg0.j1.d().a(1137, this);
        setMMTitle("");
        S6();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.add(0, 1, 0, getString(R.string.h88));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "onDestroy", null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f173668m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        rg0.j1.d().s(1388, this);
        rg0.j1.d().s(1346, this);
        rg0.j1.d().s(2700, this);
        rg0.j1.d().s(2543, this);
        rg0.j1.d().s(1137, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        vk4.b.INSTANCE.a(this.f173663e, this.f173677v, 0, this.A, Q6(), 1, 0);
        L6(-2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "key back click", null);
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "onResume", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x030b  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.os.Bundle, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r26, int r27, java.lang.String r28, com.tencent.mm.modelbase.n1 r29) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.SDKOAuthUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "onStart", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SdkOAuthUI", "onStop", null);
    }
}
