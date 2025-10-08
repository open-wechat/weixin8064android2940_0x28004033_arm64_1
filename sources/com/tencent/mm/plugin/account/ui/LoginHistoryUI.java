package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.IBinder;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.autogen.mmdata.rpt.FoldingPhoneLoginTypeStruct;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.applet.SecurityImage;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ok;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

@tw4.a(19)
/* loaded from: classes13.dex */
public class LoginHistoryUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int Z = 0;
    public String A;
    public ImageView B;
    public String C;
    public String D;
    public String E;
    public String F;
    public SharedPreferences G;
    public yy0.f H;
    public LinearLayout I;

    /* renamed from: J */
    public LinearLayout f69067J;
    public LinearLayout K;
    public MMFormInputView L;
    public MMFormVerifyCodeInputView M;
    public Button N;
    public boolean Q;
    public int R;
    public int S;
    public int T;

    /* renamed from: e */
    public TextView f69068e;

    /* renamed from: f */
    public EditText f69069f;

    /* renamed from: g */
    public Button f69070g;

    /* renamed from: h */
    public Button f69071h;

    /* renamed from: i */
    public View f69072i;

    /* renamed from: m */
    public View f69073m;

    /* renamed from: n */
    public View f69074n;

    /* renamed from: o */
    public Button f69075o;

    /* renamed from: p */
    public Button f69076p;

    /* renamed from: q */
    public View f69077q;

    /* renamed from: r */
    public Button f69078r;

    /* renamed from: w */
    public String f69083w;

    /* renamed from: x */
    public String f69084x;

    /* renamed from: y */
    public String f69085y;

    /* renamed from: z */
    public String f69086z;

    /* renamed from: s */
    public ProgressDialog f69079s = null;

    /* renamed from: t */
    public SecurityImage f69080t = null;

    /* renamed from: u */
    public final w5 f69081u = new w5();

    /* renamed from: v */
    public String f69082v = "";
    public String P = "";
    public boolean U = false;
    public List V = null;
    public final int[] W = new int[5];
    public final IListener X = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.LoginHistoryUI.1
        public AnonymousClass1(LoginHistoryUI this, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1399051904;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            hj hjVar;
            LoginDisasterEvent loginDisasterEvent = (LoginDisasterEvent) iEvent;
            if (loginDisasterEvent == null || (hjVar = loginDisasterEvent.f51830g) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/LoginHistoryUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };
    public int Y = 0;

    /* renamed from: com.tencent.mm.plugin.account.ui.LoginHistoryUI$1 */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 extends IListener<LoginDisasterEvent> {
        public AnonymousClass1(LoginHistoryUI this, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1399051904;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            hj hjVar;
            LoginDisasterEvent loginDisasterEvent = (LoginDisasterEvent) iEvent;
            if (loginDisasterEvent == null || (hjVar = loginDisasterEvent.f51830g) == null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "summerdiz loginDisasterListener callback content[%s], url[%s]", hjVar.f213040a, hjVar.f213041b);
            Intent intent = new Intent();
            intent.putExtra("key_disaster_content", hjVar.f213040a);
            intent.putExtra("key_disaster_url", hjVar.f213041b);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, DisasterUI.class).addFlags(268435456);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/LoginHistoryUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public static void K6(LoginHistoryUI loginHistoryUI) {
        W6(loginHistoryUI.getContext(), loginHistoryUI.getString(R.string.l8n) + com.tencent.mm.sdk.platformtools.k2.d());
    }

    public static void L6(LoginHistoryUI loginHistoryUI) {
        loginHistoryUI.getClass();
        Intent intent = new Intent(loginHistoryUI, (Class<?>) LoginByMobileSendSmsUI.class);
        intent.putExtra("from_mobile", loginHistoryUI.f69085y);
        intent.putExtra("switch_login_wx_id", loginHistoryUI.A);
        intent.putExtra("last_login_auth_target_username", loginHistoryUI.E);
        intent.putExtra("last_login_user_showname", loginHistoryUI.D);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(loginHistoryUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "jumpToLoginSmsUp", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginHistoryUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(loginHistoryUI, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "jumpToLoginSmsUp", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void M6(LoginHistoryUI loginHistoryUI, String str) {
        loginHistoryUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "requestSms %s", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        qu0.g gVar = new qu0.g(str, 16, "", 0, "");
        rg0.j1.d().g(gVar);
        loginHistoryUI.f69079s = tw4.e1.P(loginHistoryUI, loginHistoryUI.getString(R.string.yv), loginHistoryUI.getString(R.string.zq), true, true, new p3(loginHistoryUI, gVar));
    }

    public static void W6(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("KRightBtn", true);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public void N6() {
        rg0.j1.d().a(701, this);
        rg0.j1.d().a(252, this);
    }

    public Bitmap O6(Bitmap bitmap) {
        int width = bitmap.getWidth() - 10;
        int height = bitmap.getHeight() - 10;
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.FALSE);
        aVar.c(null);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(5);
        aVar.c(5);
        aVar.c(bitmap);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", com.tencent.mm.plugin.appbrand.jsapi.media.s5.NAME, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", com.tencent.mm.plugin.appbrand.jsapi.media.s5.NAME, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    public void P6() {
        this.f69081u.f69912b = this.C.trim();
    }

    public String Q6(String str) {
        String strC;
        com.tencent.mm.sdk.platformtools.g5 g5Var = new com.tencent.mm.sdk.platformtools.g5();
        if (this.C.startsWith("+")) {
            str = str.replace("+", "");
            strC = com.tencent.mm.sdk.platformtools.g5.c(str);
            if (strC != null) {
                str = str.substring(strC.length());
            }
        } else {
            strC = "86";
        }
        return g5Var.f(strC, str);
    }

    public final void R6() {
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
        intentB.addFlags(67108864);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            intentB.putExtra("can_finish", true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        tw4.f.i(this);
    }

    public final void S6() {
        W6(this, getString(R.string.mtg) + com.tencent.mm.sdk.platformtools.k2.d());
    }

    public final void T6(int i16) {
        Intent intent;
        this.W[3] = 1;
        if (i16 != 7001) {
            switch (i16) {
                case 7006:
                    intent = new Intent(this, (Class<?>) LoginFaceUI.class);
                    break;
                case 7007:
                    intent = new Intent(this, (Class<?>) LoginPasswordUI.class);
                    break;
                case 7008:
                    intent = new Intent(this, (Class<?>) LoginSmsUI.class);
                    break;
                default:
                    intent = null;
                    break;
            }
        } else {
            intent = new Intent(this, (Class<?>) LoginVoiceUI.class);
        }
        if (intent != null) {
            intent.putExtra("switch_login_wx_id", this.A);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "jumpToOtherLogin", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "jumpToOtherLogin", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.sdk.platformtools.x3.i(new l4(this), 300L);
            tw4.f.f(this);
        }
    }

    public boolean U6(int i16, int i17, String str) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var;
        String strR;
        if (i16 == 4) {
            if (i17 != -2023) {
                w5 w5Var = this.f69081u;
                if (i17 == -205) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "summerphone MM_ERR_QQ_OK_NEED_MOBILE authTicket[%s], closeShowStyle[%s]", com.tencent.mm.sdk.platformtools.x8.G1(this.f69083w), this.f69086z);
                    w5.f69911i = w5Var;
                    Intent intent = new Intent();
                    intent.putExtra("auth_ticket", this.f69083w);
                    intent.putExtra("binded_mobile", this.f69085y);
                    intent.putExtra("close_safe_device_style", this.f69086z);
                    intent.putExtra("from_source", 2);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.y(this, intent);
                    return true;
                }
                if (i17 == -140) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69082v)) {
                        yy0.i1.e(this, str, this.f69082v);
                    }
                    return true;
                }
                if (i17 != -100) {
                    if (i17 == -75) {
                        yy0.i1.d(this);
                        return true;
                    }
                    if (i17 == -72) {
                        tw4.e1.i(this, R.string.hxh, R.string.yv);
                        return true;
                    }
                    if (i17 == -9) {
                        tw4.e1.i(this, R.string.gi0, R.string.gi1);
                        return true;
                    }
                    if (i17 != -6) {
                        if (i17 == -3) {
                            Map mapC = com.tencent.mm.sdk.platformtools.da.c(str, "e", null);
                            if ((mapC != null ? com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".e.ShowType"), 0) : 0) == 6) {
                                tw4.e1.z(this, getString(R.string.nd2), "", getString(R.string.nd3), getString(R.string.c1v), new LoginHistoryUI$$a(), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.account.ui.LoginHistoryUI$$b
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i18) {
                                        int i19 = LoginHistoryUI.Z;
                                        this.f69087d.S6();
                                    }
                                });
                            } else {
                                int i18 = this.Y;
                                if (i18 < 1) {
                                    this.Y = i18 + 1;
                                    tl.a aVarB = tl.a.b(str);
                                    if (aVarB != null) {
                                        aVarB.c(this, null, null);
                                        return true;
                                    }
                                    tw4.e1.i(this, R.string.c1t, R.string.gi1);
                                } else {
                                    tw4.e1.z(this, getString(R.string.c1u), getString(R.string.gi1), getString(R.string.c1v), getString(R.string.sg), new x3(this), new y3(this));
                                }
                            }
                            return true;
                        }
                        if (i17 == -1) {
                            if (rg0.j1.d().o() == 5) {
                                tw4.e1.i(this, R.string.h7l, R.string.h7k);
                            } else {
                                tw4.e1.i(this, R.string.mt1, R.string.gi1);
                            }
                            return true;
                        }
                        if (i17 != -311 && i17 != -310) {
                            if (i17 == -33) {
                                tw4.e1.m(this, R.string.ahi, R.string.aho, new a4(this));
                                return true;
                            }
                            if (i17 == -32) {
                                tw4.e1.s(this, getString(R.string.ahk), "", new z3(this));
                                return true;
                            }
                        }
                    }
                    rg0.j1.d().a(701, this);
                    rg0.j1.d().a(252, this);
                    if (this.f69080t == null) {
                        this.f69080t = rw4.j.a(this, R.string.hxl, w5Var.f69918h, w5Var.f69917g, w5Var.f69915e, w5Var.f69916f, new c4(this, i16), null, new d4(this), w5Var);
                    } else {
                        String str2 = w5Var.f69915e;
                        int length = w5Var.f69917g.length;
                        eo.k.c();
                        this.f69080t.b(w5Var.f69918h, w5Var.f69917g, w5Var.f69915e, w5Var.f69916f);
                    }
                    return true;
                }
            }
            rg0.m.o();
            tl.a aVarB2 = tl.a.b(str);
            if (aVarB2 != null && aVarB2.c(this, null, null)) {
                return true;
            }
            rg0.j1.b();
            if (TextUtils.isEmpty(rg0.m.f345540w)) {
                strR = is4.a.r(this, R.string.gqn);
            } else {
                rg0.j1.b();
                strR = rg0.m.f345540w;
            }
            tw4.e1.L(this, strR, getString(R.string.yv), new e4(this), new f4(this));
            return true;
        }
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        if (!com.tencent.mm.ui.ic.a(this, i16, i17, str, 4)) {
            return this.H.c(this, new yy0.r1(i16, i17, str));
        }
        SecurityImage securityImage = this.f69080t;
        if (securityImage != null && (g0Var = securityImage.f185604n) != null) {
            g0Var.dismiss();
            securityImage.f185604n = null;
        }
        return true;
    }

    public final void V6(com.tencent.mm.modelsimple.v0 v0Var) {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "checktask LoginHistoryUI startLauncher 0x%x, stack: %s", numValueOf, new com.tencent.mm.sdk.platformtools.c4());
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
        intentB.addFlags(67108864);
        if (v0Var != null) {
            intentB.putExtra("kstyle_show_bind_mobile_afterauth", v0Var.R());
            intentB.putExtra("kstyle_bind_recommend_show", v0Var.S());
            intentB.putExtra("kstyle_bind_wording", v0Var.T());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "startLauncher", "(Lcom/tencent/mm/modelsimple/NetSceneManualAuth;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "startLauncher", "(Lcom/tencent/mm/modelsimple/NetSceneManualAuth;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bsz;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void hideVKB() {
        View currentFocus;
        IBinder windowToken;
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.I = (LinearLayout) findViewById(R.id.p6b);
        this.K = (LinearLayout) findViewById(R.id.do9);
        this.f69067J = (LinearLayout) findViewById(R.id.g5u);
        this.L = (MMFormInputView) findViewById(R.id.ipa);
        this.M = (MMFormVerifyCodeInputView) findViewById(R.id.n16);
        String stringExtra = getIntent().getStringExtra("switch_login_wx_id");
        this.A = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            setBackBtnVisible(false);
            nt0.l8 l8Var = nt0.l8.f314322c;
            this.C = l8Var.a("login_user_name", "");
            this.F = l8Var.a("last_avatar_path", "");
            this.S = com.tencent.mm.sdk.platformtools.x8.D1(l8Var.a("last_bind_info", ""), 0);
            this.D = l8Var.a("last_login_alias", "");
            this.E = l8Var.a("login_weixin_username", "");
            if ((this.S & 1) != 0) {
                this.f69084x = l8Var.a("last_login_bind_qq", "");
            }
            if ((this.S & 4) != 0) {
                this.f69085y = l8Var.a("last_login_bind_mobile", "");
            }
            this.R = com.tencent.mm.sdk.platformtools.x8.D1(l8Var.a("last_login_use_voice", ""), 0);
        } else {
            String str = this.A;
            this.E = str;
            nt0.wb wbVar = nt0.wb.f314525c;
            this.C = wbVar.d(str, "login_user_name");
            this.F = wbVar.d(this.A, "last_avatar_path");
            this.S = com.tencent.mm.sdk.platformtools.x8.D1(wbVar.d(this.A, "last_bind_info"), 0);
            this.D = wbVar.d(this.A, "last_login_alias");
            if ((this.S & 1) != 0) {
                this.f69084x = wbVar.d(this.A, "last_login_bind_qq");
            }
            if ((this.S & 4) != 0) {
                this.f69085y = wbVar.d(this.A, "last_login_bind_mobile");
            }
            this.R = com.tencent.mm.sdk.platformtools.x8.D1(wbVar.d(this.A, "last_login_use_voice"), 0);
            setBackBtn(new n4(this), R.raw.actionbar_icon_close_black);
        }
        this.B = (ImageView) findViewById(R.id.ht4);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.F)) {
            try {
                rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
                String str2 = this.F;
                ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
                Bitmap bitmapE = com.tencent.mm.modelavatar.y.e(str2, null, false);
                if (bitmapE != null && bitmapE.getWidth() > 10) {
                    this.B.setImageBitmap(O6(bitmapE));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LoginHistoryUI", e16, "get avatar error", new Object[0]);
            }
        }
        this.f69068e = (TextView) findViewById(R.id.iod);
        this.f69069f = this.L.getContentEditText();
        this.f69070g = (Button) findViewById(R.id.iol);
        this.f69072i = findViewById(R.id.ipg);
        this.f69073m = findViewById(R.id.ip2);
        this.f69074n = (Button) findViewById(R.id.mw2);
        this.f69071h = (Button) findViewById(R.id.iox);
        this.N = (Button) findViewById(R.id.iog);
        this.f69075o = (Button) findViewById(R.id.ip3);
        this.f69076p = (Button) findViewById(R.id.ip4);
        this.f69077q = findViewById(R.id.ge2);
        this.f69078r = (Button) findViewById(R.id.ip9);
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.keyboard_change_input_panel);
        if (inputPanelLinearLayout != null) {
            inputPanelLinearLayout.a(new y45.v() { // from class: com.tencent.mm.plugin.account.ui.LoginHistoryUI$$c
                @Override // y45.v
                public final void C2(boolean z16, int i16) {
                    LoginHistoryUI loginHistoryUI = this.f69088d;
                    if (z16) {
                        int i17 = LoginHistoryUI.Z;
                        loginHistoryUI.getClass();
                    } else if (loginHistoryUI.U) {
                        loginHistoryUI.U = false;
                        loginHistoryUI.T6(((tw4.h4) ((ArrayList) loginHistoryUI.V).get(0)).f367654g);
                    }
                }
            });
        }
        ok.i(this.f69075o.getPaint());
        ok.i(this.f69076p.getPaint());
        ok.i(this.f69078r.getPaint());
        this.f69075o.setOnClickListener(new o4(this));
        this.f69076p.setOnClickListener(new p4(this));
        if (!com.tencent.mm.sdk.platformtools.k2.l()) {
            View view = this.f69077q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.L.setVisibility(8);
        this.I.setVisibility(8);
        this.K.setVisibility(8);
        this.f69067J.setVisibility(8);
        this.f69070g.setVisibility(8);
        View view2 = this.f69072i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f69073m;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f69074n;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f69071h.setVisibility(8);
        ok.i(this.f69071h.getPaint());
        a45.f fVarB = a45.f.b(this.f69069f);
        fVarB.f1004f = 4;
        fVarB.f1003e = 16;
        fVarB.d(null);
        boolean zBooleanValue = com.tencent.mm.sdk.platformtools.x8.Q0(this.C).booleanValue();
        int[] iArr = this.W;
        if (!zBooleanValue || this.C.equals(this.f69084x)) {
            iArr[2] = 2;
            this.f69068e.setText(this.C);
        } else {
            iArr[2] = 1;
            this.f69068e.setText(Q6(this.C));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        i1Var.f198461i = new q4(this);
        i1Var.f198469q = new r4(this);
        i1Var.f198453d = new s4(this);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.A)) {
            this.f69078r.setOnClickListener(new l3(this, i1Var));
        } else if (com.tencent.mm.sdk.platformtools.k2.l()) {
            this.f69078r.setText(R.string.l8m);
            this.f69078r.setOnClickListener(new n3(this));
        } else {
            this.f69078r.setText(R.string.l8j);
            this.f69078r.setOnClickListener(new m3(this));
        }
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.a07));
        hideActionbarLine();
        if (com.tencent.mm.sdk.platformtools.a0.f181955j) {
            ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
            com.tencent.mm.ui.nb.j(this, null);
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (oj.A() || oj.Q()) {
            vz0.y yVar = vz0.z.f387276a;
            vz0.z.a(this.N, this);
            if (oj.A() && !oj.Q()) {
                this.N.setText(getResources().getString(R.string.gi4));
            } else if (oj.Q()) {
                this.N.setText(getResources().getString(R.string.fe_));
            } else {
                this.N.setText(getResources().getString(R.string.gh_));
            }
            this.N.setOnClickListener(new o3(this));
        }
        if (com.tencent.mm.sdk.platformtools.i9.LoginPasswordReset.h()) {
            this.f69075o.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Bundle bundleExtra;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1024 && intent != null) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("VoiceLoginAuthPwd");
                intent.getIntExtra("KVoiceHelpCode", 0);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    stringExtra.getClass();
                }
                this.P = stringExtra;
                P6();
                return;
            }
            return;
        }
        if (i16 != 1025 || intent == null) {
            if (i16 == 31685 && intent != null && i17 == -1 && (bundleExtra = intent.getBundleExtra("result_data")) != null && bundleExtra.getString("go_next", "").equals("auth_again")) {
                P6();
                return;
            }
            return;
        }
        if (i17 == 2) {
            String stringExtra2 = intent.getStringExtra("KFaceLoginAuthPwd");
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2));
            objArr[1] = Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2) ? 0 : stringExtra2.length());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "hy: onActivityResult, do faceprint auth, authPwd is null:%b, authPwd.len:%d", objArr);
            this.P = stringExtra2;
            P6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "AccountSyncApplication.modelCallback %s", ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa());
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        com.tencent.mm.ui.nb.e();
        this.G = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("login_success_need_bind_fingerprint", false)) {
            intent.getStringExtra("bind_login_fingerprint_info");
        }
        initView();
        this.H = new yy0.f();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "onDestroy", null);
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        yy0.f fVar = this.H;
        if (fVar != null) {
            fVar.a();
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int[] iArr = this.W;
        g0Var.c(14262, Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr[2]), Integer.valueOf(iArr[3]), Integer.valueOf(iArr[4]));
        ProgressDialog progressDialog = this.f69079s;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69079s = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            R6();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.X.dead();
        hideVKB();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.V = new ArrayList();
        if ((!com.tencent.mm.sdk.platformtools.i9.MeSetSecurityVoicePrint.h()) && this.T != 1 && (this.R & 131072) != 0) {
            tw4.h4 h4Var = new tw4.h4(this, TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL, 0);
            h4Var.f367663s = R.string.gia;
            ((ArrayList) this.V).add(h4Var);
        }
        if (this.T != 5 && (this.R & 262144) != 0) {
            tw4.h4 h4Var2 = new tw4.h4(this, 7005, 0);
            h4Var2.f367663s = R.string.gi8;
            ((ArrayList) this.V).add(h4Var2);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.C)) {
            if (this.T != 2) {
                tw4.h4 h4Var3 = new tw4.h4(this, 7007, 0);
                h4Var3.f367656i = getString(R.string.gi9);
                ((ArrayList) this.V).add(h4Var3);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69085y) && this.T != 3) {
                tw4.h4 h4Var4 = new tw4.h4(this, 7008, 0);
                h4Var4.f367656i = getString(R.string.gi_);
                ((ArrayList) this.V).add(h4Var4);
            }
            if (this.C.equalsIgnoreCase(this.f69084x)) {
                this.f69069f.setHint(getString(R.string.hxj));
            }
        }
        if (((ArrayList) this.V).size() > 1) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
            i1Var.f198461i = new g4(this);
            i1Var.f198469q = new h4(this);
            i1Var.f198453d = new i4(this);
            this.f69071h.setVisibility(0);
            this.f69071h.setText(R.string.ghq);
            this.f69071h.setOnClickListener(new j4(this, i1Var));
        } else if (((ArrayList) this.V).size() > 0) {
            this.f69071h.setVisibility(0);
            this.f69071h.setText(((tw4.h4) ((ArrayList) this.V).get(0)).getTitle());
            this.f69071h.setOnClickListener(new k4(this));
        } else {
            this.f69071h.setVisibility(8);
        }
        this.X.alive();
        rg0.j1.b();
        rg0.j1.i();
        rg0.j1.b().f345559q = "";
        rg0.j1.i();
        ((HashMap) rg0.j1.b().f345560r).clear();
        if (rg0.j1.a() && rg0.j1.b().f345558p && !this.C.equals("")) {
            ProgressDialog progressDialog = this.f69079s;
            if (progressDialog == null || !progressDialog.isShowing()) {
                V6(null);
                return;
            }
            return;
        }
        if (ep.a.a() == 2) {
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = c05.b.a(this).getString(R.string.b72);
            aVar.f198335s = getString(R.string.b71);
            aVar.A = false;
            aVar.f198338v = c05.b.a(this).getString(R.string.b70);
            aVar.E = new m4(this);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
            PreferenceManager.getDefaultSharedPreferences(this).edit().putLong("db_check_tip_time", System.currentTimeMillis()).commit();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        StringBuilder sb6 = new StringBuilder("Scene Type ");
        sb6.append(n1Var.getType());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", sb6.toString(), null);
        boolean z16 = true;
        if (n1Var.getType() == 145) {
            ProgressDialog progressDialog = this.f69079s;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f69079s.dismiss();
                this.f69079s = null;
            }
            qu0.g gVar = (qu0.g) n1Var;
            int iP = gVar.P();
            if (iP == 13) {
                if (i17 == -36) {
                    tl.a aVarB = tl.a.b(str);
                    if (gVar.K() == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "login check state, sms up", null);
                        if (aVarB != null) {
                            aVarB.c(this, new q3(this), null);
                            return;
                        }
                        tw4.e1.t(this, getString(R.string.ght), "", new r3(this), null);
                    } else {
                        if (aVarB != null) {
                            aVarB.c(this, new s3(this), null);
                            return;
                        }
                        tw4.e1.t(this, getString(R.string.hxd) + com.tencent.mm.sdk.platformtools.g5.h(this.f69085y), getString(R.string.hxe), new t3(this), new u3(this));
                    }
                }
                if (i17 == -106) {
                    this.M.b();
                    yy0.i1.c(this, str, 32044);
                    return;
                }
            } else if (iP == 16) {
                if (i17 == -41) {
                    tw4.e1.i(this, R.string.hwi, R.string.hwj);
                    this.M.b();
                    return;
                } else if (i17 == -75) {
                    tw4.e1.r(this, getString(R.string.hz), "");
                    this.M.b();
                    return;
                } else if (i17 == -106) {
                    yy0.i1.c(this, str, 32045);
                    this.M.b();
                    return;
                }
            } else if (iP == 17) {
                if (i16 == 0 && i17 == 0) {
                    new i9(new v3(this), gVar.T(), gVar.S(), this.f69085y).b(this);
                    return;
                } else {
                    if (U6(i16, i17, str)) {
                        return;
                    }
                    tl.a aVarB2 = tl.a.b(str);
                    if (aVarB2 != null) {
                        aVarB2.c(this, null, null);
                    }
                }
            }
        } else if (n1Var.getType() == 252 || n1Var.getType() == 701) {
            com.tencent.mm.modelsimple.v0 v0Var = (com.tencent.mm.modelsimple.v0) n1Var;
            this.f69082v = v0Var.K();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LoginHistoryUI", "url " + this.f69082v, null);
            rg0.j1.d().s(701, this);
            rg0.j1.d().s(252, this);
            int iQ = v0Var.Q();
            w5 w5Var = this.f69081u;
            w5Var.f69918h = iQ;
            w5Var.f69915e = v0Var.P();
            w5Var.f69917g = v0Var.N();
            w5Var.f69916f = v0Var.O();
            if (i17 == -205) {
                this.f69083w = v0Var.L();
                this.f69085y = v0Var.U();
                this.f69086z = v0Var.M();
            }
            if (i16 == 4 && (i17 == -16 || i17 == -17)) {
                rg0.j1.d().g(new nt0.z9(new w3(this), null));
            } else {
                z16 = false;
            }
            if (z16 || (i16 == 0 && i17 == 0)) {
                rg0.m.F();
                yy0.i1.a(this, w5Var.f69912b);
                ProgressDialog progressDialog2 = this.f69079s;
                if (progressDialog2 != null && progressDialog2.isShowing()) {
                    this.f69079s.setMessage(getString(R.string.vx));
                }
                V6(v0Var);
                if (this.T == 3) {
                    this.Q = v0Var.Y();
                    if (v0Var.V()) {
                        boolean z17 = this.Q;
                        Intent intent = new Intent(this, (Class<?>) RegByMobileSetPwdUI.class);
                        intent.putExtra("kintent_hint", getString(R.string.itc));
                        intent.putExtra("kintent_cancelable", z17);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "goToSetIndepPwd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/LoginHistoryUI", "goToSetIndepPwd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                }
                if (oj.Q() || oj.A()) {
                    FoldingPhoneLoginTypeStruct foldingPhoneLoginTypeStruct = new FoldingPhoneLoginTypeStruct();
                    foldingPhoneLoginTypeStruct.f55374d = 2L;
                    foldingPhoneLoginTypeStruct.k();
                    return;
                }
                return;
            }
            ProgressDialog progressDialog3 = this.f69079s;
            if (progressDialog3 != null && progressDialog3.isShowing()) {
                this.f69079s.dismiss();
                this.f69079s = null;
            }
            if (i17 == -106) {
                yy0.i1.c(this, str, 31685);
                return;
            }
            if (i17 == -217) {
                yy0.i1.f(this, yy0.i.a(v0Var), i17);
                return;
            } else {
                if (U6(i16, i17, str)) {
                    return;
                }
                tl.a aVarB3 = tl.a.b(str);
                if (aVarB3 != null && aVarB3.c(this, null, null)) {
                    return;
                } else {
                    co.a.makeText(this, getString(R.string.fbu, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
                }
            }
        }
        U6(i16, i17, str);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(nb3.d.class);
        hashSet.add(i01.a.class);
    }
}
