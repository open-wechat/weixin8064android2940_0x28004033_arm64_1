package com.tencent.mm.plugin.account.security.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.ic;
import d01.f;
import d01.g;
import d01.h;
import d01.k;
import g01.n;
import g01.o;
import g01.p;
import g01.q;
import g01.s;
import g01.t;
import g01.u;
import g01.v;
import ht4.o0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kq1.a;
import qp4.m1;
import qq1.c;
import rg0.j1;
import tw4.e1;
import ur.d;
import vn.w0;
import vr.v1;
import w90.e;
import x90.x;

/* loaded from: classes10.dex */
public class MySafeDeviceListUI extends MMPreference implements o0, u0 {

    /* renamed from: v */
    public static final /* synthetic */ int f68965v = 0;

    /* renamed from: e */
    public r f68966e;

    /* renamed from: g */
    public List f68968g;

    /* renamed from: h */
    public v f68969h;

    /* renamed from: i */
    public List f68970i;

    /* renamed from: f */
    public int f68967f = -2;

    /* renamed from: m */
    public final List f68971m = new ArrayList();

    /* renamed from: n */
    public final List f68972n = new ArrayList();

    /* renamed from: o */
    public ProgressDialog f68973o = null;

    /* renamed from: p */
    public int f68974p = 0;

    /* renamed from: q */
    public int f68975q = 0;

    /* renamed from: r */
    public final MenuItem.OnMenuItemClickListener f68976r = new n(this);

    /* renamed from: s */
    public final q3 f68977s = new p(this);

    /* renamed from: t */
    public final q3 f68978t = new q3(Looper.getMainLooper());

    /* renamed from: u */
    public final Runnable f68979u = new t(this);

    public final void M6(h hVar, SimpleDateFormat simpleDateFormat) {
        SafeDeviceListPreference safeDeviceListPreference = new SafeDeviceListPreference(this, null);
        safeDeviceListPreference.J("mysafedevice_" + hVar.field_uid);
        x xVar = (x) n0.c(x.class);
        String str = hVar.field_name;
        ((e) xVar).getClass();
        safeDeviceListPreference.S(a0.i(this, str));
        if (!hVar.field_online) {
            safeDeviceListPreference.P(m1.f(getContext(), hVar.field_createtime * 1000, false));
        }
        v vVar = this.f68969h;
        safeDeviceListPreference.S = vVar;
        safeDeviceListPreference.T = vVar;
        safeDeviceListPreference.L = hVar;
        ((h0) this.f68966e).d(safeDeviceListPreference, -1);
        if (vc5.h.f380943a.a(hVar.field_uid, w0.k(), "MySafeDeviceListUI", false)) {
            return;
        }
        ((LinkedList) this.f68968g).add(safeDeviceListPreference);
    }

    public final void N6() {
        ((LinkedList) this.f68968g).clear();
        this.f68970i = k.aa().x0();
        ArrayList arrayList = (ArrayList) this.f68971m;
        arrayList.clear();
        ArrayList arrayList2 = (ArrayList) this.f68972n;
        arrayList2.clear();
        Collections.sort(this.f68970i, new g01.r(this));
        for (h hVar : this.f68970i) {
            boolean z16 = hVar.field_online;
            vc5.h hVar2 = vc5.h.f380943a;
            if (z16) {
                if (hVar2.a(hVar.field_uid, w0.k(), "MySafeDeviceListUI", false)) {
                    m2.j("MicroMsg.MySafeDeviceListUI", "my device uuid: " + hVar.field_uid, null);
                    arrayList.add(0, hVar);
                } else {
                    arrayList.add(hVar);
                }
            } else if (hVar2.a(hVar.field_uid, w0.k(), "MySafeDeviceListUI", false)) {
                arrayList.add(0, hVar);
            } else {
                arrayList2.add(hVar);
            }
        }
        ((h0) this.f68966e).t();
        ((h0) this.f68966e).g(R.xml.bn);
        if (((LinkedList) this.f68970i).size() == 0) {
            ((h0) this.f68966e).w("my_safe_device_list_tip");
            ((h0) this.f68966e).w("my_online_device_list_tip");
            ((h0) this.f68966e).w("my_offline_device_list_tip");
            showOptionMenu(false);
            return;
        }
        if (this.f68967f == 1) {
            addTextOptionMenu(0, getString(R.string.i7q), this.f68976r);
            this.f68967f = ~this.f68967f;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy-MM-dd HH:mm:ss");
        if (arrayList.size() > 0) {
            PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(getContext(), null);
            preferenceTitleCategory.S(getContext().getString(R.string.isn));
            ((h0) this.f68966e).d(preferenceTitleCategory, -1);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            M6((h) it.next(), simpleDateFormat);
        }
        if (arrayList2.size() > 0) {
            PreferenceTitleCategory preferenceTitleCategory2 = new PreferenceTitleCategory(getContext(), null);
            preferenceTitleCategory2.S(getContext().getString(R.string.ism));
            ((h0) this.f68966e).d(preferenceTitleCategory2, -1);
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            M6((h) it5.next(), simpleDateFormat);
        }
        showOptionMenu(true);
        q3 q3Var = this.f68978t;
        Runnable runnable = this.f68979u;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
        getListView().addOnLayoutChangeListener(new s(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getFooterView() {
        TextView textView = (TextView) ad.b(getContext()).inflate(R.layout.chg, (ViewGroup) getListView().getParent(), false).findViewById(R.id.mq8);
        this.f68974p = textView.getPaddingTop();
        textView.setText(String.format("<a href='%s'>%s</a>", getString(R.string.ij_), getString(R.string.i7u)));
        ((e) ((x) n0.c(x.class))).Ta(textView, 1);
        return textView;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new q(this));
        this.f68966e = getPreferenceScreen();
        this.f68968g = new LinkedList();
        this.f68969h = new v(this, null);
        addTextOptionMenu(0, getString(R.string.i7q), this.f68976r);
        setMMTitle(R.string.isk);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(850, this);
        j1.d().a(361, this);
        k.aa().add(this);
        initView();
        f fVar = new f();
        j1.d().g(fVar);
        this.f68973o = e1.P(this, getString(R.string.yv), getString(R.string.zr), true, true, new o(this, fVar));
        a aVar = (a) ((a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, c.MySafeDeviceListUI);
        aVar.Rd(this, getClass().getSimpleName());
        aVar.ae(this, 4, 28198);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(850, this);
        j1.d().s(361, this);
        k.aa().remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        m2.j("MicroMsg.MySafeDeviceListUI", "notify " + str, null);
        this.f68977s.post(new u(this));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        String str = preference.f186190q;
        if (x8.K0(str)) {
            m2.e("MicroMsg.MySafeDeviceListUI", "null key", null);
            return false;
        }
        if (!str.startsWith("mysafedevice_")) {
            return true;
        }
        h hVar = ((SafeDeviceListPreference) preference).L;
        Intent intent = new Intent(getContext(), (Class<?>) MySafeDeviceDetailUI.class);
        intent.putExtra("INTENT_Device_Uid", hVar.field_uid);
        intent.putExtra("INTENT_Device_Name", hVar.field_name);
        intent.putExtra("INTENT_Device_Type", hVar.field_devicetype);
        intent.putExtra("INTENT_Device_LastActiveTime", hVar.field_createtime);
        intent.putExtra("INTENT_Device_IsOnline", hVar.field_online);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/security/ui/MySafeDeviceListUI", "startDeviceDetail", "(Lcom/tencent/mm/plugin/account/security/model/SafeDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/security/ui/MySafeDeviceListUI", "startDeviceDetail", "(Lcom/tencent/mm/plugin/account/security/model/SafeDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f68977s.postDelayed(new Runnable() { // from class: g01.m$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = MySafeDeviceListUI.f68965v;
                this.f234542d.N6();
            }
        }, 200L);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.MySafeDeviceListUI", "errorCode %d, errorMsg %s, scene %s", Integer.valueOf(i17), str, n1Var);
        ProgressDialog progressDialog = this.f68973o;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f68973o.dismiss();
            this.f68973o = null;
        }
        if (n1Var.getType() == 361) {
            if (i16 != 0 || i17 != 0) {
                ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
                ic.a(this, i16, i17, str, 4);
            } else {
                k.aa().update(((g) n1Var).f207326f, new String[0]);
                e1.S(this, is4.a.r(this, R.string.i7w));
            }
        }
    }
}
