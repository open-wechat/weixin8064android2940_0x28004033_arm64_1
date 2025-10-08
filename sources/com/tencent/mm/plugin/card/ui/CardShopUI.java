package com.tencent.mm.plugin.card.ui;

import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public class CardShopUI extends MMActivity implements fm1.i0 {

    /* renamed from: t */
    public static final /* synthetic */ int f89524t = 0;

    /* renamed from: e */
    public ListView f89525e;

    /* renamed from: f */
    public ProgressDialog f89526f;

    /* renamed from: h */
    public cm1.j f89528h;

    /* renamed from: m */
    public String f89530m;

    /* renamed from: n */
    public f4 f89531n;

    /* renamed from: o */
    public LinearLayout f89532o;

    /* renamed from: p */
    public View f89533p;

    /* renamed from: g */
    public final ArrayList f89527g = new ArrayList();

    /* renamed from: i */
    public String f89529i = "";

    /* renamed from: q */
    public boolean f89534q = false;

    /* renamed from: r */
    public final BroadcastReceiver f89535r = new b4(this);

    /* renamed from: s */
    public final View.OnClickListener f89536s = new c4(this);

    public final void K6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardShopUI", com.tencent.mm.plugin.appbrand.jsapi.lbs.g0.NAME, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        registerReceiver(this.f89535r, intentFilter);
        if (!((com.tencent.mm.sdk.platformtools.l2.a() || com.tencent.mm.sdk.platformtools.l2.b()) ? false : true)) {
            L6();
        } else {
            tw4.e1.t(this, getString(R.string.auo, getString(R.string.ari)), getString(R.string.yv), new um1.l(this), new um1.m());
        }
    }

    public final void L6() {
        boolean z16;
        fm1.j0 j0VarIa = gm1.t0.Ia();
        String str = this.f89529i;
        String str2 = this.f89530m;
        j0VarIa.f231695f = str;
        synchronized (j0VarIa.f231693d) {
            if (!((HashMap) j0VarIa.f231693d).containsKey(str)) {
                ((HashMap) j0VarIa.f231693d).put(str, new HashSet());
            }
            if (!((Set) ((HashMap) j0VarIa.f231693d).get(str)).contains(this)) {
                ((Set) ((HashMap) j0VarIa.f231693d).get(str)).add(this);
            }
        }
        synchronized (j0VarIa.f231694e) {
            if (!TextUtils.isEmpty(str2)) {
                j0VarIa.f231694e.put(str, str2);
            }
        }
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p pVarD = ru0.p.d();
        boolean z17 = true;
        if (pVarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardShopLBSManager", "getShopList fail, get IGetLocation fail, plugin no loaded?", null);
            z16 = false;
        } else {
            pVarD.j(j0VarIa, true, false, false);
            com.tencent.mm.plugin.report.service.c1.e(22, 10);
            z16 = true;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardShopLBSManager", "getShopList fail, get IGetLocation fail, plugin no loaded?", null);
            z17 = false;
        } else if (j0VarIa.f231697h != null) {
            rg0.j1.n().f345592b.d(j0VarIa.f231697h);
        }
        if (z17) {
            this.f89526f = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.asg), true, true, new a4(this));
        } else {
            tw4.e1.S(this, getString(R.string.asf));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.r8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (TextUtils.isEmpty(this.f89528h.x0().Y)) {
            setMMTitle(R.string.ari);
        } else {
            setMMTitle(this.f89528h.x0().Y);
        }
        this.f89525e = (ListView) findViewById(R.id.bc1);
        LinearLayout linearLayout = (LinearLayout) View.inflate(getBaseContext(), R.layout.qj, null);
        this.f89532o = linearLayout;
        this.f89525e.addHeaderView(linearLayout);
        f4 f4Var = new f4(this, null);
        this.f89531n = f4Var;
        this.f89525e.setAdapter((ListAdapter) f4Var);
        this.f89525e.setOnItemClickListener(new y3(this, getIntent()));
        setBackBtn(new z3(this));
        View viewInflate = View.inflate(this, R.layout.qi, null);
        this.f89533p = viewInflate;
        LinearLayout linearLayout2 = this.f89532o;
        if (linearLayout2 != null) {
            linearLayout2.addView(viewInflate);
        }
        ((TextView) this.f89533p.findViewById(R.id.bah)).setText(R.string.avj);
        View view = this.f89533p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardShopUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardShopUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f89528h = (cm1.j) getIntent().getParcelableExtra("key_card_info_data");
        String stringExtra = getIntent().getStringExtra("KEY_CARD_TP_ID");
        String stringExtra2 = getIntent().getStringExtra("KEY_CARD_ID");
        if (this.f89528h != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardShopUI", "onCreate  mCardInfo != null", null);
            this.f89529i = this.f89528h.f();
            this.f89530m = this.f89528h.g();
        } else if (!TextUtils.isEmpty(stringExtra)) {
            this.f89529i = stringExtra;
            if (TextUtils.isEmpty(stringExtra2)) {
                stringExtra2 = "";
            }
            this.f89530m = stringExtra2;
        }
        if (TextUtils.isEmpty(this.f89529i)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardShopUI", "onCreate  mCardTpid == null", null);
            finish();
        }
        boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 69, null, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardShopUI", "checkPermission checkLocation[%b]", Boolean.valueOf(zGa));
        this.f89534q = zGa;
        if (zGa) {
            K6();
        }
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f89534q) {
            unregisterReceiver(this.f89535r);
        }
        gm1.t0.Ia().a(this.f89529i, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardShopUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardShopUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 69) {
            return;
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.baz), false, new d4(this), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardShopUI", "onMPermissionGranted LocationPermissionGranted " + this.f89534q, null);
        if (this.f89534q) {
            return;
        }
        this.f89534q = true;
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(h4.class);
    }
}
