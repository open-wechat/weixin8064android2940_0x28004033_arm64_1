package com.tencent.mm.sandbox.updater;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import c05.b;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.widget.dialog.a;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.ArrayList;
import ps4.d;
import rs4.i;
import rs4.j;
import rs4.m;
import rs4.n0;
import rs4.o0;
import rs4.p;
import rs4.q;
import rs4.r;
import rs4.w0;
import rs4.x0;
import tw4.e1;

/* loaded from: classes11.dex */
public class AppUpdaterUI extends MMBaseActivity {

    /* renamed from: n */
    public static AppUpdaterUI f181834n;

    /* renamed from: g */
    public Button f181836g;

    /* renamed from: h */
    public x0 f181837h;

    /* renamed from: f */
    public g0 f181835f = null;

    /* renamed from: i */
    public final n0 f181838i = new m(this);

    /* renamed from: m */
    public final DialogInterface.OnClickListener f181839m = new r(this);

    public static void F6(AppUpdaterUI appUpdaterUI, int i16) {
        appUpdaterUI.f181837h.k();
        appUpdaterUI.f181837h.l(i16, true);
        appUpdaterUI.I6();
    }

    public static void G6(AppUpdaterUI appUpdaterUI) {
        appUpdaterUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 65L, 1L, true);
        e1.F(appUpdaterUI, appUpdaterUI.getString(R.string.k3c), appUpdaterUI.getString(R.string.yv), true, new i(appUpdaterUI)).setOnCancelListener(new j(appUpdaterUI));
    }

    public static void H6(AppUpdaterUI appUpdaterUI, int i16) {
        appUpdaterUI.getClass();
        o0.i(appUpdaterUI, i16);
    }

    public final void I6() {
        g0 g0Var = this.f181835f;
        if (g0Var != null && g0Var.isShowing()) {
            this.f181835f.dismiss();
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String[] strArr;
        super.onCreate(bundle);
        d.a(hashCode(), this);
        MMActivity.initLanguage(this);
        AppInstallerUI appInstallerUI = AppInstallerUI.f181827o;
        if (appInstallerUI != null && !appInstallerUI.isFinishing()) {
            finish();
            return;
        }
        AppUpdaterUI appUpdaterUI = f181834n;
        if (appUpdaterUI != null && !appUpdaterUI.isFinishing() && f181834n != this) {
            finish();
            return;
        }
        f181834n = this;
        setContentView(R.layout.a8u);
        x0 x0Var = w0.f349337a;
        this.f181837h = x0Var;
        if (!x0Var.o(getIntent())) {
            m2.e("MicroMsg.AppUpdaterUI", "updaterManager.handleCommand return false", null);
            I6();
            return;
        }
        x0 x0Var2 = this.f181837h;
        if (x0Var2.f349342d == 999 && (strArr = x0Var2.f349351m) != null && strArr.length > 0) {
            new q3().postDelayed(new p(this), 100L);
            return;
        }
        a aVar = new a();
        aVar.f198315a = b.a(this).getString(R.string.fdx);
        aVar.A = true;
        aVar.G = new q(this);
        x0 x0Var3 = this.f181837h;
        String string = (!x0Var3.f349354p || x0Var3.f349353o == null) ? getString(R.string.fdz, x0Var3.f349347i, getString(R.string.k37), x8.e0(this.f181837h.f349350l)) : getString(R.string.fdz, x0Var3.f349347i, getString(R.string.k3a), x8.e0(this.f181837h.f349353o.f437148e));
        int i16 = this.f181837h.f349342d != 1 ? R.string.k33 : R.string.k36;
        aVar.f198335s = string;
        aVar.f198338v = b.a(this).getString(R.string.k3e);
        aVar.E = this.f181839m;
        aVar.Z = false;
        aVar.f198339w = b.a(this).getString(i16);
        g0 g0Var = new g0(this, R.style.wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        this.f181835f = g0Var;
        g0Var.setCanceledOnTouchOutside(false);
        this.f181836g = this.f181835f.g(-1);
        this.f181835f.getClass();
        this.f181835f.show();
        if (this.f181837h.f349356r == 1) {
            o0.h(this, 5, 0);
        }
        if (this.f181837h.f349359u) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 60L, 1L, false);
        }
        x0 x0Var4 = this.f181837h;
        n0 n0Var = this.f181838i;
        if (n0Var == null) {
            x0Var4.getClass();
            return;
        }
        ArrayList arrayList = x0Var4.f349340b;
        if (arrayList.contains(n0Var)) {
            return;
        }
        arrayList.add(n0Var);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d.b(hashCode(), this);
        x0 x0Var = this.f181837h;
        if (x0Var != null) {
            x0Var.f349340b.remove(this.f181838i);
        }
        if (f181834n == this) {
            f181834n = null;
        }
        super.onDestroy();
    }
}
