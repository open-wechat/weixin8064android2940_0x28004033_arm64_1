package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Looper;
import android.view.Menu;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.VerticalScrollBar;
import com.tencent.mm.ui.tools.k7;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class IPCallContactUI extends MMActivity {

    /* renamed from: g */
    public ListView f134081g;

    /* renamed from: h */
    public w f134082h;

    /* renamed from: i */
    public RelativeLayout f134083i;

    /* renamed from: m */
    public LinearLayout f134084m;

    /* renamed from: o */
    public VerticalScrollBar f134086o;

    /* renamed from: p */
    public LinearLayout f134087p;

    /* renamed from: q */
    public String f134088q;

    /* renamed from: e */
    public final k7 f134079e = new k7(true, true);

    /* renamed from: f */
    public ProgressDialog f134080f = null;

    /* renamed from: n */
    public IPCallAddressCountView f134085n = null;

    /* renamed from: r */
    public int f134089r = -1;

    /* renamed from: s */
    public int f134090s = -1;

    /* renamed from: t */
    public final com.tencent.mm.plugin.ipcall.model.f f134091t = new a1(this);

    /* renamed from: u */
    public final Runnable f134092u = new b1(this);

    /* renamed from: v */
    public final Runnable f134093v = new d1(this);

    /* renamed from: w */
    public boolean f134094w = true;

    /* renamed from: x */
    public final com.tencent.mm.sdk.platformtools.q3 f134095x = new u0(this, Looper.getMainLooper());

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blm;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.g3c);
        setBackBtn(new x0(this));
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.READ_CONTACTS", 48, null, null);
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallContactUI", "summerper checkPermission checkContacts[%b],stack[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4());
        if (zA) {
            this.f134083i = (RelativeLayout) findViewById(R.id.hur);
            this.f134084m = (LinearLayout) findViewById(R.id.n4);
            this.f134081g = (ListView) findViewById(R.id.mc);
            this.f134086o = (VerticalScrollBar) findViewById(R.id.mx);
            this.f134087p = (LinearLayout) findViewById(R.id.n3);
            k7 k7Var = this.f134079e;
            k7Var.f197216i = new y0(this);
            k7Var.f197218k = R.string.y8;
            addSearchMenu(true, k7Var);
            this.f134082h = new w(getContext());
            w.f134570x = bz2.b.f18723b;
            IPCallAddressCountView iPCallAddressCountView = new IPCallAddressCountView(getContext(), this.f134082h.t());
            this.f134085n = iPCallAddressCountView;
            this.f134081g.addFooterView(iPCallAddressCountView, null, false);
            this.f134081g.setAdapter((ListAdapter) this.f134082h);
            this.f134081g.setOnItemClickListener(new z0(this));
            this.f134086o.setVisibility(0);
            this.f134081g.setOnScrollListener(new e1(this));
            this.f134086o.setOnScrollBarTouchListener(new f1(this));
            if (this.f134082h.t() <= 0) {
                this.f134083i.setVisibility(8);
                this.f134080f = tw4.e1.P(getContext(), getContext().getString(R.string.yv), getContext().getString(R.string.g3r), true, true, new c1(this));
                ot4.d.b(this.f134092u, "IPCall_LoadSystemAddressBook");
            } else {
                if (com.tencent.mm.plugin.ipcall.c.f133966e == null) {
                    com.tencent.mm.plugin.ipcall.c.f133966e = new com.tencent.mm.plugin.ipcall.c();
                }
                com.tencent.mm.plugin.ipcall.c.f133966e.a();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (com.tencent.mm.plugin.ipcall.model.g.f133995d == null) {
            com.tencent.mm.plugin.ipcall.model.g.f133995d = new com.tencent.mm.plugin.ipcall.model.g();
        }
        com.tencent.mm.plugin.ipcall.model.g gVar = com.tencent.mm.plugin.ipcall.model.g.f133995d;
        com.tencent.mm.plugin.ipcall.model.f fVar = this.f134091t;
        ArrayList arrayList = gVar.f133997b;
        if (arrayList.contains(fVar)) {
            arrayList.remove(fVar);
        }
        this.f134095x.removeMessages(1);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallContactUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallContactUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 48 && iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhf), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new v0(this), new w0(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        supportInvalidateOptionsMenu();
    }
}
