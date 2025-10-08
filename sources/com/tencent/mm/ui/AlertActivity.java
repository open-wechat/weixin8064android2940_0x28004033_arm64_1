package com.tencent.mm.ui;

import android.R;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes14.dex */
public class AlertActivity extends AppCompatActivity {

    /* renamed from: n */
    public static com.tencent.mm.ui.widget.dialog.f0 f184966n;

    /* renamed from: o */
    public static tw4.g7 f184967o;

    /* renamed from: p */
    public static com.tencent.mm.ui.widget.dialog.k3 f184968p;

    /* renamed from: q */
    public static com.tencent.mm.ui.widget.dialog.q3 f184969q;

    /* renamed from: r */
    public static com.tencent.mm.ui.widget.dialog.b4 f184970r;

    /* renamed from: e */
    public DialogInterface.OnDismissListener f184971e;

    /* renamed from: f */
    public DialogInterface.OnCancelListener f184972f;

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.m3 f184973g;

    /* renamed from: h */
    public com.tencent.mm.ui.widget.dialog.n3 f184974h;

    /* renamed from: i */
    public boolean f184975i = false;

    /* renamed from: m */
    public int f184976m = 1;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        getWindow().getDecorView().setSystemUiVisibility(z41.y.CTRL_INDEX);
        int i16 = Build.VERSION.SDK_INT;
        getWindow().setStatusBarColor(getResources().getColor(R.color.transparent));
        this.f184975i = getIntent().getBooleanExtra("dialog_show_top", false);
        int intExtra = getIntent().getIntExtra("dialog_scene", 1);
        this.f184976m = intExtra;
        kk.c("MicroMsg.AlertActivity", "show alert, scene:%s", Integer.valueOf(intExtra));
        int i17 = this.f184976m;
        if (i17 == 1) {
            com.tencent.mm.ui.widget.dialog.f0 f0Var = f184966n;
            if (f0Var == null) {
                kk.b("MicroMsg.AlertActivity", "mBuilder is null, finish AlertActivity!", new Object[0]);
                finish();
                return;
            }
            f0Var.f198395a = this;
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            this.f184971e = aVar.H;
            this.f184972f = aVar.G;
            aVar.H = new u(this);
            aVar.G = new v(this);
            com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
            if (this.f184975i && (window = g0VarA.getWindow()) != null) {
                if (i16 >= 26) {
                    window.setType(2038);
                } else {
                    window.setType(2002);
                }
                kk.a("MicroMsg.AlertActivity", "show top window not null!!", new Object[0]);
            }
            g0VarA.show();
            if (g0VarA.isShowing()) {
                return;
            }
            kk.b("MicroMsg.AlertActivity", "show dialog FAILED, finish AlertActivity!", new Object[0]);
            finish();
            return;
        }
        if (i17 == 2) {
            tw4.g7 g7Var = f184967o;
            if (g7Var == null) {
                kk.b("MicroMsg.AlertActivity", "mTipsBuilder is null, finish AlertActivity!", new Object[0]);
                finish();
                return;
            }
            g7Var.f367639b = this;
            ij ijVar = g7Var.f367640c;
            this.f184971e = ijVar.f195759f;
            ijVar.f195759f = new w(this);
            ijVar.f195760g = new x(this);
            tw4.h7 h7VarA = g7Var.a();
            h7VarA.show();
            if (h7VarA.isShowing()) {
                return;
            }
            kk.b("MicroMsg.AlertActivity", "show dialog FAILED, finish AlertActivity!", new Object[0]);
            finish();
            return;
        }
        if (i17 == 3) {
            com.tencent.mm.ui.widget.dialog.k3 k3Var = f184968p;
            if (k3Var != null) {
                k3Var.f198503a = this;
                com.tencent.mm.ui.widget.dialog.e eVar = k3Var.f198504b;
                this.f184973g = eVar.f198391j;
                this.f184974h = eVar.f198390i;
                eVar.f198391j = new y(this);
                eVar.f198390i = new z(this);
                com.tencent.mm.ui.widget.dialog.o3 o3VarA = k3Var.a();
                o3VarA.A();
                if (o3VarA.h()) {
                    return;
                }
                kk.b("MicroMsg.AlertActivity", "show dialog FAILED, finish AlertActivity!", new Object[0]);
                finish();
                return;
            }
            return;
        }
        if (i17 != 4) {
            if (i17 == 5) {
                com.tencent.mm.ui.widget.dialog.b4 b4Var = f184970r;
                if (b4Var == null) {
                    kk.b("MicroMsg.AlertActivity", "mWeToastBuilder is null, finish AlertActivity!", new Object[0]);
                    finish();
                    return;
                }
                b4Var.f198352b = this;
                this.f184972f = b4Var.f198358h;
                this.f184971e = b4Var.f198359i;
                b4Var.f198358h = new d0(this);
                b4Var.f198359i = new s(this);
                com.tencent.mm.ui.widget.dialog.c4 c4VarA = b4Var.a();
                c4VarA.show();
                int i18 = f184970r.f198357g;
                if (i18 == 0 || i18 == 1) {
                    new Handler().postDelayed(new t(this, c4VarA), 2000L);
                }
                if (c4VarA.isShowing()) {
                    return;
                }
                kk.b("MicroMsg.AlertActivity", "show wetoast FAILED, finish AlertActivity!", new Object[0]);
                finish();
                return;
            }
            return;
        }
        com.tencent.mm.ui.widget.dialog.q3 q3Var = f184969q;
        if (q3Var != null) {
            q3Var.f198572b = this;
            this.f184972f = q3Var.f198580j;
            q3Var.f198580j = new a0(this);
            com.tencent.mm.ui.widget.dialog.r3 r3VarA = q3Var.a();
            if (!f184969q.f198578h) {
                r3VarA.show();
            }
            if (!r3VarA.isShowing()) {
                kk.b("MicroMsg.AlertActivity", "show dialog FAILED, finish AlertActivity!", new Object[0]);
                finish();
            }
            com.tencent.mm.ui.widget.dialog.q3 q3Var2 = f184969q;
            q3Var2.f198577g = new b0(this, r3VarA);
            DialogInterface.OnDismissListener onDismissListener = q3Var2.f198579i;
            if (onDismissListener != null) {
                r3VarA.setOnDismissListener(onDismissListener);
            }
            DialogInterface.OnCancelListener onCancelListener = f184969q.f198580j;
            if (onCancelListener != null) {
                r3VarA.setOnCancelListener(onCancelListener);
            }
            DialogInterface.OnShowListener onShowListener = f184969q.f198581k;
            if (onShowListener != null) {
                r3VarA.setOnShowListener(onShowListener);
            }
            DialogInterface.OnKeyListener onKeyListener = f184969q.f198582l;
            if (onKeyListener != null) {
                r3VarA.setOnKeyListener(onKeyListener);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f184966n = null;
        f184967o = null;
        f184968p = null;
        f184969q = null;
        f184970r = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (f184966n == null && f184967o == null && f184968p == null && f184969q == null && f184970r == null) {
            kk.b("MicroMsg.AlertActivity", "AlertActivity onResume() with null mBuilder, exiting this transparent proxy activity...", new Object[0]);
            finish();
        }
    }
}
