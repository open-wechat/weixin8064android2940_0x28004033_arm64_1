package com.tencent.mm.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CheckMobileSpaceEvent;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;
import com.tencent.mm.plugin.setting.ui.setting.SettingsAccountInfoUI;
import com.tencent.mm.plugin.setting.ui.setting.SettingsModifyAliasUI;
import com.tencent.mm.plugin.setting.ui.setting.SettingsModifyEmailAddrUI;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes9.dex */
public class f7 {

    /* renamed from: a */
    public final MMFragmentActivity f195460a;

    /* renamed from: b */
    public final d8 f195461b;

    /* renamed from: d */
    public View f195463d;

    /* renamed from: e */
    public MMLimitedClearEditText f195464e;

    /* renamed from: f */
    public com.tencent.mm.ui.widget.dialog.g0 f195465f;

    /* renamed from: g */
    public ProgressDialog f195466g;

    /* renamed from: h */
    public boolean f195467h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f195468i;

    /* renamed from: l */
    public final IListener f195471l;

    /* renamed from: m */
    public int f195472m;

    /* renamed from: n */
    public final IListener f195473n;

    /* renamed from: c */
    public dl.ah f195462c = null;

    /* renamed from: j */
    public boolean f195469j = false;

    /* renamed from: k */
    public long f195470k = 0;

    public f7(MMFragmentActivity mMFragmentActivity, d8 d8Var) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f195471l = new GlobalAlertMgr$1(this, b0Var);
        this.f195472m = 0;
        this.f195473n = new IListener<CheckMobileSpaceEvent>(b0Var) { // from class: com.tencent.mm.ui.GlobalAlertMgr$11
            {
                this.__eventId = -2026915730;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                this.f185148d.f195472m = ((CheckMobileSpaceEvent) iEvent).f51399g.f213975a;
                return false;
            }
        };
        this.f195460a = mMFragmentActivity;
        this.f195461b = d8Var;
    }

    public static long a(f7 f7Var) {
        f7Var.getClass();
        boolean zEquals = "1".equals(qy1.d.g().j("clicfg_storage_alert_clean_cache_android", "1", false, true));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "storageDisableAlert, use = " + zEquals, null);
        if (!zEquals) {
            return -1L;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentCleanCacheService", "cleanCache", null);
        com.tencent.mm.vfs.r6[] r6VarArrE = new com.tencent.mm.vfs.r6(vj0.b.h0()).E();
        long j16 = 0;
        if (r6VarArrE != null) {
            for (com.tencent.mm.vfs.r6 r6Var : r6VarArrE) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentCleanCacheService", "delete log file " + r6Var.o(), null);
                long jZ = r6Var.z();
                if (r6Var.l()) {
                    j16 += jZ;
                }
            }
        }
        com.tencent.mm.vfs.r6[] r6VarArrE2 = new com.tencent.mm.vfs.r6(com.tencent.mm.storage.b3.f183249a).E();
        if (r6VarArrE2 != null) {
            for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrE2) {
                String name = r6Var2.getName();
                kotlin.jvm.internal.o.f(name, "getName(...)");
                String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(System.currentTimeMillis()));
                if (wk5.i0.l(name, ".xlog", false)) {
                    if (!wk5.i0.l(name, str + ".xlog", false)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentCleanCacheService", "delete log file " + r6Var2.o(), null);
                        long jZ2 = r6Var2.z();
                        if (r6Var2.l()) {
                            j16 += jZ2;
                        }
                    }
                }
            }
        }
        long j17 = j16;
        if (!vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return j17;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new p6(f7Var, j17));
        return j17;
    }

    public final void b() {
        if (!this.f195469j) {
            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).f(45);
        }
        this.f195469j = true;
    }

    public String c(int i16) {
        return this.f195460a.getString(i16);
    }

    public final void d(boolean z16) {
        if (z16) {
            g();
            return;
        }
        Intent intent = new Intent(this.f195460a, (Class<?>) RegByMobileSetPwdUI.class);
        intent.putExtra("kintent_hint", c(R.string.itc));
        MMFragmentActivity mMFragmentActivity = this.f195460a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMFragmentActivity, arrayList.toArray(), "com/tencent/mm/ui/GlobalAlertMgr", "handlePassword", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFragmentActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMFragmentActivity, "com/tencent/mm/ui/GlobalAlertMgr", "handlePassword", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void e(int i16, int i17, int i18, String str) {
        cv0.a aVarA;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "summeralert jumpByActionType  alertId[%d], actionType[%d], btnId[%d], url[%s]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13191, Integer.valueOf(i16), Integer.valueOf(i18), Boolean.FALSE);
        MMFragmentActivity mMFragmentActivity = this.f195460a;
        switch (i17) {
            case 2:
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str);
                intent.putExtra("showShare", false);
                intent.putExtra("show_bottom", false);
                intent.putExtra("needRedirect", false);
                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                oq4.l.j(mMFragmentActivity, "webview", ".ui.tools.WebViewUI", intent, null);
                break;
            case 3:
                if (!this.f195467h) {
                    if (this.f195468i == null) {
                        this.f195468i = new a7(this);
                    }
                    nt0.n8.e().a(255, this.f195468i);
                    com.tencent.mm.modelsimple.w0 w0Var = new com.tencent.mm.modelsimple.w0(1);
                    nt0.n8.e().g(w0Var);
                    this.f195466g = tw4.e1.P(this.f195460a, c(R.string.yv), c(R.string.irw), true, true, new y6(this, w0Var));
                    break;
                } else {
                    d(true);
                    break;
                }
            case 4:
                Intent intent2 = new Intent();
                intent2.setClass(mMFragmentActivity, BindMContactUI.class);
                intent2.putExtra("bind_scene", 3);
                String simCountryIso = ((TelephonyManager) mMFragmentActivity.getSystemService("phone")).getSimCountryIso();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(simCountryIso) && (aVarA = cv0.b.a(simCountryIso)) != null) {
                    intent2.putExtra("country_name", aVarA.f206380c);
                    intent2.putExtra("couttry_code", aVarA.f206379b);
                }
                MMWizardActivity.O6(mMFragmentActivity, intent2);
                break;
            case 5:
                Intent intent3 = new Intent();
                intent3.putExtra("BaseScanUI_select_scan_mode", 1);
                intent3.putExtra("GetFriendQRCodeUI.INTENT_FROM_ACTIVITY", 0);
                intent3.putExtra("key_scan_report_enter_scene", 25);
                intent3.setFlags(65536);
                if (!gp.b.g(mMFragmentActivity) && !gp.b.x(mMFragmentActivity) && !gp.b.c(mMFragmentActivity, true)) {
                    oq4.l.j(mMFragmentActivity, "scanner", ".ui.BaseScanUI", intent3, null);
                    break;
                }
                break;
            case 6:
                Intent intent4 = new Intent(mMFragmentActivity, (Class<?>) SettingsModifyAliasUI.class);
                intent4.putExtra("WizardRootClass", SettingsAccountInfoUI.class.getCanonicalName());
                MMWizardActivity.O6(mMFragmentActivity, intent4);
                break;
            case 7:
                Intent intent5 = new Intent(mMFragmentActivity, (Class<?>) SettingsModifyEmailAddrUI.class);
                MMFragmentActivity mMFragmentActivity2 = this.f195460a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent5);
                Collections.reverse(arrayList);
                ie0.a.d(mMFragmentActivity2, arrayList.toArray(), "com/tencent/mm/ui/GlobalAlertMgr", "jumpByActionType", "(IIILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                mMFragmentActivity2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(mMFragmentActivity2, "com/tencent/mm/ui/GlobalAlertMgr", "jumpByActionType", "(IIILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                break;
        }
    }

    public final boolean f(dl.ah ahVar) {
        vq4.b bVar;
        LinkedList linkedList;
        if (ahVar == null || (bVar = ahVar.f212315a) == null || (linkedList = bVar.f385526g) == null || linkedList.size() == 0) {
            return false;
        }
        vq4.b bVar2 = ahVar.f212315a;
        int i16 = bVar2.f385523d;
        String str = bVar2.f385524e;
        String str2 = bVar2.f385525f;
        int i17 = ahVar.f212318d;
        int size = bVar2.f385526g.size();
        vq4.b bVar3 = ahVar.f212315a;
        int i18 = bVar3.f385527h;
        if (i18 >= 0 && i18 < size) {
            vq4.a aVar = (vq4.a) bVar3.f385526g.get(i18);
            e(i16, aVar.f385520e, aVar.f385519d, aVar.f385522g);
            return true;
        }
        if (i17 != 0) {
            if (i17 != 1) {
                return true;
            }
            tw4.e1.B(this.f195460a, str2, str, ((vq4.a) bVar3.f385526g.get(0)).f385521f, ((vq4.a) ahVar.f212315a.f385526g.get(1)).f385521f, false, ahVar.f212316b, ahVar.f212317c);
            return true;
        }
        if (size == 1) {
            vq4.a aVar2 = (vq4.a) bVar3.f385526g.get(0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "summeralert id[%d], title[%s], msg[%s], id[%d], action[%d], btnstr[%s], btnurl[%s]", Integer.valueOf(i16), str, str2, Integer.valueOf(aVar2.f385519d), Integer.valueOf(aVar2.f385520e), aVar2.f385521f, aVar2.f385522g);
            tw4.e1.D(this.f195460a, str2, str, aVar2.f385521f, false, new v6(this, i16, aVar2));
            return true;
        }
        vq4.a aVar3 = (vq4.a) bVar3.f385526g.get(1);
        vq4.a aVar4 = (vq4.a) ahVar.f212315a.f385526g.get(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "summeralert title[%s], msg[%s], id1[%d], action1[%d], btnstr1[%s],btnurl1[%s], id2[%d], action2[%d], btnstr2[%s], btnurl2[%s]", str, str2, Integer.valueOf(aVar3.f385519d), Integer.valueOf(aVar3.f385520e), aVar3.f385521f, aVar3.f385522g, Integer.valueOf(aVar4.f385519d), Integer.valueOf(aVar4.f385520e), aVar4.f385521f, aVar4.f385522g);
        tw4.e1.B(this.f195460a, str2, str, aVar3.f385521f, aVar4.f385521f, false, new w6(this, i16, aVar3), new x6(this, i16, aVar4));
        return true;
    }

    public final void g() {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f195465f;
        if (g0Var != null) {
            g0Var.show();
            return;
        }
        if (this.f195463d == null) {
            View viewInflate = View.inflate(this.f195460a, R.layout.ckf, null);
            this.f195463d = viewInflate;
            ((TextView) viewInflate.findViewById(R.id.mmq)).setText(c(R.string.irg));
            MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) this.f195463d.findViewById(R.id.mmp);
            this.f195464e = mMLimitedClearEditText;
            mMLimitedClearEditText.getEditText().setInputType(129);
        }
        this.f195465f = tw4.e1.w(this.f195460a, null, null, this.f195463d, new d7(this), new e7(this));
    }
}
