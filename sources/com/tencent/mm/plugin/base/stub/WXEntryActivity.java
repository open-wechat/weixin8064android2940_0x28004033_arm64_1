package com.tencent.mm.plugin.base.stub;

import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.pluginsdk.model.app.x4;
import com.tencent.mm.pluginsdk.model.app.y4;
import com.tencent.mm.pluginsdk.model.app.z4;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ic;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import nt0.n8;
import rg0.j1;
import tw4.u7;

/* loaded from: classes9.dex */
public class WXEntryActivity extends AutoLoginActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: z */
    public static final /* synthetic */ int f88266z = 0;

    /* renamed from: e */
    public String f88267e;

    /* renamed from: f */
    public String f88268f;

    /* renamed from: g */
    public String f88269g;

    /* renamed from: h */
    public z4 f88270h;

    /* renamed from: m */
    public y4 f88272m;

    /* renamed from: o */
    public String f88274o;

    /* renamed from: p */
    public int f88275p;

    /* renamed from: q */
    public int f88276q;

    /* renamed from: r */
    public Uri f88277r;

    /* renamed from: s */
    public String f88278s;

    /* renamed from: t */
    public ProgressDialog f88279t;

    /* renamed from: v */
    public WXMediaMessage f88281v;

    /* renamed from: x */
    public String f88283x;

    /* renamed from: y */
    public String f88284y;

    /* renamed from: i */
    public boolean f88271i = false;

    /* renamed from: n */
    public final x4 f88273n = new x4();

    /* renamed from: u */
    public int f88280u = 0;

    /* renamed from: w */
    public final WeakReference f88282w = new WeakReference(this);

    public static class EntryReceiver extends BroadcastReceiver {

        /* renamed from: f */
        public static q3 f88285f;

        /* renamed from: a */
        public Context f88286a;

        /* renamed from: b */
        public String f88287b;

        /* renamed from: c */
        public int f88288c;

        /* renamed from: d */
        public String f88289d;

        /* renamed from: e */
        public long f88290e;

        public static void a(EntryReceiver entryReceiver, Context context, Intent intent) throws IOException {
            entryReceiver.f88286a = context;
            String strL = c2.l(intent, ConstantsAPI.CONTENT);
            entryReceiver.f88290e = c2.i(intent, ConstantsAPI.APP_SUPORT_CONTENT_TYPE, 0L);
            int iG = c2.g(intent, ConstantsAPI.SDK_VERSION, 0);
            entryReceiver.f88288c = iG;
            int i16 = WXEntryActivity.f88266z;
            if (!(iG >= 553713665)) {
                m2.e("MicroMsg.WXEntryActivity", "sdk version is not supported, sdkVersion = " + entryReceiver.f88288c, null);
                return;
            }
            String strL2 = c2.l(intent, ConstantsAPI.APP_PACKAGE);
            entryReceiver.f88289d = strL2;
            if (strL2 == null || strL2.length() <= 0) {
                m2.e("MicroMsg.WXEntryActivity", "unknown package, ignore", null);
                return;
            }
            if (!WXEntryActivity.O6(c2.d(intent, ConstantsAPI.CHECK_SUM), WXEntryActivity.S6(strL, entryReceiver.f88288c, entryReceiver.f88289d))) {
                m2.e("MicroMsg.WXEntryActivity", "checksum fail", null);
                return;
            }
            if (strL == null) {
                m2.e("MicroMsg.WXEntryActivity", "check appid failed, null content", null);
                return;
            }
            Uri uri = Uri.parse(strL);
            String authority = uri.getAuthority();
            try {
                entryReceiver.f88287b = uri.getQueryParameter("appid");
                m2.j("MicroMsg.WXEntryActivity", "onReceive, appId = " + entryReceiver.f88287b, null);
                String str = entryReceiver.f88287b;
                if (str == null || str.length() <= 0) {
                    m2.e("MicroMsg.WXEntryActivity", "invalid appid, ignore", null);
                    return;
                }
                if (!j1.a() || rg0.m.s()) {
                    m2.s("MicroMsg.WXEntryActivity", "not login, just save the appid : %s", entryReceiver.f88287b);
                    ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).sa(entryReceiver.f88287b);
                    return;
                }
                if (!j1.b().f345558p) {
                    m2.s("MicroMsg.WXEntryActivity", "not login accInitializing, just save the appid : %s", entryReceiver.f88287b);
                    ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).sa(entryReceiver.f88287b);
                    return;
                }
                if ("registerapp".equals(authority)) {
                    m2.j("MicroMsg.WXEntryActivity", "handle app registeration: " + entryReceiver.f88289d + ", sdkver=" + entryReceiver.f88288c, null);
                    if (!j1.a()) {
                        m2.e("MicroMsg.WXEntryActivity", "no available account", null);
                        return;
                    }
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    String str2 = entryReceiver.f88287b;
                    ((cs.c) i0Var).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str2);
                    if (mVarG == null || !x8.D0(entryReceiver.f88289d, mVarG.field_packageName)) {
                        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).sa(entryReceiver.f88287b, entryReceiver.f88289d, new f1(entryReceiver, mVarG));
                        return;
                    } else {
                        entryReceiver.b(mVarG);
                        return;
                    }
                }
                if ("unregisterapp".equals(authority)) {
                    if (!j1.a()) {
                        m2.e("MicroMsg.WXEntryActivity", "no available account", null);
                        return;
                    }
                    ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                    String str3 = entryReceiver.f88287b;
                    ((cs.c) i0Var2).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str3, false, false);
                    ds.m0 m0Var = (ds.m0) bv4.n0.c(ds.m0.class);
                    Context context2 = entryReceiver.f88286a;
                    String str4 = entryReceiver.f88289d;
                    ((cs.e) m0Var).getClass();
                    if (!com.tencent.mm.pluginsdk.model.app.j1.a(context2, mVarI, str4)) {
                        m2.e("MicroMsg.WXEntryActivity", "unreg fail, check app fail", null);
                    } else {
                        if (mVarI == null || mVarI.field_status == 5) {
                            return;
                        }
                        mVarI.field_status = 4;
                        l5.ga().update(mVarI, new String[0]);
                        com.tencent.mm.pluginsdk.ui.tools.n0.c(entryReceiver.f88287b);
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WXEntryActivity", "init: %s", e16.toString());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:129:0x00a0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void b(com.tencent.mm.pluginsdk.model.app.m r13) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 431
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXEntryActivity.EntryReceiver.b(com.tencent.mm.pluginsdk.model.app.m):void");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            if (f88285f == null) {
                f88285f = new q3("WXEntryReceiver");
            }
            if (j1.i().f345513a.f345603d) {
                f88285f.post(new e1(this, context, intent));
            } else {
                j1.i().m(new d1(this, context, intent));
            }
        }
    }

    public static boolean O6(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            m2.e("MicroMsg.WXEntryActivity", "checkSumConsistent fail, invalid arguments", null);
            return false;
        }
        if (bArr.length != bArr2.length) {
            m2.e("MicroMsg.WXEntryActivity", "checkSumConsistent fail, length is different", null);
            return false;
        }
        for (int i16 = 0; i16 < bArr.length; i16++) {
            if (bArr[i16] != bArr2[i16]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] S6(String str, int i16, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(i16);
        stringBuffer.append(str2);
        stringBuffer.append("mMcShCsTr");
        return rj.k.g(stringBuffer.toString().substring(1, 9).getBytes()).getBytes();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:412:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x027c  */
    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M6(com.tencent.mm.pluginsdk.ui.p r18, android.content.Intent r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXEntryActivity.M6(com.tencent.mm.pluginsdk.ui.p, android.content.Intent):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        if (!U6(intent, "preLogin")) {
            m2.e("MicroMsg.WXEntryActivity", "Init failed", null);
            finish();
            return false;
        }
        if (!j1.a() || rg0.m.s()) {
            m2.s("MicroMsg.WXEntryActivity", "preLogin not login, save the appid : %s", this.f88267e);
            ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).sa(this.f88267e);
        }
        if (!(this.f88275p >= 553713665)) {
            m2.e("MicroMsg.WXEntryActivity", "sdk version is not supported, sdkVersion = " + this.f88275p, null);
            finish();
            return false;
        }
        m2.j("MicroMsg.WXEntryActivity", "preLogin, appId = %s, pkg = %s, uri = %s", this.f88267e, this.f88268f, this.f88277r);
        if (this.f88277r == null) {
            m2.e("MicroMsg.WXEntryActivity", "check appid failed, null content", null);
            finish();
            return false;
        }
        if (x8.K0(this.f88267e)) {
            m2.e("MicroMsg.WXEntryActivity", "invalid appid, ignore", null);
            finish();
            return false;
        }
        if (x8.K0(this.f88268f)) {
            m2.e("MicroMsg.WXEntryActivity", "unknown package, ignore", null);
            finish();
            return false;
        }
        if (O6(c2.d(intent, ConstantsAPI.CHECK_SUM), S6(this.f88278s, this.f88275p, this.f88268f))) {
            return true;
        }
        m2.e("MicroMsg.WXEntryActivity", "preLogin, checksum fail, appId = %s, pkg = %s, uri = %s", this.f88267e, this.f88268f, this.f88277r);
        finish();
        return false;
    }

    public final void P6(n1 n1Var, Bundle bundle) throws Throwable {
        if (!j1.a()) {
            m2.s("MicroMsg.WXEntryActivity", "accHasReady not ready, do nothing", null);
            finish();
            return;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = this.f88267e;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG != null && x8.D0(this.f88268f, mVarG.field_packageName)) {
            Q6(n1Var, mVarG, bundle);
            finish();
        } else {
            this.f88279t = tw4.e1.P(getContext(), "", getString(R.string.zq), true, true, new x0(this));
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).sa(this.f88267e, this.f88268f, new y0(this, mVarG, n1Var, bundle));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:417:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x030d A[Catch: Exception -> 0x0332, TRY_LEAVE, TryCatch #13 {Exception -> 0x0332, blocks: (B:429:0x0307, B:431:0x030d), top: B:584:0x0307 }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x03ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0407 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:582:0x046e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:596:0x038f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:608:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v10, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Q6(com.tencent.mm.modelbase.n1 r31, com.tencent.mm.pluginsdk.model.app.m r32, android.os.Bundle r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXEntryActivity.Q6(com.tencent.mm.modelbase.n1, com.tencent.mm.pluginsdk.model.app.m, android.os.Bundle):boolean");
    }

    public final void R6() {
        ProgressDialog progressDialog = this.f88279t;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f88279t.dismiss();
    }

    public final void T6() {
        View viewFindViewById = findViewById(R.id.mcx);
        if (viewFindViewById == null) {
            X6();
        } else if (viewFindViewById.getVisibility() == 8) {
            X6();
        } else {
            W6();
        }
    }

    public final boolean U6(Intent intent, String str) {
        this.f88275p = c2.g(intent, ConstantsAPI.SDK_VERSION, 0);
        String strL = c2.l(intent, ConstantsAPI.CONTENT);
        this.f88278s = strL;
        if (strL != null) {
            Uri uri = Uri.parse(strL);
            this.f88277r = uri;
            this.f88274o = uri.getAuthority();
            try {
                this.f88267e = this.f88277r.getQueryParameter("appid");
                this.f88276q = c2.f(getIntent().getExtras(), "_wxapi_command_type", 0);
                this.f88268f = c2.l(intent, ConstantsAPI.APP_PACKAGE);
                this.f88269g = c2.l(intent, ConstantsAPI.TOKEN);
                if (this.f88270h == null) {
                    this.f88270h = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).ga(this.f88269g);
                }
                z4 z4Var = this.f88270h;
                m2.j("MicroMsg.WXEntryActivity", "init(%s) tokenData.token: %s, tokenData: %s, intent.packageName: %s, intent.openSDKVersion: %s", str, z4Var.f178947a, z4Var, this.f88268f, Integer.valueOf(this.f88275p));
                return true;
            } catch (Exception e16) {
                m2.e("MicroMsg.WXEntryActivity", "init: %s", e16.toString());
            }
        }
        return false;
    }

    public final void V6(int i16, int i17, String str) throws Resources.NotFoundException {
        if (ic.a(this, i16, i17, null, 4)) {
            m2.j("MicroMsg.WXEntryActivity", "mm error processor process this errcode", null);
            finish();
        } else if (!rg0.m.s()) {
            Z6(str);
        } else {
            m2.s("MicroMsg.WXEntryActivity", "account is hold, do finish", null);
            finish();
        }
    }

    public final void W6() {
        d5.c(this, d5.a(c2.e(getIntent()), -6), true, false);
        finish();
    }

    public final void X6() {
        d5.b(this, d5.a(c2.e(getIntent()), -2));
        finish();
    }

    public final void Y6() {
        try {
            if (v55.c1.f378898a.i(v55.y.RepairerConfig_Target30_AuthenticationToast_Int, 0) == 1) {
                u7.m(this, this.f88270h.f178948b + "-" + this.f88273n.f178913a);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WXEntryActivity", e16, "", new Object[0]);
        }
    }

    public final void Z6(String str) throws Resources.NotFoundException {
        a7(str, "");
    }

    public final void a7(String str, String str2) throws Resources.NotFoundException {
        Map mapC;
        int color = getResources().getColor(R.color.zy);
        if (getController() != null) {
            getController().H0(color);
        }
        R6();
        View viewFindViewById = findViewById(R.id.mcx);
        if (viewFindViewById == null) {
            co.a.makeText(getApplicationContext(), R.string.j45, 0).show();
            finish();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/WXEntryActivity", "showSpamView", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/base/stub/WXEntryActivity", "showSpamView", "(Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setMMTitle(R.string.j45);
        TextView textView = (TextView) findViewById(R.id.mtl);
        TextView textView2 = (TextView) findViewById(R.id.mtk);
        if (!x8.K0(str)) {
            if (str.startsWith("autoauth_errmsg_")) {
                str = str.substring(16);
            }
            if (str.startsWith("<e>") && (mapC = da.c(str, "e", null)) != null && !x8.K0((String) mapC.get(".e.Content"))) {
                str = (String) mapC.get(".e.Content");
            }
            if (!x8.K0(str)) {
                textView.setText(str);
            }
        }
        if (x8.K0(str2)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str2);
        }
        Button button = (Button) findViewById(R.id.aag);
        String strCa = j1.a() ? ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(this, this.f88267e) : "";
        if (x8.K0(strCa)) {
            button.setText(R.string.j3y);
        } else {
            button.setText(getString(R.string.j3y) + strCa);
        }
        button.setOnClickListener(new c1(this));
        m2.j("MicroMsg.WXEntryActivity", "showSpamView errMsg:%s, descMsg:%s, appId:%s, appName:%s", str, str2, this.f88267e, strCa);
    }

    public final String b7(String str) {
        if (x8.K0(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.WXEntryActivity", "urlEncode fail, str = %s, ex = %s", str, e16.getMessage());
            return str;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cim;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        c2.m(getIntent(), "key_auto_login_wizard_exit", true);
        m2.j("MicroMsg.WXEntryActivity", "onCreate", null);
        super.onCreate(bundle);
        setBackBtn(new u0(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(1200, this);
        R6();
        m2.j("MicroMsg.WXEntryActivity", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0 || keyEvent.getKeyCode() != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        m2.j("MicroMsg.WXEntryActivity", "user click back button", null);
        T6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.WXEntryActivity", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.WXEntryActivity", "onResume", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020c  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r12, int r13, java.lang.String r14, com.tencent.mm.modelbase.n1 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.base.stub.WXEntryActivity.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
