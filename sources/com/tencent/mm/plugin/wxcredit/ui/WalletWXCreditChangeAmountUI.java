package com.tencent.mm.plugin.wxcredit.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import c05.b;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.ListViewInScrollView;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import ie0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import km4.c;
import km4.l;
import lm4.e;
import lm4.f;
import lm4.g;
import lm4.h;
import lm4.i;
import lm4.j;
import lm4.k;
import lm4.m;
import lm4.n;
import lm4.o;
import tw4.e1;

/* loaded from: classes10.dex */
public class WalletWXCreditChangeAmountUI extends WalletBaseUI implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public List f178308e;

    /* renamed from: g, reason: collision with root package name */
    public l f178310g;

    /* renamed from: h, reason: collision with root package name */
    public l f178311h;

    /* renamed from: m, reason: collision with root package name */
    public boolean f178313m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f178314n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f178315o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f178316p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f178317q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f178318r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f178319s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f178320t;

    /* renamed from: u, reason: collision with root package name */
    public EditText f178321u;

    /* renamed from: v, reason: collision with root package name */
    public EditText f178322v;

    /* renamed from: w, reason: collision with root package name */
    public EditText f178323w;

    /* renamed from: x, reason: collision with root package name */
    public EditText f178324x;

    /* renamed from: f, reason: collision with root package name */
    public final List f178309f = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public int f178312i = -1;

    /* renamed from: y, reason: collision with root package name */
    public final BaseAdapter f178325y = new o(this);

    /* renamed from: z, reason: collision with root package name */
    public final BaseAdapter f178326z = new e(this);

    public static void L6(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        ArrayList arrayList = (ArrayList) walletWXCreditChangeAmountUI.f178309f;
        arrayList.clear();
        if (walletWXCreditChangeAmountUI.f178313m) {
            Iterator it = ((ArrayList) walletWXCreditChangeAmountUI.f178308e).iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                if (lVar.f291553a != 2) {
                    arrayList.add(lVar);
                }
            }
            return;
        }
        Iterator it5 = ((ArrayList) walletWXCreditChangeAmountUI.f178308e).iterator();
        while (it5.hasNext()) {
            l lVar2 = (l) it5.next();
            if (lVar2.f291553a != 1) {
                arrayList.add(lVar2);
            }
        }
    }

    public final void M6() {
        l lVar = this.f178310g;
        if (lVar != null) {
            this.f178315o.setText(lVar.f291557e);
            if (this.f178310g.f291560h != null) {
                this.f178319s.setVisibility(0);
                this.f178321u.setVisibility(8);
                this.f178317q.setText(this.f178310g.f291560h.f291557e);
                this.f178322v.setHint(this.f178310g.f291560h.f291558f);
                if ("Y".equals(this.f178310g.f291555c)) {
                    this.f178317q.setVisibility(0);
                    this.f178322v.setVisibility(0);
                    this.f178319s.setText(R.string.f46580zu);
                } else {
                    this.f178317q.setVisibility(8);
                    this.f178322v.setVisibility(8);
                    if ("N".equals(this.f178310g.f291555c)) {
                        this.f178319s.setText(R.string.f46474wx);
                    }
                }
            } else {
                this.f178319s.setVisibility(8);
                this.f178321u.setVisibility(0);
                this.f178321u.setHint(this.f178310g.f291558f);
                this.f178317q.setVisibility(8);
                this.f178322v.setVisibility(8);
            }
        }
        l lVar2 = this.f178311h;
        if (lVar2 != null) {
            this.f178316p.setText(lVar2.f291557e);
            if (this.f178311h.f291560h == null) {
                this.f178320t.setVisibility(8);
                this.f178323w.setVisibility(0);
                this.f178323w.setHint(this.f178311h.f291558f);
                this.f178318r.setVisibility(8);
                this.f178324x.setVisibility(8);
                return;
            }
            this.f178320t.setVisibility(0);
            this.f178323w.setVisibility(8);
            this.f178318r.setText(this.f178311h.f291560h.f291557e);
            this.f178324x.setHint(this.f178311h.f291560h.f291558f);
            if ("Y".equals(this.f178311h.f291555c)) {
                this.f178318r.setVisibility(0);
                this.f178324x.setVisibility(0);
                this.f178320t.setText(R.string.f46580zu);
            } else {
                this.f178318r.setVisibility(8);
                this.f178324x.setVisibility(8);
                if ("N".equals(this.f178311h.f291555c)) {
                    this.f178320t.setText(R.string.f46474wx);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d8p;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.f49371l31);
        this.f178315o = (TextView) findViewById(R.id.pfo);
        this.f178317q = (TextView) findViewById(R.id.pfp);
        this.f178316p = (TextView) findViewById(R.id.pfq);
        this.f178318r = (TextView) findViewById(R.id.pfr);
        this.f178321u = (EditText) findViewById(R.id.pfe);
        this.f178322v = (EditText) findViewById(R.id.pff);
        this.f178323w = (EditText) findViewById(R.id.pfg);
        this.f178324x = (EditText) findViewById(R.id.pfh);
        this.f178319s = (TextView) findViewById(R.id.pfi);
        this.f178320t = (TextView) findViewById(R.id.pfj);
        this.f178319s.setOnClickListener(this);
        this.f178320t.setOnClickListener(this);
        this.f178315o.setOnClickListener(new g(this));
        this.f178316p.setOnClickListener(new h(this));
        setBackBtn(new i(this));
        findViewById(R.id.kao).setOnClickListener(new j(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.pfi) {
            this.f178314n = true;
            showDialog(2);
        } else if (view.getId() == R.id.pfj) {
            this.f178314n = false;
            showDialog(2);
        }
        a.h(this, "com/tencent/mm/plugin/wxcredit/ui/WalletWXCreditChangeAmountUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        M6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        if (i16 == 1) {
            View viewInflate = getLayoutInflater().inflate(R.layout.d6z, (ViewGroup) null);
            ListViewInScrollView listViewInScrollView = (ListViewInScrollView) viewInflate.findViewById(R.id.f39476mf);
            listViewInScrollView.setAdapter((ListAdapter) this.f178325y);
            listViewInScrollView.setOnItemClickListener(new k(this));
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = b.a(this).getString(R.string.l2z);
            aVar.L = viewInflate;
            aVar.G = null;
            g0 g0Var = new g0(this, R.style.f50314wd);
            g0Var.e(aVar);
            a0 a0Var = aVar.f198329m;
            if (a0Var == null) {
                return g0Var;
            }
            a0Var.a(g0Var.f198412r);
            return g0Var;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return e1.E(this, "", "", true);
            }
            String string = getString(R.string.l2y);
            int i17 = this.f178312i;
            if (i17 > 0) {
                string = getString(R.string.l2w, Integer.valueOf(i17));
            }
            return e1.t(this, string, null, new m(this), new n(this));
        }
        View viewInflate2 = getLayoutInflater().inflate(R.layout.d6z, (ViewGroup) null);
        ListViewInScrollView listViewInScrollView2 = (ListViewInScrollView) viewInflate2.findViewById(R.id.f39476mf);
        listViewInScrollView2.setAdapter((ListAdapter) this.f178326z);
        listViewInScrollView2.setOnItemClickListener(new lm4.l(this));
        com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
        aVar2.f198315a = b.a(this).getString(R.string.l2v);
        aVar2.L = viewInflate2;
        aVar2.G = null;
        g0 g0Var2 = new g0(this, R.style.f50314wd);
        g0Var2.e(aVar2);
        a0 a0Var2 = aVar2.f198329m;
        if (a0Var2 == null) {
            return g0Var2;
        }
        a0Var2.a(g0Var2.f198412r);
        return g0Var2;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof km4.e) {
                km4.e eVar = (km4.e) n1Var;
                List list = eVar.f291532d;
                this.f178308e = list;
                this.f178312i = eVar.f291534f;
                if (list != null && list.size() >= 2) {
                    this.f178310g = (l) this.f178308e.get(0);
                    l lVar = (l) this.f178308e.get(1);
                    this.f178311h = lVar;
                    this.f178310g.f291553a = 1;
                    lVar.f291553a = 2;
                }
                M6();
                return true;
            }
        } else if (n1Var instanceof c) {
            e1.F(this, str, null, false, new f(this));
            return true;
        }
        return false;
    }
}
