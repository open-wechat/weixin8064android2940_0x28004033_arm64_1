package com.tencent.mm.plugin.setting.ui.fixtools;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c05.b;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import com.tencent.mm.ui.widget.picker.b0;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Objects;
import lp3.n;
import pp3.a0;
import pp3.u;
import pp3.v;
import pp3.w;
import pp3.x;
import pp3.y;
import rd5.t0;
import rd5.u0;
import tw4.a;
import tw4.t4;
import y45.b4;
import y45.c4;

@a(3)
/* loaded from: classes6.dex */
public class FixToolsUplogUI extends MMWizardActivity {

    /* renamed from: t, reason: collision with root package name */
    public static String f150708t = null;

    /* renamed from: u, reason: collision with root package name */
    public static String f150709u = "00:00";

    /* renamed from: v, reason: collision with root package name */
    public static String f150710v = "24:00";

    /* renamed from: f, reason: collision with root package name */
    public Button f150711f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f150712g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f150713h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f150714i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f150715m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f150716n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f150717o;

    /* renamed from: p, reason: collision with root package name */
    public final SimpleDateFormat f150718p = new SimpleDateFormat("yyyy.MM.dd");

    /* renamed from: q, reason: collision with root package name */
    public final SimpleDateFormat f150719q = new SimpleDateFormat("yyyyMMdd");

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f150720r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f150721s = new ArrayList();

    public FixToolsUplogUI() {
        for (int i16 = 0; i16 <= 24; i16++) {
            String str = String.format("%02d:00", Integer.valueOf(i16));
            this.f150720r.add(str);
            this.f150721s.add(str);
        }
        this.f150720r.remove(24);
        this.f150721s.remove(0);
    }

    public static void Q6(FixToolsUplogUI fixToolsUplogUI, boolean z16) {
        AppCompatActivity context = fixToolsUplogUI.getContext();
        ArrayList arrayList = fixToolsUplogUI.f150720r;
        ArrayList arrayList2 = fixToolsUplogUI.f150721s;
        b0 b0Var = new b0(context, z16 ? arrayList : arrayList2);
        b0Var.f198850t = new a0(fixToolsUplogUI, z16, b0Var);
        if (z16) {
            int iIndexOf = arrayList.indexOf(f150709u);
            CustomOptionPickNew customOptionPickNew = b0Var.f198847q;
            if (customOptionPickNew != null) {
                customOptionPickNew.setValue(iIndexOf);
                b0Var.f198847q.c(iIndexOf);
            }
        } else {
            int iIndexOf2 = arrayList2.indexOf(f150710v);
            CustomOptionPickNew customOptionPickNew2 = b0Var.f198847q;
            if (customOptionPickNew2 != null) {
                customOptionPickNew2.setValue(iIndexOf2);
                b0Var.f198847q.c(iIndexOf2);
            }
        }
        b0Var.l();
    }

    public final void R6(Throwable th6) throws Resources.NotFoundException {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th6.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        TextView textView = new TextView(this);
        textView.setText(string);
        textView.setGravity(8388627);
        textView.setTextSize(1, 10.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setTextColor(getContext().getResources().getColor(R.color.FG_0, getContext().getTheme()));
        textView.setTypeface(Typeface.MONOSPACE);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36677hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.L = textView;
        aVar.f198338v = b.a(this).getString(R.string.f46478x1);
        g0 g0Var = new g0(this, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }

    public final void S6() {
        AppCompatActivity context = getContext();
        int i16 = c4.f429800t;
        b4 b4Var = new b4(context);
        b4Var.f429784e = getString(R.string.ntm);
        b4Var.d(true);
        b4Var.b(true);
        final c4 c4VarE = b4Var.e();
        ((t0) t0.f344539d).p(new Runnable() { // from class: pp3.t$$a
            @Override // java.lang.Runnable
            public final void run() {
                r6 r6VarJ;
                final FixToolsUplogUI fixToolsUplogUI = this.f329676d;
                final c4 c4Var = c4VarE;
                String str = FixToolsUplogUI.f150708t;
                fixToolsUplogUI.getClass();
                File fileA = null;
                try {
                    r7 r7Var = q7.f199827a;
                    fileA = tr4.b.a(new File(vj0.b.i0("packed-logs").o()));
                    if (fileA != null) {
                        eo.r.a(fixToolsUplogUI.getContext(), fileA, "wechat-logs.zip", "application/zip");
                    }
                    ((t0) t0.f344539d).B(new Runnable() { // from class: pp3.t$$g
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2 = FixToolsUplogUI.f150708t;
                            FixToolsUplogUI fixToolsUplogUI2 = fixToolsUplogUI;
                            fixToolsUplogUI2.getClass();
                            b4 b4Var2 = c4Var.f429801d;
                            b4Var2.f429784e = fixToolsUplogUI2.getString(R.string.f47970fa1);
                            b4Var2.d(false);
                            b4Var2.b(false);
                            b4Var2.c(R.raw.check_mark_regular);
                            b4Var2.f();
                        }
                    });
                } catch (Throwable th6) {
                    try {
                        ((t0) t0.f344539d).B(new Runnable() { // from class: pp3.t$$h
                            @Override // java.lang.Runnable
                            public final void run() {
                                String str2 = FixToolsUplogUI.f150708t;
                                final FixToolsUplogUI fixToolsUplogUI2 = fixToolsUplogUI;
                                fixToolsUplogUI2.getClass();
                                b4 b4Var2 = c4Var.f429801d;
                                b4Var2.f429784e = fixToolsUplogUI2.getString(R.string.ntl);
                                b4Var2.d(false);
                                b4Var2.b(false);
                                b4Var2.c(R.raw.xmark_regular);
                                b4Var2.a(fixToolsUplogUI2.getString(R.string.nts));
                                final Throwable th7 = th6;
                                b4Var2.f429780a.f429976b = new com.tencent.mm.ui.widget.snackbar.g() { // from class: pp3.t$$i
                                    @Override // com.tencent.mm.ui.widget.snackbar.g
                                    public final void a() throws Resources.NotFoundException {
                                        String str3 = FixToolsUplogUI.f150708t;
                                        fixToolsUplogUI2.R6(th7);
                                    }
                                };
                                b4Var2.f();
                            }
                        });
                        if (fileA == null) {
                            return;
                        }
                        r6VarJ = r6.j(fileA);
                        if (!r6VarJ.m()) {
                            return;
                        }
                    } catch (Throwable th7) {
                        if (fileA != null) {
                            r6 r6VarJ2 = r6.j(fileA);
                            if (r6VarJ2.m()) {
                                r6VarJ2.l();
                            }
                        }
                        throw th7;
                    }
                }
                if (fileA != null) {
                    r6VarJ = r6.j(fileA);
                    if (!r6VarJ.m()) {
                        return;
                    }
                    r6VarJ.l();
                }
            }
        });
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bam;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.fa9);
        this.f150711f = (Button) findViewById(R.id.g7d);
        this.f150712g = (LinearLayout) findViewById(R.id.bup);
        this.f150713h = (LinearLayout) findViewById(R.id.bu8);
        this.f150714i = (LinearLayout) findViewById(R.id.bu_);
        this.f150715m = (TextView) findViewById(R.id.f41500g74);
        this.f150716n = (TextView) findViewById(R.id.f41498g72);
        this.f150717o = (TextView) findViewById(R.id.f41499g73);
        this.f150715m.setText(this.f150718p.format(new Date()));
        this.f150716n.setText(f150709u);
        this.f150717o.setText(f150710v);
        f150708t = this.f150719q.format(new Date());
        this.f150711f.setOnClickListener(new u(this));
        this.f150712g.setOnClickListener(new v(this));
        this.f150713h.setOnClickListener(new w(this));
        this.f150714i.setOnClickListener(new x(this));
        setBackBtn(new y(this));
        addIconOptionMenu(0, R.string.jzq, R.raw.actionbar_icon_dark_more, new MenuItem.OnMenuItemClickListener() { // from class: pp3.t$$d
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                String str = FixToolsUplogUI.f150708t;
                final FixToolsUplogUI fixToolsUplogUI = this.f329683d;
                fixToolsUplogUI.getClass();
                i1 i1Var = new i1((Context) fixToolsUplogUI, 1, false);
                i1Var.f198461i = new t$$e();
                i1Var.f198469q = new t4() { // from class: pp3.t$$f
                    @Override // tw4.t4
                    public final void onMMMenuItemSelected(MenuItem menuItem2, int i16) {
                        final FixToolsUplogUI fixToolsUplogUI2 = fixToolsUplogUI;
                        String str2 = FixToolsUplogUI.f150708t;
                        fixToolsUplogUI2.getClass();
                        boolean z16 = true;
                        if (menuItem2.getItemId() == 0) {
                            AppCompatActivity context = fixToolsUplogUI2.getContext();
                            int i17 = c4.f429800t;
                            b4 b4Var = new b4(context);
                            b4Var.f429784e = fixToolsUplogUI2.getString(R.string.ntm);
                            b4Var.d(true);
                            b4Var.b(true);
                            final c4 c4VarE = b4Var.e();
                            ((t0) t0.f344539d).p(new Runnable() { // from class: pp3.t$$j
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final FixToolsUplogUI fixToolsUplogUI3 = fixToolsUplogUI2;
                                    final c4 c4Var = c4VarE;
                                    String str3 = FixToolsUplogUI.f150708t;
                                    fixToolsUplogUI3.getClass();
                                    try {
                                        r7 r7Var = q7.f199827a;
                                        File fileA = tr4.b.a(new File(vj0.b.i0("packed-logs").o()));
                                        if (fileA != null) {
                                            final r6 r6VarJ = r6.j(fileA);
                                            ((t0) t0.f344539d).B(new Runnable() { // from class: pp3.t$$k
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    String str4 = FixToolsUplogUI.f150708t;
                                                    FixToolsUplogUI fixToolsUplogUI4 = fixToolsUplogUI3;
                                                    Uri uriB = com.tencent.mm.sdk.platformtools.i1.b(fixToolsUplogUI4.getContext(), r6VarJ);
                                                    Intent intent = new Intent("android.intent.action.SEND");
                                                    intent.setType("application/zip");
                                                    intent.addFlags(1);
                                                    intent.putExtra("android.intent.extra.STREAM", uriB);
                                                    Intent intentCreateChooser = Intent.createChooser(intent, fixToolsUplogUI4.getString(R.string.ntq));
                                                    ArrayList arrayList = new ArrayList();
                                                    arrayList.add(intentCreateChooser);
                                                    Collections.reverse(arrayList);
                                                    ie0.a.d(fixToolsUplogUI4, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI", "lambda$forwardLogs$3", "(Lcom/tencent/mm/vfs/VFSFile;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                                    fixToolsUplogUI4.startActivity((Intent) arrayList.get(0));
                                                    ie0.a.f(fixToolsUplogUI4, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI", "lambda$forwardLogs$3", "(Lcom/tencent/mm/vfs/VFSFile;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                                }
                                            });
                                        }
                                        u0 u0Var = t0.f344539d;
                                        Objects.requireNonNull(c4Var);
                                        ((t0) u0Var).B(new Runnable() { // from class: pp3.t$$l
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                c4Var.dismiss();
                                            }
                                        });
                                    } catch (Throwable th6) {
                                        ((t0) t0.f344539d).B(new Runnable() { // from class: pp3.t$$b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str4 = FixToolsUplogUI.f150708t;
                                                final FixToolsUplogUI fixToolsUplogUI4 = fixToolsUplogUI3;
                                                fixToolsUplogUI4.getClass();
                                                b4 b4Var2 = c4Var.f429801d;
                                                b4Var2.f429784e = fixToolsUplogUI4.getString(R.string.ntl);
                                                b4Var2.d(false);
                                                b4Var2.b(false);
                                                b4Var2.c(R.raw.xmark_regular);
                                                b4Var2.a(fixToolsUplogUI4.getString(R.string.nts));
                                                final Throwable th7 = th6;
                                                b4Var2.f429780a.f429976b = new com.tencent.mm.ui.widget.snackbar.g() { // from class: pp3.t$$c
                                                    @Override // com.tencent.mm.ui.widget.snackbar.g
                                                    public final void a() throws Resources.NotFoundException {
                                                        String str5 = FixToolsUplogUI.f150708t;
                                                        fixToolsUplogUI4.R6(th7);
                                                    }
                                                };
                                                b4Var2.f();
                                            }
                                        });
                                    }
                                }
                            });
                            return;
                        }
                        if (menuItem2.getItemId() == 1) {
                            if (Build.VERSION.SDK_INT < 29) {
                                ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
                                if (!pp4.u.d(fixToolsUplogUI2, "android.permission.WRITE_EXTERNAL_STORAGE", true)) {
                                    pp4.u.i(fixToolsUplogUI2, "android.permission.WRITE_EXTERNAL_STORAGE", 32);
                                    z16 = false;
                                }
                            }
                            if (z16) {
                                fixToolsUplogUI2.S6();
                            }
                        }
                    }
                };
                i1Var.u();
                return true;
            }
        });
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        setResult(i17);
        finish();
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras() == null || !getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            int intExtra = getIntent().getIntExtra("entry_fix_tools_uplog", 5);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(873L, intExtra, 1L, false);
            g0Var.idkeyStat(873L, 8L, 1L, false);
            initView();
            if (n.a().f299129a) {
                startActivityForResult(new Intent(getContext(), (Class<?>) FixToolsUpLogUploadingUI.class));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 32) {
            super.onRequestPermissionsResult(i16, strArr, iArr);
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            S6();
            return;
        }
        AppCompatActivity context = getContext();
        int i17 = c4.f429800t;
        b4 b4Var = new b4(context);
        b4Var.f429784e = getString(R.string.ntr);
        b4Var.b(false);
        b4Var.c(R.raw.xmark_regular);
        b4Var.e();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (n.a().f299129a) {
            finish();
        }
    }
}
