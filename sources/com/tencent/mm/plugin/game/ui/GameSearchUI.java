package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.j7;
import com.tencent.mm.ui.tools.k7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import wq4.cx2;
import wq4.ex2;
import wq4.fx2;
import wq4.gx2;
import wq4.hx2;
import wq4.ix2;
import wq4.jx2;
import wq4.kx2;

/* loaded from: classes9.dex */
public class GameSearchUI extends MMActivity implements com.tencent.mm.modelbase.u0, j7 {

    /* renamed from: y, reason: collision with root package name */
    public static final Pattern f132535y = Pattern.compile("\\s+");

    /* renamed from: e, reason: collision with root package name */
    public k7 f132536e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f132537f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f132538g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f132539h;

    /* renamed from: i, reason: collision with root package name */
    public ListView f132540i;

    /* renamed from: m, reason: collision with root package name */
    public ListView f132541m;

    /* renamed from: n, reason: collision with root package name */
    public View f132542n;

    /* renamed from: o, reason: collision with root package name */
    public z5 f132543o;

    /* renamed from: p, reason: collision with root package name */
    public d6 f132544p;

    /* renamed from: q, reason: collision with root package name */
    public String f132545q;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f132546r;

    /* renamed from: s, reason: collision with root package name */
    public String f132547s;

    /* renamed from: v, reason: collision with root package name */
    public int f132550v;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f132548t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public boolean f132549u = false;

    /* renamed from: w, reason: collision with root package name */
    public final AdapterView.OnItemClickListener f132551w = new i6(this);

    /* renamed from: x, reason: collision with root package name */
    public final AdapterView.OnItemClickListener f132552x = new j6(this);

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    public final void K6(LinkedList linkedList, int i16, boolean z16) {
        LinkedList linkedList2;
        while (true) {
            linkedList2 = this.f132548t;
            if (linkedList2.isEmpty()) {
                break;
            }
            rg0.j1.i();
            rg0.j1.n().f345592b.d((com.tencent.mm.modelbase.n1) linkedList2.pop());
        }
        if (z16) {
            z5 z5Var = this.f132543o;
            z5Var.f133454p = 0;
            z5Var.f133455q = false;
        }
        this.f132546r = linkedList;
        com.tencent.mm.plugin.game.model.a3 a3Var = new com.tencent.mm.plugin.game.model.a3(com.tencent.mm.sdk.platformtools.k2.d(), linkedList, com.tencent.mm.plugin.game.model.f.e(this), this.f132543o.f133454p);
        rg0.j1.d().g(a3Var);
        linkedList2.add(a3Var);
        Iterator it = linkedList.iterator();
        this.f132545q = "";
        while (it.hasNext()) {
            this.f132545q += " " + ((String) it.next());
        }
        String strTrim = this.f132545q.trim();
        this.f132545q = strTrim;
        if (i16 == 1 || i16 == 2) {
            this.f132549u = true;
            this.f132536e.r(strTrim);
        }
    }

    public final void L6(int i16) {
        switch (i16) {
            case 0:
                this.f132537f.setVisibility(8);
                this.f132538g.setVisibility(8);
                this.f132540i.setVisibility(8);
                this.f132541m.setVisibility(8);
                this.f132539h.setVisibility(8);
                break;
            case 1:
                hideVKB();
                ListView listView = this.f132540i;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(listView, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameSearchUI", "updateUI", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                listView.smoothScrollToPosition(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(listView, "com/tencent/mm/plugin/game/ui/GameSearchUI", "updateUI", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                this.f132536e.a();
                this.f132537f.setVisibility(8);
                this.f132538g.setVisibility(8);
                this.f132540i.setVisibility(8);
                this.f132541m.setVisibility(8);
                this.f132539h.setVisibility(0);
                break;
            case 2:
                this.f132537f.setVisibility(8);
                if (this.f132543o.getCount() > 0) {
                    this.f132538g.setVisibility(8);
                    this.f132540i.setVisibility(0);
                } else {
                    this.f132538g.setVisibility(0);
                    this.f132540i.setVisibility(8);
                }
                this.f132541m.setVisibility(8);
                this.f132539h.setVisibility(8);
                break;
            case 3:
                this.f132537f.setVisibility(0);
                this.f132538g.setVisibility(8);
                this.f132540i.setVisibility(8);
                this.f132541m.setVisibility(8);
                this.f132539h.setVisibility(8);
                break;
            case 4:
                this.f132537f.setVisibility(8);
                this.f132538g.setVisibility(0);
                this.f132540i.setVisibility(8);
                this.f132541m.setVisibility(8);
                this.f132539h.setVisibility(8);
                break;
            case 5:
                this.f132537f.setVisibility(8);
                this.f132538g.setVisibility(8);
                this.f132540i.setVisibility(8);
                this.f132541m.setVisibility(0);
                this.f132539h.setVisibility(8);
                break;
            case 6:
                ListView listView2 = this.f132540i;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(listView2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameSearchUI", "updateUI", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                listView2.smoothScrollToPosition(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(listView2, "com/tencent/mm/plugin/game/ui/GameSearchUI", "updateUI", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                this.f132537f.setVisibility(8);
                this.f132538g.setVisibility(8);
                this.f132540i.setVisibility(8);
                this.f132541m.setVisibility(8);
                this.f132539h.setVisibility(0);
                break;
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        if (this.f132549u) {
            this.f132549u = false;
            return;
        }
        String str2 = this.f132547s;
        if (str2 != null) {
            boolean z16 = x8.f182599a;
            if (str2.equals(str == null ? "" : str)) {
                return;
            }
        }
        this.f132547s = str;
        if (!x8.K0(str)) {
            LinkedList linkedList = new LinkedList();
            for (String str3 : f132535y.split(str.replace('*', ' '))) {
                linkedList.add(str3);
            }
            K6(linkedList, 0, true);
            L6(6);
            return;
        }
        while (true) {
            LinkedList linkedList2 = this.f132548t;
            if (linkedList2.isEmpty()) {
                com.tencent.mm.plugin.game.model.b3 b3Var = new com.tencent.mm.plugin.game.model.b3(com.tencent.mm.sdk.platformtools.k2.d(), str, com.tencent.mm.plugin.game.model.f.e(this));
                rg0.j1.d().g(b3Var);
                linkedList2.add(b3Var);
                return;
            }
            rg0.j1.i();
            rg0.j1.n().f345592b.d((com.tencent.mm.modelbase.n1) linkedList2.pop());
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.ui.tools.j7
    public void T2() {
        hideVKB();
        onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bhm;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        if (x8.K0(str)) {
            return true;
        }
        LinkedList linkedList = new LinkedList();
        for (String str2 : f132535y.split(str.replace('*', ' '))) {
            linkedList.add(str2);
        }
        K6(linkedList, 0, true);
        L6(1);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new e6(this));
        k7 k7Var = new k7();
        this.f132536e = k7Var;
        k7Var.c(true);
        this.f132536e.f197216i = this;
        this.f132537f = (ViewGroup) findViewById(R.id.p7i);
        this.f132539h = (ProgressBar) findViewById(R.id.mf_);
        this.f132538g = (TextView) findViewById(R.id.kch);
        this.f132540i = (ListView) findViewById(R.id.mfc);
        z5 z5Var = new z5(this, null);
        this.f132543o = z5Var;
        this.f132540i.setAdapter((ListAdapter) z5Var);
        this.f132540i.setOnItemClickListener(this.f132551w);
        this.f132540i.setOnTouchListener(new f6(this));
        this.f132540i.setOnScrollListener(new g6(this));
        View viewInflate = getLayoutInflater().inflate(R.layout.bgs, (ViewGroup) this.f132540i, false);
        this.f132542n = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameSearchUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/game/ui/GameSearchUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f132540i.addFooterView(this.f132542n);
        this.f132541m = (ListView) findViewById(R.id.mfa);
        d6 d6Var = new d6(this);
        this.f132544p = d6Var;
        this.f132541m.setAdapter((ListAdapter) d6Var);
        this.f132541m.setOnItemClickListener(this.f132552x);
        this.f132541m.setOnTouchListener(new h6(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameSearchUI", "account not ready", null);
            finish();
            return;
        }
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        rg0.j1.d().a(v61.e.CTRL_INDEX, this);
        rg0.j1.d().a(1329, this);
        this.f132550v = getIntent().getIntExtra("game_report_from_scene", 0);
        initView();
        com.tencent.mm.game.report.l.c(this, 14, 1401, 0, 2, this.f132550v, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameSearchUI", "[onCreate] time:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        this.f132536e.j(this, menu);
        this.f132536e.q("");
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameSearchUI", "onDestroy", null);
        super.onDestroy();
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        rg0.j1.d().s(v61.e.CTRL_INDEX, this);
        rg0.j1.d().s(1329, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.f132536e.m(this, menu);
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        int i18;
        char c16;
        if (n1Var.isCanceled()) {
            return;
        }
        LinkedList linkedList2 = this.f132548t;
        if (linkedList2.contains(n1Var)) {
            linkedList2.remove(n1Var);
        }
        View view = this.f132542n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameSearchUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i19 = 0;
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/ui/GameSearchUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int type = n1Var.getType();
        int i26 = 3;
        if (type != 1328) {
            if (type == 1329 && i16 == 0 && i17 == 0) {
                com.tencent.mm.plugin.game.model.b3 b3Var = (com.tencent.mm.plugin.game.model.b3) n1Var;
                ex2 ex2Var = (ex2) b3Var.f131804e.f66621b.f66604a;
                String str2 = ex2Var.f398570d;
                LinkedList linkedList3 = ex2Var.f398575i;
                d6 d6Var = this.f132544p;
                d6Var.getClass();
                if (!x8.L0(linkedList3)) {
                    String str3 = b3Var.f131805f;
                    d6Var.f132926e = str3;
                    LinkedList linkedList4 = d6Var.f132927f;
                    linkedList4.clear();
                    if (x8.K0(str3)) {
                        b6 b6Var = new b6();
                        b6Var.f132624a = 1;
                        if (x8.K0(str2)) {
                            b6Var.f132625b = d6Var.f132925d.getString(R.string.fp_);
                        } else {
                            b6Var.f132625b = str2;
                        }
                        linkedList4.add(b6Var);
                    }
                    Iterator it = linkedList3.iterator();
                    while (it.hasNext()) {
                        fx2 fx2Var = (fx2) it.next();
                        b6 b6Var2 = new b6();
                        b6Var2.f132624a = x8.K0(str3) ? 2 : 3;
                        b6Var2.f132626c = fx2Var.f399466d;
                        b6Var2.f132625b = fx2Var.f399467e;
                        b6Var2.f132627d = fx2Var.f399468f;
                        b6Var2.f132628e = fx2Var.f399469g;
                        b6Var2.f132629f = fx2Var.f399470h;
                        linkedList4.add(b6Var2);
                    }
                    d6Var.notifyDataSetChanged();
                }
                L6(5);
                return;
            }
            return;
        }
        com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.plugin.game.model.a3) n1Var).f131771e;
        LinkedList linkedList5 = ((gx2) oVar.f66620a.f66594a).f400351d;
        if (i16 == 0 && i17 == 0) {
            hx2 hx2Var = (hx2) oVar.f66621b.f66604a;
            LinkedList linkedList6 = hx2Var != null ? hx2Var.f401120d : null;
            if (!x8.L0(linkedList6)) {
                String str4 = this.f132545q;
                z5 z5Var = this.f132543o;
                if (z5Var.f133454p != 0) {
                    Iterator it5 = linkedList6.iterator();
                    while (it5.hasNext()) {
                        ix2 ix2Var = (ix2) it5.next();
                        if (ix2Var.f401950e == 3) {
                            LinkedList linkedList7 = ix2Var.f401952g;
                            if (!x8.L0(linkedList7)) {
                                z5Var.f133454p = ix2Var.f401956n;
                                z5Var.f133455q = ix2Var.f401957o;
                                Iterator it6 = linkedList7.iterator();
                                while (it6.hasNext()) {
                                    w5 w5VarA = w5.a((kx2) it6.next());
                                    x5 x5Var = w5VarA.f133381m;
                                    x5Var.f133407b = w5VarA.f133369a;
                                    x5Var.f133409d = w5VarA.f133377i;
                                    x5Var.f133410e = w5VarA.f133378j;
                                    x5Var.f133412g = "2";
                                    int i27 = z5Var.f133450i;
                                    z5Var.f133450i = i27 + 1;
                                    x5Var.f133413h = i27 + 301;
                                    x5Var.f133411f = z5Var.f133445d ? 1403 : 1405;
                                    z5Var.f133452n.add(w5VarA);
                                }
                            }
                        }
                        z5Var.f133455q = false;
                    }
                } else {
                    if (z5Var.f133452n == null) {
                        z5Var.f133452n = new ArrayList();
                    }
                    z5Var.f133447f = 0;
                    z5Var.f133448g = 0;
                    z5Var.f133449h = 0;
                    z5Var.f133450i = 0;
                    z5Var.f133445d = false;
                    z5Var.f133446e = false;
                    z5Var.f133455q = false;
                    z5Var.f133454p = 0;
                    z5Var.f133452n.clear();
                    z5Var.f133456r = false;
                    Iterator it7 = linkedList6.iterator();
                    while (it7.hasNext()) {
                        ix2 ix2Var2 = (ix2) it7.next();
                        LinkedList linkedList8 = ix2Var2.f401951f;
                        int i28 = (linkedList8 == null || linkedList8.size() == 0) ? 1 : i19;
                        LinkedList linkedList9 = ix2Var2.f401952g;
                        int i29 = (linkedList9 == null || linkedList9.size() == 0) ? 1 : i19;
                        LinkedList linkedList10 = ix2Var2.f401955m;
                        if (((i28 == 0 || i29 == 0 || ((linkedList10 == null || linkedList10.size() == 0) ? 1 : i19) == 0) ? i19 : 1) == 0) {
                            ArrayList arrayList2 = z5Var.f133452n;
                            String str5 = ix2Var2.f401949d;
                            w5 w5Var = new w5();
                            w5Var.f133379k = i19;
                            w5Var.f133370b = str5;
                            w5Var.f133381m = new x5();
                            arrayList2.add(w5Var);
                            if (!z5Var.f133456r) {
                                ArrayList arrayList3 = z5Var.f133452n;
                                ((w5) arrayList3.get(arrayList3.size() - 1)).f133380l = true;
                                z5Var.f133456r = true;
                            }
                            if (ix2Var2.f401950e == 4 && linkedList10 != null) {
                                Iterator it8 = linkedList10.iterator();
                                while (it8.hasNext()) {
                                    jx2 jx2Var = (jx2) it8.next();
                                    w5 w5Var2 = new w5();
                                    w5Var2.f133379k = i26;
                                    cx2 cx2Var = jx2Var.f402738d;
                                    String str6 = cx2Var.f396849d;
                                    w5Var2.f133369a = str6;
                                    w5Var2.f133370b = cx2Var.f396850e;
                                    w5Var2.f133371c = cx2Var.f396851f;
                                    w5Var2.f133372d = cx2Var.f396852g;
                                    w5Var2.f133373e = cx2Var.f396853h;
                                    int i36 = cx2Var.f396855m;
                                    String str7 = cx2Var.f396856n;
                                    w5Var2.f133376h = jx2Var.f402739e;
                                    x5 x5Var2 = new x5(i36, 4, str6, str7);
                                    w5Var2.f133381m = x5Var2;
                                    x5Var2.f133412g = "3";
                                    int i37 = z5Var.f133449h;
                                    z5Var.f133449h = i37 + 1;
                                    x5Var2.f133413h = i37 + 601;
                                    z5Var.f133452n.add(w5Var2);
                                    i26 = 3;
                                }
                            }
                            int i38 = ix2Var2.f401950e;
                            if ((i38 == 1 || i38 == 2) && (linkedList = ix2Var2.f401951f) != null) {
                                Iterator it9 = linkedList.iterator();
                                while (it9.hasNext()) {
                                    cx2 cx2Var2 = (cx2) it9.next();
                                    w5 w5Var3 = new w5();
                                    w5Var3.f133379k = 1;
                                    String str8 = cx2Var2.f396849d;
                                    w5Var3.f133369a = str8;
                                    w5Var3.f133370b = cx2Var2.f396850e;
                                    w5Var3.f133371c = cx2Var2.f396851f;
                                    w5Var3.f133372d = cx2Var2.f396852g;
                                    w5Var3.f133373e = cx2Var2.f396853h;
                                    x5 x5Var3 = new x5(cx2Var2.f396855m, 1, str8, cx2Var2.f396856n);
                                    w5Var3.f133381m = x5Var3;
                                    int i39 = ix2Var2.f401950e;
                                    if (i39 == 1) {
                                        z5Var.f133445d = true;
                                        int i46 = z5Var.f133447f + 1;
                                        z5Var.f133447f = i46;
                                        x5Var3.f133413h = i46;
                                    } else if (i39 == 2) {
                                        z5Var.f133446e = true;
                                        int i47 = z5Var.f133448g + 1;
                                        z5Var.f133448g = i47;
                                        x5Var3.f133413h = i47;
                                    }
                                    x5Var3.f133412g = "1";
                                    z5Var.f133452n.add(w5Var3);
                                }
                                i18 = 3;
                            } else {
                                i18 = 3;
                                if (i38 == 3 && linkedList9 != null) {
                                    z5Var.f133454p = ix2Var2.f401956n;
                                    z5Var.f133455q = ix2Var2.f401957o;
                                    Iterator it10 = linkedList9.iterator();
                                    while (it10.hasNext()) {
                                        w5 w5VarA2 = w5.a((kx2) it10.next());
                                        x5 x5Var4 = w5VarA2.f133381m;
                                        x5Var4.f133407b = w5VarA2.f133369a;
                                        x5Var4.f133409d = w5VarA2.f133377i;
                                        x5Var4.f133410e = w5VarA2.f133378j;
                                        x5Var4.f133412g = "2";
                                        int i48 = z5Var.f133450i;
                                        z5Var.f133450i = i48 + 1;
                                        x5Var4.f133413h = i48 + 301;
                                        z5Var.f133452n.add(w5VarA2);
                                    }
                                }
                            }
                            if (x8.K0(ix2Var2.f401953h) || x8.K0(ix2Var2.f401954i) || ix2Var2.f401950e != 1) {
                                c16 = 5;
                            } else {
                                String str9 = ix2Var2.f401953h;
                                String str10 = ix2Var2.f401954i;
                                w5 w5Var4 = new w5();
                                c16 = 5;
                                w5Var4.f133379k = 5;
                                w5Var4.f133370b = str9;
                                x5 x5Var5 = new x5(2, str10);
                                w5Var4.f133381m = x5Var5;
                                x5Var5.f133407b = "wx62d9035fd4fd2059";
                                x5Var5.f133412g = "1";
                                x5Var5.f133413h = 300;
                                z5Var.f133452n.add(w5Var4);
                            }
                            i26 = i18;
                            i19 = 0;
                        } else if (ix2Var2.f401950e == 1) {
                            boolean zK0 = x8.K0(str4);
                            Context context = z5Var.f133451m;
                            String string = !zK0 ? context.getString(R.string.fp9, str4) : context.getString(R.string.fp8);
                            ArrayList arrayList4 = z5Var.f133452n;
                            w5 w5Var5 = new w5();
                            w5Var5.f133379k = 6;
                            w5Var5.f133370b = string;
                            w5Var5.f133381m = new x5();
                            arrayList4.add(w5Var5);
                            z5Var.f133456r = true;
                        }
                    }
                    Iterator it11 = z5Var.f133452n.iterator();
                    while (it11.hasNext()) {
                        w5 w5Var6 = (w5) it11.next();
                        if (z5Var.f133445d) {
                            w5Var6.f133381m.f133411f = 1403;
                        } else if (z5Var.f133446e) {
                            w5Var6.f133381m.f133411f = 1404;
                        } else {
                            w5Var6.f133381m.f133411f = 1405;
                        }
                    }
                    z5Var.notifyDataSetChanged();
                }
            }
        }
        L6(2);
    }
}
