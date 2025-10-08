package com.tencent.mm.plugin.product.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ListViewInScrollView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.d85;
import wq4.db0;
import wq4.gi0;
import wq4.u4;

/* loaded from: classes13.dex */
public class MallProductSubmitUI extends MallBaseUI implements s20.e {
    public static final /* synthetic */ int A = 0;

    /* renamed from: f, reason: collision with root package name */
    public RelativeLayout f144425f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f144426g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f144427h;

    /* renamed from: i, reason: collision with root package name */
    public MallProductItemView f144428i;

    /* renamed from: m, reason: collision with root package name */
    public MallProductItemView f144429m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f144430n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f144431o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f144432p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f144433q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f144434r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f144435s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f144436t;

    /* renamed from: u, reason: collision with root package name */
    public ListView f144437u;

    /* renamed from: v, reason: collision with root package name */
    public h f144438v;

    /* renamed from: w, reason: collision with root package name */
    public Button f144439w;

    /* renamed from: x, reason: collision with root package name */
    public nf3.j f144440x;

    /* renamed from: y, reason: collision with root package name */
    public nf3.l f144441y;

    /* renamed from: z, reason: collision with root package name */
    public w f144442z;

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (x8.K0(this.f144440x.e())) {
            return;
        }
        this.f144430n.post(new e1(this, bitmap));
    }

    public final void K6() {
        String string;
        int i16;
        LinkedList linkedList;
        nf3.t tVar = this.f144440x.f310899b;
        if (this.f144441y != null) {
            TextView textView = this.f144433q;
            StringBuilder sb6 = new StringBuilder();
            int i17 = this.f144441y.f310919i;
            sb6.append(nf3.h.c(i17, i17, tVar.f310949e.f319329w));
            sb6.append(" x ");
            sb6.append(this.f144440x.f310903f);
            textView.setText(sb6.toString());
        } else {
            TextView textView2 = this.f144433q;
            of3.c cVar = tVar.f310949e;
            textView2.setText(nf3.h.c(cVar.f319316g, cVar.f319317h, cVar.f319329w));
        }
        if (!x8.K0(this.f144440x.e())) {
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            o oVar = new o(this.f144440x.e());
            ((r20.e) fVar).getClass();
            this.f144430n.setImageBitmap(yy0.w0.d(oVar));
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        }
        this.f144431o.setText(tVar.f310949e.f319313d);
        TextView textView3 = this.f144432p;
        nf3.j jVar = this.f144440x;
        StringBuilder sb7 = new StringBuilder();
        Iterator it = jVar.f310899b.f310949e.f319326t.iterator();
        while (it.hasNext()) {
            of3.m mVar = (of3.m) it.next();
            String str = (String) ((HashMap) jVar.f310912o).get(mVar.f319356d);
            if (str != null) {
                Iterator it5 = mVar.f319358f.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        of3.h hVar = (of3.h) it5.next();
                        if (str.equals(hVar.f319341d)) {
                            sb7.append(hVar.f319342e);
                            sb7.append(" ");
                            break;
                        }
                    }
                }
            }
        }
        textView3.setText(sb7.toString());
        d85 d85VarH = this.f144440x.h();
        String string2 = "";
        if (d85VarH == null || x8.K0(d85VarH.f397221e)) {
            this.f144429m.setSummary("");
        } else {
            this.f144429m.setSummary(d85VarH.f397221e);
        }
        if ((this.f144440x.d().f144541b & 1) > 0) {
            string = "";
        } else {
            gi0 gi0Var = this.f144440x.f310905h;
            if (gi0Var != null) {
                this.f144428i.setEnabled(true);
                this.f144428i.setClickable(true);
                this.f144428i.setSummary(nf3.h.a(this, gi0Var));
                string = getString(R.string.gsd, nf3.h.b(gi0Var.f399943e, gi0Var.f399944f));
                this.f144427h.setVisibility(8);
            } else {
                this.f144428i.setEnabled(false);
                this.f144428i.setClickable(false);
                this.f144428i.setSummary(getString(R.string.gse));
                this.f144427h.setVisibility(0);
                string = "";
            }
        }
        int iF = this.f144440x.f();
        if (iF > 0) {
            boolean z16 = x8.f182599a;
            string2 = getString(R.string.gsc, nf3.h.b(iF, tVar.f310949e.f319329w));
        }
        nf3.j jVar2 = this.f144440x;
        jVar2.getClass();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = jVar2.f310914q;
        if (linkedList3 != null) {
            Iterator it6 = linkedList3.iterator();
            while (it6.hasNext()) {
                wq4.n1 n1Var = (wq4.n1) it6.next();
                of3.a aVar = new of3.a();
                aVar.f319306d = n1Var.f405309d;
                aVar.f319307e = n1Var.f405310e;
                String str2 = n1Var.f405312g;
                aVar.f319309g = str2;
                int i18 = n1Var.f405311f;
                aVar.f319308f = i18;
                aVar.f319310h = n1Var.f405313h;
                if (i18 == 1) {
                    Map map = jVar2.f310917t;
                    if (map == null || ((HashMap) map).size() <= 0 || (linkedList = (LinkedList) ((HashMap) jVar2.f310917t).get(str2)) == null || linkedList.size() <= 0) {
                        i16 = 0;
                    } else {
                        Iterator it7 = linkedList.iterator();
                        i16 = 0;
                        while (it7.hasNext()) {
                            i16 += ((db0) it7.next()).f397266e;
                        }
                    }
                    if (i16 > 0) {
                        aVar.f319307e = getString(R.string.gs9, nf3.h.b(i16, jVar2.f310899b.f310949e.f319329w));
                    }
                }
                linkedList2.add(aVar);
            }
        }
        if (linkedList2.size() > 0) {
            this.f144437u.setVisibility(0);
            this.f144438v.c(linkedList2);
            this.f144438v.notifyDataSetChanged();
        } else {
            this.f144437u.setVisibility(8);
        }
        u4 u4Var = this.f144440x.f310906i;
        if (u4Var != null) {
            this.f144426g.setText(Html.fromHtml(String.format("%s %s<br><br>%s %s %s", u4Var.f411295h, u4Var.f411296i, u4Var.f411292e, u4Var.f411293f, u4Var.f411294g)));
        }
        String str3 = string + string2;
        if (x8.K0(str3)) {
            this.f144435s.setVisibility(0);
            this.f144434r.setVisibility(8);
        } else {
            this.f144434r.setText(getString(R.string.gsb, str3));
            this.f144435s.setVisibility(8);
            this.f144434r.setVisibility(0);
        }
        this.f144436t.setText(nf3.h.b(this.f144440x.o(), tVar.f310949e.f319329w));
        this.f144439w.setEnabled(this.f144440x.b());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cam;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.gsh);
        this.f144425f = (RelativeLayout) findViewById(R.id.jab);
        this.f144426g = (TextView) findViewById(R.id.jad);
        this.f144427h = (TextView) findViewById(R.id.jac);
        this.f144428i = (MallProductItemView) findViewById(R.id.jaf);
        this.f144429m = (MallProductItemView) findViewById(R.id.jah);
        this.f144430n = (ImageView) findViewById(R.id.jag);
        this.f144431o = (TextView) findViewById(R.id.jao);
        this.f144432p = (TextView) findViewById(R.id.jai);
        this.f144433q = (TextView) findViewById(R.id.jam);
        this.f144434r = (TextView) findViewById(R.id.jal);
        this.f144435s = (TextView) findViewById(R.id.jak);
        this.f144436t = (TextView) findViewById(R.id.jap);
        this.f144437u = (ListView) findViewById(R.id.jaj);
        h hVar = new h(this);
        this.f144438v = hVar;
        this.f144437u.setAdapter((ListAdapter) hVar);
        this.f144437u.setOnItemClickListener(new z0(this));
        Button button = (Button) findViewById(R.id.jan);
        this.f144439w = button;
        button.setOnClickListener(new a1(this));
        this.f144425f.setOnClickListener(new b1(this));
        this.f144428i.setOnClickListener(new c1(this));
        this.f144429m.setOnClickListener(new d1(this));
        this.f144429m.setVisibility((this.f144440x.d().f144541b & 2) > 0 ? 0 : 8);
        if ((this.f144440x.d().f144541b & 1) > 0) {
            this.f144428i.setEnabled(false);
            this.f144428i.setClickable(false);
            this.f144428i.setSummary(getString(R.string.gsf));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        this.f144442z.b(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.product.ui.MallBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f144442z = new w(getContext(), new y0(this));
        nf3.j jVarDa = mf3.e.aa().da();
        this.f144440x = jVarDa;
        this.f144441y = jVarDa.f310915r;
        initView();
        K6();
    }

    @Override // com.tencent.mm.plugin.product.ui.MallBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        LinkedList linkedList;
        if (i16 != 1 || (linkedList = this.f144440x.f310913p) == null) {
            return super.onCreateDialog(i16);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(nf3.h.a(this, (gi0) it.next()));
        }
        String string = getString(R.string.gs7);
        f1 f1Var = new f1(this);
        q qVar = new q(this, 1);
        ListViewInScrollView listViewInScrollView = (ListViewInScrollView) View.inflate(this, R.layout.byq, null);
        listViewInScrollView.setOnItemClickListener(new p(f1Var, qVar));
        qVar.f144528f = arrayList;
        qVar.f144529g = 0;
        listViewInScrollView.setAdapter((ListAdapter) qVar);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = string;
        aVar.L = listViewInScrollView;
        aVar.G = null;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        return g0Var;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        this.f144442z.c();
        super.onStart();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        this.f144442z.d();
        super.onStop();
    }
}
