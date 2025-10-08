package com.tencent.mm.plugin.account.bind.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import dr.h0;
import eo.h;
import g70.f;
import h70.j;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import nt0.w1;
import nz0.i;
import nz0.k;
import pp4.u;
import qz0.h4;
import qz0.i4;
import qz0.j4;
import qz0.k4;
import qz0.l4;
import qz0.m4;
import qz0.n4;
import qz0.o4;
import qz0.p4;
import qz0.q4;
import qz0.r4;
import qz0.s4;
import qz0.t4;
import qz0.u4;
import qz0.v4;
import qz0.z3;
import rg0.j1;
import rz0.g1;
import rz0.p0;
import rz0.s1;
import tw4.e1;
import ur.d;
import vr.v1;
import yz0.e;

/* loaded from: classes7.dex */
public class MobileFriendUI extends MMActivity implements u0 {

    /* renamed from: p */
    public static final /* synthetic */ int f68850p = 0;

    /* renamed from: e */
    public ListView f68851e;

    /* renamed from: f */
    public z3 f68852f;

    /* renamed from: g */
    public View f68853g;

    /* renamed from: i */
    public s1 f68855i;

    /* renamed from: m */
    public String f68856m;

    /* renamed from: h */
    public ProgressDialog f68854h = null;

    /* renamed from: n */
    public TextView f68857n = null;

    /* renamed from: o */
    public TextView f68858o = null;

    public static void K6(MobileFriendUI mobileFriendUI, int i16) {
        mobileFriendUI.getClass();
        if (p0.b() != h0.SUCC && p0.b() != h0.SUCC_UNLOAD) {
            View view = mobileFriendUI.f68853g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "setShowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "setShowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mobileFriendUI.f68853g.setOnClickListener(new n4(mobileFriendUI));
            mobileFriendUI.f68851e.setVisibility(8);
            mobileFriendUI.f68857n.setVisibility(8);
            return;
        }
        if (mobileFriendUI.f68852f.getCount() <= 0) {
            mobileFriendUI.f68857n.setVisibility(0);
            mobileFriendUI.f68851e.setVisibility(8);
            View view2 = mobileFriendUI.f68853g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "setShowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "setShowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        mobileFriendUI.f68857n.setVisibility(8);
        mobileFriendUI.f68851e.setVisibility(0);
        View view3 = mobileFriendUI.f68853g;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "setShowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "setShowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void L6() {
        ProgressDialog progressDialog;
        if (p0.g()) {
            return;
        }
        this.f68854h = e1.P(getContext(), getString(R.string.yv), getString(R.string.gwe), true, true, new q4(this));
        if (p0.a()) {
            e eVar = (e) n0.c(e.class);
            r4 r4Var = new r4(this);
            ((i) eVar).getClass();
            if (yy0.e.a(r4Var) || (progressDialog = this.f68854h) == null) {
                return;
            }
            progressDialog.dismiss();
            this.f68854h = null;
            return;
        }
        List listF = p0.f();
        List listD = p0.d();
        if (((ArrayList) listF).size() == 0 && ((ArrayList) listD).size() == 0) {
            j1.d().g(new g1());
        } else {
            this.f68855i = new s1(p0.f(), p0.d());
            j1.d().g(this.f68855i);
        }
    }

    public void M6(rz0.a aVar) {
        if (x8.K0(aVar.i())) {
            m2.e("MicroMsg.MobileFriendUI", "username is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", aVar.i());
        intent.putExtra("Contact_Nick", aVar.g());
        intent.putExtra("Contact_Mobile_MD5", aVar.e());
        intent.putExtra("Contact_Alias", aVar.A);
        intent.putExtra("Contact_Sex", aVar.f350867v);
        intent.putExtra("Contact_Signature", aVar.f350870y);
        intent.putExtra("Contact_RegionCode", e9.q(aVar.E, aVar.f350868w, aVar.f350869x));
        intent.putExtra("Contact_Scene", 13);
        intent.putExtra("Contact_ShowUserName", false);
        ((d) ((v1) n0.c(v1.class))).f375172d.i(intent, this);
    }

    public final void N6() {
        if (h.c(26)) {
            m2.j("MicroMsg.MobileFriendUI", "onCreateAfterMPermissionGranted() checkContacts(android.Manifest.permission.WRITE_CONTACTS)[%b]", Boolean.TRUE);
        }
        L6();
        c1.e(13, 33);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c1y;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.jmw);
        this.f68857n = textView;
        textView.setText(R.string.gwc);
        TextView textView2 = (TextView) findViewById(R.id.dfn);
        this.f68858o = textView2;
        textView2.setText(R.string.gxl);
        this.f68853g = findViewById(R.id.jmz);
        this.f68851e = (ListView) findViewById(R.id.jmy);
        k7 k7Var = new k7(true, true);
        k7Var.f197216i = new s4(this);
        addSearchMenu(true, k7Var);
        m2.j("MicroMsg.MobileFriendUI", "ABTest Type, NEW(%B)", Boolean.TRUE);
        h4 h4Var = new h4(this, new t4(this));
        this.f68852f = h4Var;
        this.f68851e.setAdapter((ListAdapter) h4Var);
        this.f68851e.setOnItemClickListener(new u4(this));
        ((h4) this.f68852f).f341040p = new v4(this);
        if (p0.b() != h0.SUCC && p0.b() != h0.SUCC_UNLOAD) {
            View viewFindViewById = findViewById(R.id.jmz);
            this.f68853g = viewFindViewById;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f68853g.setOnClickListener(new i4(this));
            this.f68851e.setVisibility(8);
        }
        setBackBtn(new j4(this));
        setToTop(new k4(this));
        if (!((w1.q() & 131072) == 0) || p0.g()) {
            e1.j(this, R.string.afr, R.string.yv, R.string.x1, R.string.sg, new l4(this), new m4(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.gwg);
        ((i) ((e) n0.c(e.class))).getClass();
        k.aa().f350877d.i("qqlist", "update addr_upload2 set reserved4=0");
        j1.d().a(32, this);
        j1.d().a(133, this);
        initView();
        ((f) ((j) n0.c(j.class))).getClass();
        boolean zA = u.a(this, "android.permission.READ_CONTACTS", 48, null, null);
        m2.j("MicroMsg.MobileFriendUI", "summerper checkPermission checkContacts(android.Manifest.permission.READ_CONTACTS)[%b]", Boolean.valueOf(zA));
        if (zA) {
            N6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(32, this);
        j1.d().s(133, this);
        this.f68852f.c();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.MobileFriendUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.MobileFriendUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 48) {
            return;
        }
        if (iArr[0] == 0) {
            N6();
        } else {
            e1.B(this, getString(R.string.hhf), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new o4(this), new p4(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f68852f.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        ProgressDialog progressDialog;
        m2.j("MicroMsg.MobileFriendUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() == 32 && (progressDialog = this.f68854h) != null) {
            progressDialog.dismiss();
            this.f68854h = null;
        }
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.MobileFriendUI", "onSceneEnd: errType = " + i16 + ", errCode = " + i17, null);
        }
        if (n1Var.getType() == 133) {
            j1.d().g(new g1());
        }
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() == 32) {
                ((e) n0.c(e.class)).getClass();
            }
            this.f68852f.f();
        } else if (n1Var.getType() == 32) {
            co.a.makeText(this, R.string.gwd, 0).show();
        }
    }
}
