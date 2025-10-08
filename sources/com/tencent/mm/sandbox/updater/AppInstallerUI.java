package com.tencent.mm.sandbox.updater;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sandbox.monitor.l;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.widget.dialog.a;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import ps4.d;
import rs4.b;
import rs4.o0;

/* loaded from: classes9.dex */
public class AppInstallerUI extends MMBaseActivity {

    /* renamed from: o */
    public static AppInstallerUI f181827o;

    /* renamed from: h */
    public String f181830h;

    /* renamed from: i */
    public String f181831i;

    /* renamed from: m */
    public int f181832m;

    /* renamed from: f */
    public g0 f181828f = null;

    /* renamed from: g */
    public g0 f181829g = null;

    /* renamed from: n */
    public final DialogInterface.OnClickListener f181833n = new b(this);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d.a(hashCode(), this);
        MMActivity.initLanguage(this);
        AppUpdaterUI appUpdaterUI = AppUpdaterUI.f181834n;
        if (appUpdaterUI != null && !appUpdaterUI.isFinishing()) {
            finish();
            return;
        }
        AppInstallerUI appInstallerUI = f181827o;
        if (appInstallerUI != null && !appInstallerUI.isFinishing() && f181827o != this) {
            finish();
            return;
        }
        f181827o = this;
        String strB = o0.b();
        this.f181830h = strB;
        if (x8.K0(strB) || l.c(this.f181830h, false) == null) {
            finish();
            return;
        }
        this.f181831i = ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4)).getString("update_downloaded_pack_desc_key", null);
        this.f181832m = ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4)).getInt("update_downloaded_pack_download_mode", 0);
        setContentView(R.layout.a8u);
        a aVar = new a();
        aVar.f198315a = c05.b.a(this).getString(R.string.fdx);
        aVar.A = true;
        aVar.G = new rs4.a(this);
        aVar.f198335s = getString(R.string.fe0, this.f181831i);
        aVar.f198338v = c05.b.a(this).getString(R.string.g1e);
        aVar.E = this.f181833n;
        aVar.Z = false;
        aVar.f198339w = c05.b.a(this).getString(R.string.k33);
        aVar.F = null;
        g0 g0Var = new g0(this, R.style.wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        this.f181828f = g0Var;
        g0Var.setCanceledOnTouchOutside(false);
        this.f181828f.show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 71L, 1L, true);
        if (this.f181832m == 2) {
            int i16 = ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4)).getInt("update_downloaded_cancel_times", 0);
            m2.j("MicroMsg.UpdateUtil", "getIgnoreDownloadedPackTimes times %s", Integer.valueOf(i16));
            o0.h(this, 2, i16 + 1);
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        g0 g0Var = this.f181828f;
        if (g0Var != null && g0Var.isShowing()) {
            this.f181828f.dismiss();
        }
        g0 g0Var2 = this.f181829g;
        if (g0Var2 != null && g0Var2.isShowing()) {
            this.f181829g.dismiss();
        }
        if (f181827o == this) {
            f181827o = null;
        }
        d.b(hashCode(), this);
        super.onDestroy();
    }
}
