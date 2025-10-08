package com.tencent.mm.plugin.account.friend.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.nb;
import com.tencent.wxmm.v2helper;
import g70.f;
import h70.j;
import java.util.List;
import l01.a;
import nz0.i;
import nz0.k;
import rg0.j1;
import rg0.m;
import rw4.g;
import rz0.k0;
import rz0.m0;
import sz0.a0;
import sz0.n;
import sz0.o;
import sz0.p;
import sz0.q;
import sz0.r;
import sz0.s;
import sz0.t;
import sz0.u;
import sz0.v;
import sz0.w;
import sz0.x;
import tw4.e1;
import ur.d;
import vr.v1;
import yz0.e;

/* loaded from: classes13.dex */
public class FindMContactInviteUI extends MMWizardActivity {

    /* renamed from: f */
    public ListView f68902f;

    /* renamed from: g */
    public m0 f68903g;

    /* renamed from: i */
    public View f68905i;

    /* renamed from: u */
    public int f68914u;

    /* renamed from: v */
    public List f68915v;

    /* renamed from: w */
    public String f68916w;

    /* renamed from: h */
    public ProgressDialog f68904h = null;

    /* renamed from: m */
    public TextView f68906m = null;

    /* renamed from: n */
    public TextView f68907n = null;

    /* renamed from: o */
    public TextView f68908o = null;

    /* renamed from: p */
    public TextView f68909p = null;

    /* renamed from: q */
    public Button f68910q = null;

    /* renamed from: r */
    public String f68911r = null;

    /* renamed from: s */
    public u0 f68912s = null;

    /* renamed from: t */
    public int f68913t = 2;

    /* renamed from: x */
    public boolean f68917x = true;

    /* renamed from: y */
    public final k0 f68918y = new s(this);

    public static void Q6(FindMContactInviteUI findMContactInviteUI) {
        findMContactInviteUI.hideVKB();
        if (findMContactInviteUI.f68903g.c() != 0) {
            e1.t(findMContactInviteUI, findMContactInviteUI.getString(R.string.cgf), "", new a0(findMContactInviteUI), new n(findMContactInviteUI));
            return;
        }
        a.e(findMContactInviteUI.f68916w);
        findMContactInviteUI.hideVKB();
        findMContactInviteUI.N6(1);
    }

    public final void R6() {
        this.f68904h = e1.P(getContext(), getString(R.string.yv), getString(R.string.gwe), true, true, new q(this));
        j1.e().g(new r(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ad8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ((TextView) findViewById(R.id.jmw)).setText(R.string.gwc);
        this.f68902f = (ListView) findViewById(R.id.jmy);
        int i16 = this.f68913t;
        if (i16 == 2) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.ad9, (ViewGroup) null);
            this.f68905i = viewInflate;
            this.f68906m = (TextView) viewInflate.findViewById(R.id.g5n);
            this.f68907n = (TextView) this.f68905i.findViewById(R.id.g5q);
            this.f68908o = (TextView) this.f68905i.findViewById(R.id.e57);
            this.f68910q = (Button) this.f68905i.findViewById(R.id.e56);
            this.f68907n.setText(getString(R.string.cgl));
            this.f68908o.setText(getString(R.string.cgi));
            this.f68910q.setText(getString(R.string.cgg, 0));
            this.f68909p = (TextView) this.f68905i.findViewById(R.id.jmr);
        } else if (i16 == 1) {
            View viewInflate2 = LayoutInflater.from(this).inflate(R.layout.ad_, (ViewGroup) null);
            this.f68905i = viewInflate2;
            this.f68906m = (TextView) viewInflate2.findViewById(R.id.g5n);
            this.f68907n = (TextView) this.f68905i.findViewById(R.id.g5q);
            this.f68908o = (TextView) this.f68905i.findViewById(R.id.e57);
            this.f68910q = (Button) this.f68905i.findViewById(R.id.e56);
            this.f68907n.setText(getString(R.string.cgi));
            this.f68908o.setText(getString(R.string.cgi));
            this.f68910q.setText(getString(R.string.cgh));
        } else {
            View viewInflate3 = LayoutInflater.from(this).inflate(R.layout.ad9, (ViewGroup) null);
            this.f68905i = viewInflate3;
            this.f68906m = (TextView) viewInflate3.findViewById(R.id.g5n);
            this.f68907n = (TextView) this.f68905i.findViewById(R.id.g5q);
            this.f68908o = (TextView) this.f68905i.findViewById(R.id.e57);
            this.f68910q = (Button) this.f68905i.findViewById(R.id.e56);
            this.f68907n.setText(getString(R.string.cgl));
            this.f68908o.setText(getString(R.string.cgi));
            this.f68910q.setText(getString(R.string.cgg, 0));
            this.f68909p = (TextView) this.f68905i.findViewById(R.id.jmr);
        }
        this.f68903g = new m0(this, this.f68918y, 2);
        this.f68910q.setOnClickListener(new t(this));
        TextView textView = this.f68909p;
        if (textView != null) {
            textView.setOnClickListener(new u(this));
            this.f68909p.setVisibility(8);
        }
        this.f68902f.addHeaderView(this.f68905i);
        this.f68902f.setAdapter((ListAdapter) this.f68903g);
        this.f68902f.setOnScrollListener(new rw4.a());
        this.f68902f.setOnTouchListener(new v(this));
        addTextOptionMenu(0, getString(R.string.v5), new w(this));
        setToTop(new x(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.cgk);
        ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
        nb.e();
        this.f68911r = getIntent().getStringExtra("regsetinfo_ticket");
        this.f68914u = getIntent().getIntExtra("login_type", 0);
        this.f68913t = getIntent().getIntExtra("regsetinfo_NextStyle", 2);
        this.f68916w = a.a();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        g gVar;
        if (this.f68912s != null) {
            j1.d().s(v2helper.EMethodSetSendToNetworkOn, this.f68912s);
            this.f68912s = null;
        }
        m0 m0Var = this.f68903g;
        if (m0Var != null && (gVar = m0Var.f350969o) != null) {
            gVar.a();
            m0Var.f350969o = null;
        }
        ((i) ((e) n0.c(e.class))).getClass();
        j1.b().c();
        k.da().getClass();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        a.e(this.f68916w);
        hideVKB();
        N6(1);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f68914u == 1) {
            StringBuilder sb6 = new StringBuilder();
            j1.b();
            sb6.append(m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R300_400_QQ,");
            j1.b();
            sb6.append(m.f("R300_400_QQ"));
            sb6.append(",2");
            a.c(10645, false, sb6.toString());
            return;
        }
        StringBuilder sb7 = new StringBuilder();
        j1.b();
        sb7.append(m.e());
        sb7.append(",");
        sb7.append(getClass().getName());
        sb7.append(",R300_400_phone,");
        j1.b();
        sb7.append(m.f("R300_400_phone"));
        sb7.append(",2");
        a.c(10645, false, sb7.toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.FindMContactInviteUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.FindMContactInviteUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 48) {
            return;
        }
        if (iArr[0] == 0) {
            R6();
        } else {
            this.f68917x = false;
            e1.B(this, getString(R.string.hhf), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new o(this), new p(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f68903g.notifyDataSetChanged();
        if (this.f68914u == 1) {
            StringBuilder sb6 = new StringBuilder();
            j1.b();
            sb6.append(m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R300_400_QQ,");
            j1.b();
            sb6.append(m.f("R300_400_QQ"));
            sb6.append(",1");
            a.c(10645, true, sb6.toString());
        } else {
            StringBuilder sb7 = new StringBuilder();
            j1.b();
            sb7.append(m.e());
            sb7.append(",");
            sb7.append(getClass().getName());
            sb7.append(",R300_400_phone,");
            j1.b();
            sb7.append(m.f("R300_400_phone"));
            sb7.append(",1");
            a.c(10645, true, sb7.toString());
        }
        if (this.f68917x) {
            ((f) ((j) n0.c(j.class))).getClass();
            boolean zA = pp4.u.a(this, "android.permission.READ_CONTACTS", 48, null, null);
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.FindMContactInviteUI", "summerper checkPermission checkContacts[%b],stack[%s]", boolValueOf, new c4());
            if (zA) {
                R6();
            }
        }
    }
}
