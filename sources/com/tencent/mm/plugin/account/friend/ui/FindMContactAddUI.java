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
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.nb;
import gr.k;
import java.util.LinkedList;
import java.util.List;
import pp4.u;
import rg0.j1;
import rz0.k0;
import rz0.m0;
import sz0.a;
import sz0.b;
import sz0.c;
import sz0.e;
import sz0.f;
import sz0.g;
import sz0.h;
import sz0.i;
import sz0.j;
import sz0.l;
import sz0.m;
import tw4.e1;
import ur.d;
import vr.v1;
import wq4.uw3;
import xp4.d4;

/* loaded from: classes13.dex */
public class FindMContactAddUI extends MMWizardActivity {

    /* renamed from: f, reason: collision with root package name */
    public ListView f68884f;

    /* renamed from: g, reason: collision with root package name */
    public m0 f68885g;

    /* renamed from: i, reason: collision with root package name */
    public View f68887i;

    /* renamed from: v, reason: collision with root package name */
    public int f68897v;

    /* renamed from: w, reason: collision with root package name */
    public List f68898w;

    /* renamed from: x, reason: collision with root package name */
    public String f68899x;

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f68886h = null;

    /* renamed from: m, reason: collision with root package name */
    public TextView f68888m = null;

    /* renamed from: n, reason: collision with root package name */
    public TextView f68889n = null;

    /* renamed from: o, reason: collision with root package name */
    public TextView f68890o = null;

    /* renamed from: p, reason: collision with root package name */
    public TextView f68891p = null;

    /* renamed from: q, reason: collision with root package name */
    public Button f68892q = null;

    /* renamed from: r, reason: collision with root package name */
    public String f68893r = null;

    /* renamed from: s, reason: collision with root package name */
    public u0 f68894s = null;

    /* renamed from: t, reason: collision with root package name */
    public String f68895t = "";

    /* renamed from: u, reason: collision with root package name */
    public int f68896u = 2;

    /* renamed from: y, reason: collision with root package name */
    public boolean f68900y = true;

    /* renamed from: z, reason: collision with root package name */
    public final k0 f68901z = new g(this);

    public static void Q6(FindMContactAddUI findMContactAddUI) {
        findMContactAddUI.hideVKB();
        if (findMContactAddUI.f68885g.c() == 0) {
            e1.z(findMContactAddUI, findMContactAddUI.getString(R.string.cgt), "", findMContactAddUI.getString(R.string.cg6), findMContactAddUI.getString(R.string.cg7), new l(findMContactAddUI), new m(findMContactAddUI));
            return;
        }
        s1 s1VarD = j1.d();
        a aVar = new a(findMContactAddUI);
        findMContactAddUI.f68894s = aVar;
        s1VarD.a(30, aVar);
        findMContactAddUI.f68886h = e1.P(findMContactAddUI.getContext(), findMContactAddUI.getString(R.string.f46545yv), findMContactAddUI.getString(R.string.cgj), true, true, new b(findMContactAddUI));
        m0 m0Var = findMContactAddUI.f68885g;
        m0Var.getClass();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        int i16 = 0;
        while (true) {
            LinkedList linkedList3 = m0Var.f350962e;
            if (i16 >= linkedList3.size()) {
                ((fr.a) ((k) n0.c(k.class))).getClass();
                new d4(m0Var.f350961d, null).g(linkedList, linkedList2);
                return;
            } else {
                if (m0Var.f350966i[i16] == 1) {
                    linkedList.add(((uw3) linkedList3.get(i16)).f412036e);
                    linkedList2.add(52);
                }
                i16++;
            }
        }
    }

    public final void R6() {
        l01.a.e(this.f68899x);
        hideVKB();
        N6(1);
    }

    public final void S6() {
        this.f68886h = e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.gwe), true, true, new e(this));
        j1.e().g(new f(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ad8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ((TextView) findViewById(R.id.jmw)).setText(R.string.gwc);
        this.f68884f = (ListView) findViewById(R.id.jmy);
        int i16 = this.f68896u;
        if (i16 == 2) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.ad9, (ViewGroup) null);
            this.f68887i = viewInflate;
            this.f68888m = (TextView) viewInflate.findViewById(R.id.g5n);
            this.f68889n = (TextView) this.f68887i.findViewById(R.id.g5q);
            this.f68890o = (TextView) this.f68887i.findViewById(R.id.e57);
            this.f68892q = (Button) this.f68887i.findViewById(R.id.e56);
            this.f68889n.setText(getString(R.string.f47175ch4));
            this.f68890o.setText(getString(R.string.f47176ch5));
            this.f68892q.setText(getString(R.string.cg8, 0));
            this.f68891p = (TextView) this.f68887i.findViewById(R.id.jmr);
        } else if (i16 == 1) {
            View viewInflate2 = LayoutInflater.from(this).inflate(R.layout.ad_, (ViewGroup) null);
            this.f68887i = viewInflate2;
            this.f68888m = (TextView) viewInflate2.findViewById(R.id.g5n);
            this.f68889n = (TextView) this.f68887i.findViewById(R.id.g5q);
            this.f68890o = (TextView) this.f68887i.findViewById(R.id.e57);
            this.f68892q = (Button) this.f68887i.findViewById(R.id.e56);
            this.f68889n.setText(getString(R.string.f47175ch4));
            this.f68890o.setText(getString(R.string.f47176ch5));
            this.f68892q.setText(getString(R.string.cg9));
        } else {
            View viewInflate3 = LayoutInflater.from(this).inflate(R.layout.ad9, (ViewGroup) null);
            this.f68887i = viewInflate3;
            this.f68888m = (TextView) viewInflate3.findViewById(R.id.g5n);
            this.f68889n = (TextView) this.f68887i.findViewById(R.id.g5q);
            this.f68890o = (TextView) this.f68887i.findViewById(R.id.e57);
            this.f68892q = (Button) this.f68887i.findViewById(R.id.e56);
            this.f68889n.setText(getString(R.string.f47175ch4));
            this.f68890o.setText(getString(R.string.f47176ch5));
            this.f68892q.setText(getString(R.string.cg8, 0));
            this.f68891p = (TextView) this.f68887i.findViewById(R.id.jmr);
        }
        this.f68885g = new m0(this, this.f68901z, 1);
        this.f68892q.setOnClickListener(new h(this));
        TextView textView = this.f68891p;
        if (textView != null) {
            textView.setOnClickListener(new i(this));
            this.f68891p.setVisibility(8);
        }
        this.f68884f.addHeaderView(this.f68887i);
        this.f68884f.setAdapter((ListAdapter) this.f68885g);
        addTextOptionMenu(0, getString(R.string.f46473ww), new j(this));
        setToTop(new sz0.k(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.cgc);
        ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
        nb.e();
        this.f68893r = getIntent().getStringExtra("regsetinfo_ticket");
        this.f68895t = getIntent().getStringExtra("regsetinfo_NextStep");
        this.f68896u = getIntent().getIntExtra("regsetinfo_NextStyle", 2);
        this.f68897v = getIntent().getIntExtra("login_type", 0);
        this.f68899x = l01.a.a();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f68894s != null) {
            j1.d().s(30, this.f68894s);
            this.f68894s = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        R6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f68897v == 1) {
            StringBuilder sb6 = new StringBuilder();
            j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R300_300_QQ,");
            j1.b();
            sb6.append(rg0.m.f("R300_300_QQ"));
            sb6.append(",2");
            l01.a.c(10645, false, sb6.toString());
            return;
        }
        StringBuilder sb7 = new StringBuilder();
        j1.b();
        sb7.append(rg0.m.e());
        sb7.append(",");
        sb7.append(getClass().getName());
        sb7.append(",R300_300_phone,");
        j1.b();
        sb7.append(rg0.m.f("R300_300_phone"));
        sb7.append(",2");
        l01.a.c(10645, false, sb7.toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.FindMContactAddUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.FindMContactAddUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 48) {
            return;
        }
        if (iArr[0] == 0) {
            S6();
        } else {
            this.f68900y = false;
            e1.B(this, getString(R.string.hhf), getString(R.string.hht), getString(R.string.g6z), getString(R.string.f46319sg), false, new c(this), new sz0.d(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f68885g.notifyDataSetChanged();
        if (this.f68897v == 1) {
            StringBuilder sb6 = new StringBuilder();
            j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R300_300_QQ,");
            j1.b();
            sb6.append(rg0.m.f("R300_300_QQ"));
            sb6.append(",1");
            l01.a.c(10645, true, sb6.toString());
            l01.a.d("R300_300_QQ");
        } else {
            StringBuilder sb7 = new StringBuilder();
            j1.b();
            sb7.append(rg0.m.e());
            sb7.append(",");
            sb7.append(getClass().getName());
            sb7.append(",R300_300_phone,");
            j1.b();
            sb7.append(rg0.m.f("R300_300_phone"));
            sb7.append(",1");
            l01.a.c(10645, true, sb7.toString());
            l01.a.d("R300_300_phone");
        }
        if (this.f68900y) {
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            boolean zA = u.a(this, "android.permission.READ_CONTACTS", 48, null, null);
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.FindMContactAddUI", "summerper checkPermission checkContacts[%b],stack[%s]", boolValueOf, new c4());
            if (zA) {
                S6();
            }
        }
    }
}
