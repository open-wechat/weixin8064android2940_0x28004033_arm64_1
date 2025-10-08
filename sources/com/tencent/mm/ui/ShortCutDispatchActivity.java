package com.tencent.mm.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import wq4.jv3;

/* loaded from: classes9.dex */
public class ShortCutDispatchActivity extends AutoLoginActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f185475e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f185476f = false;

    /* renamed from: g, reason: collision with root package name */
    public String f185477g = "";

    /* renamed from: h, reason: collision with root package name */
    public qb0.y f185478h;

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean K6() {
        if (rg0.j1.b().n() && !rg0.m.s()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ControlLauncherActivity", "not login", null);
        Intent intent = new Intent(this, getClass());
        intent.putExtras(getIntent());
        intent.addFlags(268468224);
        intent.setDataAndType(getIntent().getData(), getIntent().getType());
        intent.setAction(getIntent().getAction());
        Intent intent2 = new Intent();
        intent2.putExtras(getIntent());
        oq4.l.C(this, "account", "com.tencent.mm.plugin.account.ui.LoginPasswordUI", intent2, intent);
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public void M6(com.tencent.mm.pluginsdk.ui.p pVar, Intent intent) {
        Objects.toString(pVar);
        if (pVar.ordinal() != 0) {
            return;
        }
        String str = this.f185475e;
        if (str == null || !str.equals("launch_type_manual_recycle")) {
            boolean z16 = this.f185476f;
            com.tencent.mm.sdk.platformtools.i9 i9Var = com.tencent.mm.sdk.platformtools.i9.GlobalScan;
            if (!z16) {
                String str2 = this.f185475e;
                if (str2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ControlLauncherActivity", "error: launchType == null! ", null);
                    Intent intent2 = new Intent();
                    intent2.setClassName(this, "com.tencent.mm.ui.LauncherUI").addFlags(67108864);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else if (str2.equals("launch_type_scan_qrcode")) {
                    if (i9Var.k(this, null)) {
                        getIntent().putExtra("LauncherUI.Shortcut.LaunchType", "");
                        jv3 jv3Var = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ga(this, "BaseScanUI", 3, jv3.class);
                        if (jv3Var != null) {
                            jv3Var.f402705d = "launch_type_scan_qrcode";
                        }
                        Intent className = new Intent().setClassName(this, "com.tencent.mm.plugin.scanner.ui.BaseScanUI");
                        className.putExtra("key_enable_multi_code", true);
                        className.putExtra("key_scan_goods_enable_dynamic_wording", true);
                        className.putExtra("key_enable_scan_code_product_merge", true);
                        className.putExtra("key_check_camera_using", true);
                        className.putExtra("key_scan_report_enter_scene", 13);
                        className.putExtra("key_scan_shortcut_caller_string", this.f185477g);
                        className.addFlags(67108864);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(className);
                        Collections.reverse(arrayList2);
                        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        ((zm3.e) bv4.n0.c(zm3.e.class)).getClass();
                        int iJ = gp.b.j();
                        if (iJ != 0) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27693, Integer.valueOf(iJ), 13);
                        }
                    }
                } else if (this.f185475e.equals("launch_type_my_qrcode")) {
                    getIntent().putExtra("LauncherUI.Shortcut.LaunchType", "");
                    jv3 jv3Var2 = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ga(this, "SelfQRCodeUI", 3, jv3.class);
                    if (jv3Var2 != null) {
                        jv3Var2.f402705d = "launch_type_my_qrcode";
                    }
                    Intent className2 = new Intent().setClassName(this, "com.tencent.mm.plugin.setting.ui.setting.ColorfulSelfQRCodeUI");
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(className2);
                    Collections.reverse(arrayList3);
                    ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList3.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else if (this.f185475e.equals("launch_type_voip")) {
                    Intent intentPutExtra = new Intent().setClassName(this, "com.tencent.mm.ui.contact.VoipAddressUI").putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_voip");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(intentPutExtra);
                    Collections.reverse(arrayList4);
                    ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11034, 2, 0);
                } else if (this.f185475e.equals("launch_type_voip_audio")) {
                    Intent intentPutExtra2 = new Intent().setClassName(this, "com.tencent.mm.ui.contact.VoipAddressUI").putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_voip_audio");
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(intentPutExtra2);
                    Collections.reverse(arrayList5);
                    ie0.a.d(this, arrayList5.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList5.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11034, 2, 1);
                } else if (this.f185475e.equals("launch_type_offline_wallet")) {
                    getIntent().putExtra("LauncherUI.Shortcut.LaunchType", "");
                    jv3 jv3Var3 = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ga(this, "WalletOfflineEntranceUI", 3, jv3.class);
                    if (jv3Var3 != null) {
                        jv3Var3.f402705d = "launch_type_offline_wallet";
                    }
                    int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
                    if (iIntValue == 0 || iIntValue == 1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ControlLauncherActivity", "start offlinepay from shortcut", null);
                        Intent className3 = new Intent().setClassName(this, "com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI");
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(className3);
                        Collections.reverse(arrayList6);
                        ie0.a.d(this, arrayList6.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList6.get(0));
                        ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } else if (iIntValue == 8) {
                        if (this.f185478h == null) {
                            ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
                            this.f185478h = new eg4.e();
                        }
                        ((eg4.e) this.f185478h).b(this);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ControlLauncherActivity", "error: launchType:%s doesn`t match all types! ", this.f185475e);
                    Intent intent3 = new Intent();
                    intent3.setClassName(this, "com.tencent.mm.ui.LauncherUI").addFlags(67108864);
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(intent3);
                    Collections.reverse(arrayList7);
                    ie0.a.d(this, arrayList7.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList7.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            } else if (i9Var.k(this, null)) {
                getIntent().putExtra("LauncherUI.Shortcut.LaunchType", "");
                jv3 jv3Var4 = (jv3) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ga(this, "BaseScanUI", 3, jv3.class);
                if (jv3Var4 != null) {
                    jv3Var4.f402705d = "launch_type_scan_qrcode";
                }
                Intent className4 = new Intent().setClassName(this, "com.tencent.mm.plugin.scanner.ui.BaseScanUI");
                className4.putExtra("key_enable_multi_code", true);
                className4.putExtra("key_scan_goods_enable_dynamic_wording", true);
                className4.putExtra("key_enable_scan_code_product_merge", true);
                className4.putExtra("key_check_camera_using", true);
                className4.putExtra("key_scan_report_enter_scene", 14);
                className4.putExtra("key_scan_shortcut_caller_string", this.f185477g);
                className4.addFlags(67108864);
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(className4);
                Collections.reverse(arrayList8);
                ie0.a.d(this, arrayList8.toArray(), "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList8.get(0));
                ie0.a.f(this, "com/tencent/mm/ui/ShortCutDispatchActivity", "switchLaunchType", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ((zm3.e) bv4.n0.c(zm3.e.class)).getClass();
                int iJ2 = gp.b.j();
                if (iJ2 != 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27693, Integer.valueOf(iJ2), 14);
                }
            }
        } else {
            ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
            gl0.a3 a3VarA = gl0.a3.f254075d.a();
            a3VarA.getClass();
            if (gl0.j2.f254120j.a()) {
                a3VarA.q("\u5173\u95ed\u5fae\u4fe1\u4e2d(" + Process.myPid() + ")...");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "recycle schedule: from-8, delayMin=0", null);
                a3VarA.d("post-8");
                gl0.q3.j(gl0.q3.f254183r, ((long) 0) * 60000, null, 2, null);
            } else {
                a3VarA.q("\u5fae\u4fe1\u6b63\u5728\u524d\u53f0\uff0c\u65e0\u6cd5\u5173\u95ed");
            }
            finish();
        }
        finish();
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        if (getIntent() == null) {
            finish();
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.c2.a(intent)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ControlLauncherActivity", "checkIntentSafe error", null);
            finish();
            return;
        }
        this.f185475e = intent.getStringExtra("LauncherUI.Shortcut.LaunchType");
        this.f185476f = intent.getBooleanExtra("LauncherUI.From.Scaner.Shortcut", false);
        this.f185477g = getCallerPackage();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ControlLauncherActivity", "launchType: " + this.f185475e + "  isFromHomeScan " + this.f185476f + " caller " + this.f185477g, null);
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
