package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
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
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ok;
import dl.hj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

@tw4.a(19)
/* loaded from: classes13.dex */
public abstract class BaseLoginVoiceUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int L = 0;
    public SharedPreferences A;
    public yy0.f B;
    public Button C;
    public boolean E;
    public int F;
    public int G;
    public int H;

    /* renamed from: e */
    public TextView f69002e;

    /* renamed from: f */
    public Button f69003f;

    /* renamed from: g */
    public View f69004g;

    /* renamed from: h */
    public Button f69005h;

    /* renamed from: i */
    public Button f69006i;

    /* renamed from: m */
    public View f69007m;

    /* renamed from: n */
    public Button f69008n;

    /* renamed from: s */
    public String f69013s;

    /* renamed from: t */
    public String f69014t;

    /* renamed from: u */
    public String f69015u;

    /* renamed from: v */
    public String f69016v;

    /* renamed from: w */
    public String f69017w;

    /* renamed from: x */
    public ImageView f69018x;

    /* renamed from: y */
    public String f69019y;

    /* renamed from: z */
    public String f69020z;

    /* renamed from: o */
    public ProgressDialog f69009o = null;

    /* renamed from: p */
    public SecurityImage f69010p = null;

    /* renamed from: q */
    public final w5 f69011q = new w5();

    /* renamed from: r */
    public String f69012r = "";
    public String D = "";
    public final int[] I = new int[5];

    /* renamed from: J */
    public final IListener f69001J = new IListener<LoginDisasterEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.account.ui.BaseLoginVoiceUI.1
        public AnonymousClass1(BaseLoginVoiceUI this, androidx.lifecycle.y yVar) {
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
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    };
    public int K = 0;

    /* renamed from: com.tencent.mm.plugin.account.ui.BaseLoginVoiceUI$1 */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 extends IListener<LoginDisasterEvent> {
        public AnonymousClass1(BaseLoginVoiceUI this, androidx.lifecycle.y yVar) {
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
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI$1", "callback", "(Lcom/tencent/mm/autogen/events/LoginDisasterEvent;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
    }

    public static void K6(BaseLoginVoiceUI baseLoginVoiceUI, int i16) {
        Intent intent;
        baseLoginVoiceUI.I[3] = 1;
        if (i16 != 7001) {
            switch (i16) {
                case 7006:
                    intent = new Intent(baseLoginVoiceUI, (Class<?>) LoginFaceUI.class);
                    break;
                case 7007:
                    intent = new Intent(baseLoginVoiceUI, (Class<?>) LoginPasswordUI.class);
                    break;
                case 7008:
                    intent = new Intent(baseLoginVoiceUI, (Class<?>) LoginSmsUI.class);
                    break;
                default:
                    intent = null;
                    break;
            }
        } else {
            intent = new Intent(baseLoginVoiceUI, (Class<?>) LoginVoiceUI.class);
        }
        if (intent != null) {
            intent.putExtra("switch_login_wx_id", baseLoginVoiceUI.f69017w);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(baseLoginVoiceUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "jumpToOtherLogin", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseLoginVoiceUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(baseLoginVoiceUI, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "jumpToOtherLogin", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.sdk.platformtools.x3.i(new i0(baseLoginVoiceUI), 300L);
            tw4.f.f(baseLoginVoiceUI);
        }
    }

    public static void L6(BaseLoginVoiceUI baseLoginVoiceUI) {
        U6(baseLoginVoiceUI.getContext(), baseLoginVoiceUI.getString(R.string.l8n) + com.tencent.mm.sdk.platformtools.k2.d());
    }

    public static void M6(BaseLoginVoiceUI baseLoginVoiceUI) {
        baseLoginVoiceUI.getClass();
        Intent intent = new Intent(baseLoginVoiceUI, (Class<?>) LoginByMobileSendSmsUI.class);
        intent.putExtra("from_mobile", baseLoginVoiceUI.f69015u);
        intent.putExtra("switch_login_wx_id", baseLoginVoiceUI.f69017w);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(baseLoginVoiceUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "jumpToLoginSmsUp", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        baseLoginVoiceUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(baseLoginVoiceUI, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "jumpToLoginSmsUp", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void U6(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public Bitmap N6(Bitmap bitmap) {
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
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", com.tencent.mm.plugin.appbrand.jsapi.media.s5.NAME, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", com.tencent.mm.plugin.appbrand.jsapi.media.s5.NAME, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    public void O6() {
        this.f69011q.f69912b = this.f69019y.trim();
    }

    public final void P6() {
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(this);
        intentB.addFlags(67108864);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69017w)) {
            intentB.putExtra("can_finish", true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        tw4.f.i(this);
    }

    public boolean Q6(int i16, int i17, String str) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var;
        String strR;
        if (i16 == 4) {
            if (i17 != -2023) {
                w5 w5Var = this.f69011q;
                if (i17 == -205) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "summerphone MM_ERR_QQ_OK_NEED_MOBILE authTicket[%s], closeShowStyle[%s]", com.tencent.mm.sdk.platformtools.x8.G1(this.f69013s), this.f69016v);
                    w5.f69911i = w5Var;
                    Intent intent = new Intent();
                    intent.putExtra("auth_ticket", this.f69013s);
                    intent.putExtra("binded_mobile", this.f69015u);
                    intent.putExtra("close_safe_device_style", this.f69016v);
                    intent.putExtra("from_source", 2);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.y(this, intent);
                    return true;
                }
                if (i17 == -140) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69012r)) {
                        yy0.i1.e(this, str, this.f69012r);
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
                    if (i17 != -9) {
                        if (i17 != -6) {
                            if (i17 == -3) {
                                tl.a aVarB = tl.a.b(str);
                                if (aVarB != null) {
                                    aVarB.c(this, null, null);
                                    return true;
                                }
                                if (this.K < 1) {
                                    tw4.e1.i(this, R.string.c1t, R.string.gi1);
                                    this.K++;
                                } else {
                                    tw4.e1.z(this, getString(R.string.c1u), getString(R.string.gi1), getString(R.string.c1v), getString(R.string.sg), new u(this), new v(this));
                                }
                                return true;
                            }
                            if (i17 != -1) {
                                if (i17 != -311 && i17 != -310) {
                                    if (i17 == -33) {
                                        tw4.e1.m(this, R.string.ahi, R.string.aho, new x(this));
                                        return true;
                                    }
                                    if (i17 == -32) {
                                        tw4.e1.s(this, getString(R.string.ahk), "", new w(this));
                                        return true;
                                    }
                                }
                            } else if (rg0.j1.d().o() == 5) {
                                tw4.e1.i(this, R.string.h7l, R.string.h7k);
                                return true;
                            }
                        }
                        rg0.j1.d().a(701, this);
                        rg0.j1.d().a(252, this);
                        if (this.f69010p == null) {
                            this.f69010p = rw4.j.a(this, R.string.hxl, w5Var.f69918h, w5Var.f69917g, w5Var.f69915e, w5Var.f69916f, new z(this, i16), null, new a0(this), w5Var);
                        } else {
                            String str2 = w5Var.f69915e;
                            int length = w5Var.f69917g.length;
                            eo.k.c();
                            this.f69010p.b(w5Var.f69918h, w5Var.f69917g, w5Var.f69915e, w5Var.f69916f);
                        }
                        return true;
                    }
                    tw4.e1.i(this, R.string.gi0, R.string.gi1);
                    return true;
                }
            }
            rg0.m.o();
            rg0.j1.b();
            if (TextUtils.isEmpty(rg0.m.f345540w)) {
                strR = is4.a.r(this, R.string.gqn);
            } else {
                rg0.j1.b();
                strR = rg0.m.f345540w;
            }
            tw4.e1.L(this, strR, getString(R.string.yv), new b0(this), new c0(this));
            return true;
        }
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        if (!com.tencent.mm.ui.ic.a(this, i16, i17, str, 4)) {
            return this.B.c(this, new yy0.r1(i16, i17, str));
        }
        SecurityImage securityImage = this.f69010p;
        if (securityImage != null && (g0Var = securityImage.f185604n) != null) {
            g0Var.dismiss();
            securityImage.f185604n = null;
        }
        return true;
    }

    public final void R6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "requestSms %s", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        qu0.g gVar = new qu0.g(str, 16, "", 0, "");
        rg0.j1.d().g(gVar);
        this.f69009o = tw4.e1.P(this, getString(R.string.yv), getString(R.string.zq), true, true, new o(this, gVar));
    }

    public boolean S6() {
        return !com.tencent.mm.sdk.platformtools.i9.MeSetSecurityVoicePrint.h();
    }

    public final void T6(com.tencent.mm.modelsimple.v0 v0Var) {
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
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "startLauncher", "(Lcom/tencent/mm/modelsimple/NetSceneManualAuth;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "startLauncher", "(Lcom/tencent/mm/modelsimple/NetSceneManualAuth;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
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
    public void initView() {
        String strA;
        String strC;
        String stringExtra = getIntent().getStringExtra("switch_login_wx_id");
        this.f69017w = stringExtra;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            nt0.l8 l8Var = nt0.l8.f314322c;
            this.f69019y = l8Var.a("login_user_name", "");
            l8Var.a("last_login_nick_name", "");
            this.f69020z = l8Var.a("last_avatar_path", "");
            this.G = com.tencent.mm.sdk.platformtools.x8.D1(l8Var.a("last_bind_info", ""), 0);
            strA = l8Var.a("last_login_alias", "");
            if ((this.G & 1) != 0) {
                this.f69014t = l8Var.a("last_login_bind_qq", "");
            }
            if ((this.G & 4) != 0) {
                this.f69015u = l8Var.a("last_login_bind_mobile", "");
            }
            this.F = com.tencent.mm.sdk.platformtools.x8.D1(l8Var.a("last_login_use_voice", ""), 0);
        } else {
            nt0.wb wbVar = nt0.wb.f314525c;
            this.f69019y = wbVar.d(this.f69017w, "login_user_name");
            this.f69020z = wbVar.d(this.f69017w, "last_avatar_path");
            this.G = com.tencent.mm.sdk.platformtools.x8.D1(wbVar.d(this.f69017w, "last_bind_info"), 0);
            strA = wbVar.d(this.f69017w, "last_login_alias");
            if ((this.G & 1) != 0) {
                this.f69014t = wbVar.d(this.f69017w, "last_login_bind_qq");
            }
            if ((this.G & 4) != 0) {
                this.f69015u = wbVar.d(this.f69017w, "last_login_bind_mobile");
            }
            this.F = com.tencent.mm.sdk.platformtools.x8.D1(wbVar.d(this.f69017w, "last_login_use_voice"), 0);
            setBackBtn(new k0(this), R.raw.actionbar_icon_close_black);
        }
        if (this.f69019y.startsWith("wxid")) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69015u) && !this.f69015u.isEmpty()) {
                this.f69019y = this.f69015u;
            } else if (!strA.isEmpty()) {
                this.f69019y = strA;
            }
        }
        this.f69018x = (ImageView) findViewById(R.id.ht4);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69020z)) {
            try {
                rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
                String str = this.f69020z;
                ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
                Bitmap bitmapE = com.tencent.mm.modelavatar.y.e(str, null, false);
                if (bitmapE != null && bitmapE.getWidth() > 10) {
                    this.f69018x.setImageBitmap(N6(bitmapE));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LoginHistoryUI", e16, "get avatar error", new Object[0]);
            }
        }
        this.f69002e = (TextView) findViewById(R.id.iod);
        this.f69004g = findViewById(R.id.ipg);
        this.f69003f = (Button) findViewById(R.id.iox);
        this.C = (Button) findViewById(R.id.iog);
        this.f69005h = (Button) findViewById(R.id.ip3);
        this.f69006i = (Button) findViewById(R.id.ip4);
        this.f69007m = findViewById(R.id.ge2);
        this.f69008n = (Button) findViewById(R.id.ip9);
        ok.i(this.f69005h.getPaint());
        ok.i(this.f69006i.getPaint());
        ok.i(this.f69008n.getPaint());
        this.f69005h.setOnClickListener(new l0(this));
        this.f69006i.setOnClickListener(new m0(this));
        if (!com.tencent.mm.sdk.platformtools.k2.l()) {
            View view = this.f69007m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f69004g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f69003f.setVisibility(8);
        ok.i(this.f69003f.getPaint());
        boolean zBooleanValue = com.tencent.mm.sdk.platformtools.x8.Q0(this.f69019y).booleanValue();
        int[] iArr = this.I;
        if (!zBooleanValue || this.f69019y.equals(this.f69014t)) {
            iArr[2] = 2;
            this.f69002e.setText(this.f69019y);
        } else {
            iArr[2] = 1;
            TextView textView = this.f69002e;
            String strReplace = this.f69019y;
            com.tencent.mm.sdk.platformtools.g5 g5Var = new com.tencent.mm.sdk.platformtools.g5();
            if (strReplace.startsWith("+")) {
                strReplace = strReplace.replace("+", "");
                strC = com.tencent.mm.sdk.platformtools.g5.c(strReplace);
                if (strC != null) {
                    strReplace = strReplace.substring(strC.length());
                }
            } else {
                strC = "86";
            }
            textView.setText(g5Var.f(strC, strReplace));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        i1Var.f198461i = new n0(this);
        i1Var.f198469q = new o0(this);
        i1Var.f198453d = new p0(this);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69017w)) {
            this.f69008n.setOnClickListener(new k(this, i1Var));
        } else if (com.tencent.mm.sdk.platformtools.k2.l()) {
            this.f69008n.setText(R.string.l8m);
            this.f69008n.setOnClickListener(new m(this));
        } else {
            this.f69008n.setText(R.string.l8j);
            this.f69008n.setOnClickListener(new l(this));
        }
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.a07));
        hideActionbarLine();
        setBackBtnVisible(false);
        if (com.tencent.mm.sdk.platformtools.a0.f181955j) {
            ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
            com.tencent.mm.ui.nb.j(this, null);
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (oj.A() || oj.Q()) {
            vz0.y yVar = vz0.z.f387276a;
            vz0.z.a(this.C, this);
            if (oj.A() && !oj.Q()) {
                this.C.setText(getResources().getString(R.string.gi4));
            } else if (oj.Q()) {
                this.C.setText(getResources().getString(R.string.fe_));
            } else {
                this.C.setText(getResources().getString(R.string.gh_));
            }
            this.C.setOnClickListener(new n(this));
        }
        if (com.tencent.mm.sdk.platformtools.i9.LoginPasswordReset.h()) {
            this.f69005h.setVisibility(8);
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
                this.D = stringExtra;
                O6();
                return;
            }
            return;
        }
        if (i16 != 1025 || intent == null) {
            if (i16 == 31685 && intent != null && i17 == -1 && (bundleExtra = intent.getBundleExtra("result_data")) != null && bundleExtra.getString("go_next", "").equals("auth_again")) {
                O6();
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
            this.D = stringExtra2;
            O6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "AccountSyncApplication.modelCallback %s", ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa());
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        com.tencent.mm.ui.nb.e();
        this.A = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        initView();
        this.B = new yy0.f();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "onDestroy", null);
        rg0.j1.d().s(701, this);
        rg0.j1.d().s(252, this);
        yy0.f fVar = this.B;
        if (fVar != null) {
            fVar.a();
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int[] iArr = this.I;
        g0Var.c(14262, Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr[2]), Integer.valueOf(iArr[3]), Integer.valueOf(iArr[4]));
        ProgressDialog progressDialog = this.f69009o;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69009o = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            P6();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f69001J.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ArrayList arrayList = new ArrayList();
        if (S6() && this.H != 1 && (this.F & 131072) != 0) {
            tw4.h4 h4Var = new tw4.h4(this, TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL, 0);
            h4Var.f367663s = R.string.gia;
            arrayList.add(h4Var);
        }
        if (this.H != 5 && (this.F & 262144) != 0) {
            tw4.h4 h4Var2 = new tw4.h4(this, 7005, 0);
            h4Var2.f367663s = R.string.gi8;
            arrayList.add(h4Var2);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69019y)) {
            if (this.H != 2) {
                tw4.h4 h4Var3 = new tw4.h4(this, 7007, 0);
                h4Var3.f367656i = getString(R.string.gi9);
                arrayList.add(h4Var3);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69015u) && this.H != 3) {
                tw4.h4 h4Var4 = new tw4.h4(this, 7008, 0);
                h4Var4.f367656i = getString(R.string.gi_);
                arrayList.add(h4Var4);
            }
        }
        if (arrayList.size() > 1) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
            i1Var.f198461i = new d0(this, arrayList);
            i1Var.f198469q = new e0(this);
            i1Var.f198453d = new f0(this);
            this.f69003f.setVisibility(0);
            this.f69003f.setText(R.string.ghq);
            this.f69003f.setOnClickListener(new g0(this, i1Var));
        } else if (arrayList.size() > 0) {
            this.f69003f.setVisibility(0);
            this.f69003f.setText(((tw4.h4) arrayList.get(0)).getTitle());
            this.f69003f.setOnClickListener(new h0(this, arrayList));
        } else {
            this.f69003f.setVisibility(8);
        }
        this.f69001J.alive();
        rg0.j1.b();
        rg0.j1.i();
        rg0.j1.b().f345559q = "";
        rg0.j1.i();
        ((HashMap) rg0.j1.b().f345560r).clear();
        if (rg0.j1.a() && rg0.j1.b().f345558p && !this.f69019y.equals("")) {
            ProgressDialog progressDialog = this.f69009o;
            if (progressDialog == null || !progressDialog.isShowing()) {
                T6(null);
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
            aVar.E = new j0(this);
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
            ProgressDialog progressDialog = this.f69009o;
            if (progressDialog != null && progressDialog.isShowing()) {
                this.f69009o.dismiss();
                this.f69009o = null;
            }
            qu0.g gVar = (qu0.g) n1Var;
            int iP = gVar.P();
            if (iP == 13) {
                if (i17 == -36) {
                    tl.a aVarB = tl.a.b(str);
                    if (gVar.K() == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "login check state, sms up", null);
                        if (aVarB != null) {
                            aVarB.c(this, new p(this), null);
                            return;
                        }
                        tw4.e1.t(this, getString(R.string.ght), "", new q(this), null);
                    } else {
                        if (aVarB != null) {
                            aVarB.c(this, new r(this), null);
                            return;
                        }
                        R6(this.f69015u);
                    }
                }
            } else if (iP == 16) {
                if (i17 == -41) {
                    tw4.e1.i(this, R.string.hwi, R.string.hwj);
                    return;
                } else if (i17 == -75) {
                    tw4.e1.r(this, getString(R.string.hz), "");
                    return;
                } else if (i17 == -106) {
                    yy0.i1.c(this, str, 32045);
                    return;
                }
            } else if (iP == 17) {
                if (i16 == 0 && i17 == 0) {
                    new i9(new s(this), gVar.T(), gVar.S(), this.f69015u).b(this);
                    return;
                } else {
                    if (Q6(i16, i17, str)) {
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
            this.f69012r = v0Var.K();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LoginHistoryUI", "url " + this.f69012r, null);
            rg0.j1.d().s(701, this);
            rg0.j1.d().s(252, this);
            int iQ = v0Var.Q();
            w5 w5Var = this.f69011q;
            w5Var.f69918h = iQ;
            w5Var.f69915e = v0Var.P();
            w5Var.f69917g = v0Var.N();
            w5Var.f69916f = v0Var.O();
            if (i17 == -205) {
                this.f69013s = v0Var.L();
                this.f69015u = v0Var.U();
                this.f69016v = v0Var.M();
            }
            if (i16 == 4 && (i17 == -16 || i17 == -17)) {
                rg0.j1.d().g(new nt0.z9(new t(this), null));
            } else {
                z16 = false;
            }
            if (z16 || (i16 == 0 && i17 == 0)) {
                rg0.m.F();
                yy0.i1.a(this, w5Var.f69912b);
                ProgressDialog progressDialog2 = this.f69009o;
                if (progressDialog2 != null && progressDialog2.isShowing()) {
                    this.f69009o.setMessage(getString(R.string.vx));
                }
                T6(v0Var);
                if (oj.Q() || oj.A()) {
                    FoldingPhoneLoginTypeStruct foldingPhoneLoginTypeStruct = new FoldingPhoneLoginTypeStruct();
                    foldingPhoneLoginTypeStruct.f55374d = 2L;
                    foldingPhoneLoginTypeStruct.k();
                }
                if (this.H == 3) {
                    this.E = v0Var.Y();
                    if (v0Var.V()) {
                        boolean z17 = this.E;
                        Intent intent = new Intent(this, (Class<?>) RegByMobileSetPwdUI.class);
                        intent.putExtra("kintent_hint", getString(R.string.itc));
                        intent.putExtra("kintent_cancelable", z17);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "goToSetIndepPwd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "goToSetIndepPwd", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    return;
                }
                return;
            }
            ProgressDialog progressDialog3 = this.f69009o;
            if (progressDialog3 != null && progressDialog3.isShowing()) {
                this.f69009o.dismiss();
                this.f69009o = null;
            }
            if (i17 == -106) {
                yy0.i1.c(this, str, 31685);
                return;
            }
            if (i17 == -217) {
                yy0.i1.f(this, yy0.i.a(v0Var), i17);
                return;
            } else {
                if (Q6(i16, i17, str)) {
                    return;
                }
                tl.a aVarB3 = tl.a.b(str);
                if (aVarB3 != null && aVarB3.c(this, null, null)) {
                    return;
                } else {
                    Toast.makeText(this, getString(R.string.fbu, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
                }
            }
        }
        Q6(i16, i17, str);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(i01.a.class);
    }
}
