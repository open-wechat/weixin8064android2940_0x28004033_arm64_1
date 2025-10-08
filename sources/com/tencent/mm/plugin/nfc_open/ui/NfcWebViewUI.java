package com.tencent.mm.plugin.nfc_open.ui;

import android.content.Intent;
import android.nfc.Tag;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.R;
import com.tencent.mm.plugin.nfc_open.model.ApduEngineFuncListener;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.pluginsdk.ui.p;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.regex.Pattern;
import oc3.a;
import oq4.l;
import qc3.d;
import wc3.b;
import wq4.g60;
import wq4.tk4;
import wq4.yq;
import wq4.z10;

/* loaded from: classes9.dex */
public class NfcWebViewUI extends WebViewUI {

    /* renamed from: t3 */
    public static final String f143567t3 = "https://" + w9.a(R.string.fyn) + "/security/readtemplate?t=bus_recharge/index_error";

    /* renamed from: q3 */
    public String f143568q3 = null;

    /* renamed from: r3 */
    public boolean f143569r3 = false;

    /* renamed from: s3 */
    public final ApduEngineFuncListener f143570s3 = new ApduEngineFuncListener();

    public final boolean Z8() {
        try {
            if (!this.B1.j7()) {
                return false;
            }
            m2.s("MicroMsg.NfcWebViewUI", "not login", null);
            Intent intent = new Intent(this, getClass());
            intent.putExtras(getIntent());
            intent.addFlags(67108864);
            this.B1.Ed(intent);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.NfcWebViewUI", e16, "", new Object[0]);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ed A[Catch: RemoteException -> 0x00fa, TRY_ENTER, TRY_LEAVE, TryCatch #1 {RemoteException -> 0x00fa, blocks: (B:88:0x00b4, B:94:0x00ed), top: B:109:0x00b4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a9(boolean r9) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI.a9(boolean):void");
    }

    public final void b9() {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        l.u(this, "com.tencent.mm.ui.LauncherUI", intent, null);
        finish();
        overridePendingTransition(R.anim.p, R.anim.d6);
        m2.j("MicroMsg.NfcWebViewUI", "lo-nfc-setBackBtn:back click after login", null);
    }

    public final boolean c9(a aVar, String str) {
        m2.j("MicroMsg.NfcWebViewUI", "nfc-doCmd start", null);
        qc3.a aVarC = qc3.a.c();
        aVarC.getClass();
        pc3.a aVar2 = new pc3.a(1, "def", aVar);
        aVarC.b(aVar2);
        String string = aVar2.f326537g.toString();
        return !x8.K0(string) && Pattern.compile(str, 2).matcher(string).find();
    }

    public final String d9(String str) {
        m2.j("MicroMsg.NfcWebViewUI", "nfc-getCommonNfcCardGuideUrl start", null);
        this.f143568q3 = "";
        tk4 tk4Var = new tk4();
        if (!x8.K0(str)) {
            try {
                tk4Var.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                if (tk4Var.f410824d != null) {
                    boolean z16 = false;
                    for (int i16 = 0; i16 < tk4Var.f410824d.size(); i16++) {
                        yq yqVar = (yq) tk4Var.f410824d.get(i16);
                        d dVar = qc3.a.c().f335527d;
                        if (dVar != null) {
                            dVar.b();
                        }
                        if (yqVar != null && !x8.K0(yqVar.f415406e) && !x8.L0(yqVar.f415405d)) {
                            for (int i17 = 0; i17 < yqVar.f415405d.size(); i17++) {
                                if (!x8.L0(((g60) yqVar.f415405d.get(i17)).f399651d)) {
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 >= ((g60) yqVar.f415405d.get(i17)).f399651d.size()) {
                                            break;
                                        }
                                        if (((g60) yqVar.f415405d.get(i17)).f399651d.get(i18) != null && !x8.K0(((z10) ((g60) yqVar.f415405d.get(i17)).f399651d.get(i18)).f415681d) && !x8.K0(((z10) ((g60) yqVar.f415405d.get(i17)).f399651d.get(i18)).f415682e)) {
                                            if (!c9(new a(rc3.a.b(((z10) ((g60) yqVar.f415405d.get(i17)).f399651d.get(i18)).f415681d)), ((z10) ((g60) yqVar.f415405d.get(i17)).f399651d.get(i18)).f415682e)) {
                                                z16 = false;
                                                break;
                                            }
                                            z16 = true;
                                        }
                                        i18++;
                                    }
                                    if (z16) {
                                        break;
                                    }
                                }
                            }
                            if (z16) {
                                String str2 = yqVar.f415406e;
                                m2.j("MicroMsg.NfcWebViewUI", "doCardTypeReport start", null);
                                ot4.d.b(new b(this, str2), getClass().getName());
                                return yqVar.f415406e;
                            }
                        }
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.NfcWebViewUI", e16, "", new Object[0]);
                m2.e("MicroMsg.NfcWebViewUI", "[NFC] Common get nfc card type exception!" + e16.toString(), null);
                m2.e("MicroMsg.NfcWebViewUI", "isConnect:" + qc3.a.c().d(getContext()), null);
                String strF9 = f9(1);
                this.f143568q3 = strF9;
                return strF9;
            }
        }
        return this.f143568q3;
    }

    public final String e9(String str) {
        m2.j("MicroMsg.NfcWebViewUI", "nfc-getDebugNfcCardGuideUrl start", null);
        this.f143568q3 = "";
        try {
            String[] strArrSplit = str.split(" ");
            if (strArrSplit != null && strArrSplit.length > 1) {
                int i16 = 0;
                boolean zC9 = false;
                while (i16 < strArrSplit.length - 1) {
                    String str2 = strArrSplit[i16];
                    int i17 = i16 + 1;
                    zC9 = c9(new a(rc3.a.b(str2)), strArrSplit[i17]);
                    if (!zC9) {
                        break;
                    }
                    i16 = i17 + 1;
                }
                if (zC9) {
                    String str3 = strArrSplit[strArrSplit.length - 1];
                    this.f143568q3 = str3;
                    return str3;
                }
            }
            return this.f143568q3;
        } catch (Exception e16) {
            m2.n("MicroMsg.NfcWebViewUI", e16, "", new Object[0]);
            m2.e("MicroMsg.NfcWebViewUI", "[NFC] Debug get nfc card type exception!" + e16.toString(), null);
            m2.e("MicroMsg.NfcWebViewUI", "isConnect:" + qc3.a.c().d(getContext()), null);
            String strF9 = f9(1);
            this.f143568q3 = strF9;
            return strF9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String f9(int r3) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI.f143567t3
            r0.<init>(r1)
            java.lang.String r1 = "&type="
            r0.append(r1)
            r0.append(r3)
            boolean r3 = com.tencent.mm.sdk.platformtools.a0.f181956k
            if (r3 != 0) goto L21
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.k2.d()
            java.lang.String r1 = "zh_CN"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L21
            goto L2d
        L21:
            boolean r3 = com.tencent.mm.sdk.platformtools.k2.m()
            if (r3 == 0) goto L2b
            java.lang.String r1 = "zh_TW"
            goto L2d
        L2b:
            java.lang.String r1 = "en"
        L2d:
            java.lang.String r3 = "&lang="
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI.f9(int):java.lang.String");
    }

    public final boolean g9(Intent intent) {
        if (intent == null) {
            m2.e("MicroMsg.NfcWebViewUI", "intent is null", null);
            return true;
        }
        try {
            Iterator<String> it = intent.getExtras().keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next != null && !next.startsWith("android.nfc")) {
                    m2.e("MicroMsg.NfcWebViewUI", "extra wrong key = ".concat(next), null);
                    it.remove();
                }
            }
            Parcelable parcelableJ = c2.j(intent, "android.nfc.extra.TAG");
            if (((parcelableJ == null || !(parcelableJ instanceof Tag)) ? null : (Tag) parcelableJ) != null) {
                return false;
            }
            m2.e("MicroMsg.NfcWebViewUI", "tag is null", null);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.NfcWebViewUI", "judgeIllegalCall e:%s", e16);
            return true;
        }
    }

    public void h9(p pVar, Intent intent) {
        if (pVar.ordinal() != 0) {
            finish();
            return;
        }
        Parcelable parcelableJ = c2.j(intent, "android.nfc.extra.TAG");
        Tag tag = (parcelableJ == null || !(parcelableJ instanceof Tag)) ? null : (Tag) parcelableJ;
        if (tag == null) {
            m2.e("MicroMsg.NfcWebViewUI", "[NFC]tag is null", null);
            return;
        }
        try {
            qc3.a.c().e(tag);
            m2.j("MicroMsg.NfcWebViewUI", "[NFC] connect status : " + qc3.a.c().a(getContext()), null);
        } catch (Exception unused) {
            m2.e("MicroMsg.NfcWebViewUI", "exp protect", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void o8() throws InterruptedException {
        super.o8();
        if (Z8()) {
            finish();
            m2.s("MicroMsg.NfcWebViewUI", "not login, go to SimpleLogin", null);
        } else {
            h9(p.LOGIN_OK, getIntent());
            a9(false);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f143569r3) {
            b9();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws InterruptedException {
        Intent intent = getIntent();
        if (g9(intent)) {
            m2.e("MicroMsg.NfcWebViewUI", "onCreate judgeIllegalCall finish", null);
            try {
                intent.putExtra("key_trust_url", false);
            } catch (Exception unused) {
            }
            super.onCreate(bundle);
            finish();
            return;
        }
        intent.putExtra("key_trust_url", false);
        super.onCreate(bundle);
        this.f143570s3.alive();
        m2.j("MicroMsg.NfcWebViewUI", "onCreate, intent action = " + intent.getAction(), null);
        setBackBtn(new wc3.a(this));
        getIntent().putExtra("showShare", false);
        M7(false);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onDestroy();
        this.f143570s3.dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (g9(intent)) {
            m2.e("MicroMsg.NfcWebViewUI", "onNewIntent judgeIllegalCall finish", null);
            return;
        }
        intent.putExtra("key_trust_url", false);
        super.onNewIntent(intent);
        String strT7 = t7();
        setIntent(intent);
        if (!x8.K0(strT7) && x8.K0(t7())) {
            intent.putExtra("rawUrl", strT7);
        }
        int iG = c2.g(intent, "wizard_activity_result_code", Integer.MAX_VALUE);
        m2.j("MicroMsg.NfcWebViewUI", "onNewIntent, resultCode = " + iG, null);
        if (iG != Integer.MAX_VALUE) {
            this.f143569r3 = true;
        }
        if (iG == -1) {
            h9(p.LOGIN_OK, intent);
        } else if (iG == 0) {
            Z8();
            return;
        } else if (iG == 1) {
            h9(p.LOGIN_CANCEL, intent);
        }
        a9(true);
        m2.j("Foreground dispatch", "Discovered tag with intent: " + intent, null);
    }
}
