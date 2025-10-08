package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavCapacityPanel;
import com.tencent.mm.plugin.fav.ui.widget.FavSearchActionView;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import wq4.vl0;
import wq4.xl0;
import wq4.zk0;

@tw4.a(3)
/* loaded from: classes13.dex */
public class FavSearchUI extends MMSecDataActivity implements w02.h, com.tencent.mm.plugin.fav.ui.gallery.h0 {
    public static final /* synthetic */ int P = 0;
    public View B;
    public ImageButton C;
    public MenuItem D;
    public com.tencent.mm.sdk.platformtools.q3 E;
    public z02.a G;
    public long H;

    /* renamed from: J */
    public com.tencent.mm.plugin.fav.ui.gallery.i0 f94847J;
    public vz1.d2 L;
    public a12.j M;
    public final AdapterView.OnItemLongClickListener N;

    /* renamed from: e */
    public int f94848e;

    /* renamed from: g */
    public String f94850g;

    /* renamed from: h */
    public String f94851h;

    /* renamed from: i */
    public Set f94852i;

    /* renamed from: m */
    public vz1.p3 f94853m;

    /* renamed from: n */
    public fa f94854n;

    /* renamed from: o */
    public com.tencent.mm.plugin.fav.ui.adapter.c f94855o;

    /* renamed from: p */
    public com.tencent.mm.plugin.fav.ui.adapter.f f94856p;

    /* renamed from: q */
    public FavSearchActionView f94857q;

    /* renamed from: r */
    public ListView f94858r;

    /* renamed from: s */
    public ListView f94859s;

    /* renamed from: t */
    public View f94860t;

    /* renamed from: u */
    public FavCapacityPanel f94861u;

    /* renamed from: v */
    public Animation f94862v;

    /* renamed from: w */
    public Animation f94863w;

    /* renamed from: x */
    public List f94864x;

    /* renamed from: y */
    public List f94865y;

    /* renamed from: z */
    public List f94866z;

    /* renamed from: f */
    public int f94849f = -1;
    public final Set A = new HashSet();
    public List F = new ArrayList();
    public String I = "";
    public final int[] K = new int[2];

    public FavSearchUI() {
        new vl0();
        this.N = new v4(this);
    }

    public static void L6(FavSearchUI favSearchUI, boolean z16) {
        if (8 != favSearchUI.f94859s.getVisibility()) {
            favSearchUI.f94859s.setVisibility(8);
            favSearchUI.f94859s.startAnimation(favSearchUI.f94863w);
        }
        if (8 != favSearchUI.f94858r.getVisibility()) {
            favSearchUI.f94858r.setVisibility(8);
            favSearchUI.f94858r.startAnimation(favSearchUI.f94863w);
        }
        if (favSearchUI.f94847J.f95386m.getVisibility() != 0) {
            favSearchUI.f94847J.g(0);
            favSearchUI.f94847J.f95386m.startAnimation(favSearchUI.f94862v);
        }
        if (z16) {
            favSearchUI.hideVKB();
        }
    }

    public static void M6(FavSearchUI favSearchUI, List list, List list2) {
        favSearchUI.getClass();
        if ((list == null || list.isEmpty()) && (list2 == null || list2.isEmpty())) {
            favSearchUI.C.setVisibility(8);
        } else {
            favSearchUI.C.setVisibility(0);
        }
    }

    public static void N6(FavSearchUI favSearchUI, boolean z16) {
        List list;
        List list2;
        List list3;
        favSearchUI.f94855o.notifyDataSetChanged();
        if (8 != favSearchUI.f94847J.f95386m.getVisibility()) {
            favSearchUI.f94847J.g(8);
        }
        if (8 != favSearchUI.f94859s.getVisibility()) {
            favSearchUI.f94859s.setVisibility(8);
            favSearchUI.f94859s.startAnimation(favSearchUI.f94863w);
        }
        if (favSearchUI.f94855o.isEmpty()) {
            if (favSearchUI.f94860t.getVisibility() != 0) {
                View view = favSearchUI.f94860t;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavSearchUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavSearchUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                favSearchUI.f94860t.startAnimation(favSearchUI.f94862v);
            }
            if (8 != favSearchUI.f94858r.getVisibility()) {
                favSearchUI.f94858r.setVisibility(8);
                favSearchUI.f94858r.startAnimation(favSearchUI.f94863w);
            }
        } else {
            if (8 != favSearchUI.f94860t.getVisibility()) {
                View view2 = favSearchUI.f94860t;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavSearchUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavSearchUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                favSearchUI.f94860t.startAnimation(favSearchUI.f94863w);
            }
            if (favSearchUI.f94858r.getVisibility() != 0) {
                favSearchUI.f94858r.setVisibility(0);
                favSearchUI.f94858r.startAnimation(favSearchUI.f94862v);
            }
        }
        favSearchUI.G.f440942l = System.currentTimeMillis();
        if (favSearchUI.f94855o.isEmpty() && (((list = favSearchUI.f94865y) == null || list.isEmpty()) && (((list2 = favSearchUI.f94864x) == null || list2.isEmpty()) && (list3 = favSearchUI.f94866z) != null && list3.size() == 1))) {
            String str = (String) favSearchUI.f94866z.get(0);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavSearchUI", "need del tag %s", str);
            ((HashSet) favSearchUI.A).add(str);
        }
        if (z16) {
            favSearchUI.hideVKB();
        }
    }

    public static void O6(FavSearchUI favSearchUI, View view, int i16, vz1.d2 d2Var) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(favSearchUI.getContext());
        r1Var.g(favSearchUI.getContext().getString(R.string.c_j));
        r1Var.j(favSearchUI.getContext().getString(R.string.c_c));
        r1Var.n(favSearchUI.getContext().getString(R.string.caz));
        r1Var.c(new n4(favSearchUI), new o4(favSearchUI, view, i16, d2Var));
        r1Var.o();
    }

    public static void P6(FavSearchUI favSearchUI) {
        favSearchUI.f94856p.notifyDataSetChanged();
        if (8 != favSearchUI.f94847J.f95386m.getVisibility()) {
            favSearchUI.f94847J.g(8);
        }
        if (favSearchUI.f94859s.getVisibility() != 0) {
            favSearchUI.f94859s.setVisibility(0);
            favSearchUI.f94859s.startAnimation(favSearchUI.f94862v);
        }
        if (8 != favSearchUI.f94858r.getVisibility()) {
            favSearchUI.f94858r.setVisibility(8);
            favSearchUI.f94858r.startAnimation(favSearchUI.f94863w);
        }
        if (8 != favSearchUI.f94860t.getVisibility()) {
            View view = favSearchUI.f94860t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavSearchUI", "refreshTagView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavSearchUI", "refreshTagView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            favSearchUI.f94860t.startAnimation(favSearchUI.f94863w);
        }
    }

    public static void V6(Activity activity) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(activity);
        r1Var.g(activity.getString(R.string.c_k));
        r1Var.n(activity.getString(R.string.c_g));
        r1Var.l(new m4());
        r1Var.o();
    }

    @Override // w02.h
    public void H4(long j16, boolean z16) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94855o;
        if (cVar.f94919q) {
            this.M.b(cVar.k() > 0);
        }
    }

    public final void Q6() {
        this.f94855o.f(false, null);
        this.f94858r.setOnItemLongClickListener(this.N);
        this.M.c();
        if (U6()) {
            this.f94847J.h();
        }
    }

    public final boolean R6() {
        if (this.f94855o.f94919q) {
            Q6();
            return true;
        }
        if (!U6() || !this.f94847J.a()) {
            return false;
        }
        this.f94847J.h();
        return true;
    }

    public final void S6(int i16, int i17) {
        z02.a aVar = this.G;
        aVar.f440931a = i16;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94855o;
        if (cVar != null) {
            aVar.f440932b = cVar.D;
        }
        int i18 = this.f94848e;
        if (i18 == 0) {
            aVar.f440933c = 1;
        } else if (i18 == 1) {
            aVar.f440933c = 2;
        } else if (i18 != 2) {
            aVar.f440933c = 0;
        } else {
            aVar.f440933c = 3;
        }
        aVar.f440934d = ((int) (System.currentTimeMillis() - this.H)) / 1000;
        this.G.f440935e = this.I;
        List list = this.f94864x;
        if (list != null) {
            if (list.size() > 0) {
                int iIntValue = ((Integer) this.f94864x.get(0)).intValue();
                this.G.f440936f = z02.a.c(iIntValue);
            } else {
                this.G.f440936f = 0;
            }
        }
        z02.a aVar2 = this.G;
        aVar2.f440938h = (int) (aVar2.f440942l - aVar2.f440941k);
        aVar2.f440939i = String.format("%d", Integer.valueOf(i17));
        this.G.f440940j = this.f94855o.getCount() - 1;
        this.G.b();
    }

    public final void T6(int i16, int i17, int i18, int i19, int i26, boolean z16) {
        int i27 = this.f94848e;
        int i28 = i27 != 0 ? i27 != 1 ? i27 != 2 ? 0 : 3 : 2 : 1;
        String str = this.I;
        z02.a aVar = this.G;
        String str2 = aVar.f440937g;
        int i29 = aVar.f440938h;
        if (!z16) {
            i29 = (int) (aVar.f440942l - aVar.f440941k);
        }
        aVar.f440931a = i16;
        aVar.f440933c = i28;
        aVar.f440932b = i19;
        aVar.f440936f = i18;
        aVar.f440934d = ((int) (System.currentTimeMillis() - this.H)) / 1000;
        z02.a aVar2 = this.G;
        aVar2.f440935e = str;
        aVar2.f440937g = str2;
        aVar2.f440938h = i29;
        aVar2.f440939i = String.format("%d", Integer.valueOf(i17));
        z02.a aVar3 = this.G;
        aVar3.f440940j = i26;
        aVar3.b();
    }

    public final boolean U6() {
        return this.f94849f == 21;
    }

    public final void W6() {
        if (this.f94857q != null) {
            return;
        }
        FavSearchActionView favSearchActionView = (FavSearchActionView) View.inflate(getContext(), R.layout.abv, null);
        this.f94857q = favSearchActionView;
        View viewFindViewById = favSearchActionView.findViewById(R.id.b5i);
        this.B = viewFindViewById;
        viewFindViewById.setOnClickListener(new a5(this));
        ImageButton imageButton = (ImageButton) this.f94857q.findViewById(R.id.mdl);
        this.C = imageButton;
        imageButton.setVisibility(8);
        this.f94857q.setOnSearchChangedListener(new c5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.abw;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void i3(int i16, int i17) {
        T6(3, i16, 1, 2, i17, true);
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void l(int i16) {
        T6(2, 0, 1, 2, this.G.f440940j, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchUI", "onActivityResult reqCode: %d, retCod: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            if (i16 == 4105) {
                com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94855o;
                if (cVar == null) {
                    return;
                }
                ob.f(this, "", cVar.j(false), false);
                return;
            }
            if (i16 == 4106 && this.L != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.L);
                ob.f(this, "", arrayList, false);
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("custom_send_text");
        String stringExtra2 = intent.getStringExtra("Select_Conv_User");
        if (i16 != 1) {
            if (i16 == 4105) {
                ob.b(getContext(), this.f94855o.j(false), stringExtra, stringExtra2, "MicroMsg.FavSearchUI");
            } else if (i16 == 4106) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.L);
                ob.b(getContext(), arrayList2, stringExtra, stringExtra2, "MicroMsg.FavSearchUI");
            }
        } else {
            if (i17 != -1) {
                return;
            }
            List list = this.f94847J.f95392s;
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                return;
            }
            ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(","));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.fav.ui.gallery.j0 j0Var = (com.tencent.mm.plugin.fav.ui.gallery.j0) it.next();
                if (j0Var != null) {
                    if (new vz1.l2().a(j0Var.f95395a)) {
                        tw4.e1.S(getContext(), getString(R.string.e));
                        return;
                    }
                    boolean zD = j0Var.d();
                    zk0 zk0Var = j0Var.f95396b;
                    if (zD || j0Var.c()) {
                        u4 u4Var = new u4(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null));
                        Iterator it5 = arrayListP1.iterator();
                        while (it5.hasNext()) {
                            q5.k(this, (String) it5.next(), zk0Var, u4Var);
                        }
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(vz1.o1.x(zk0Var));
                        Iterator it6 = arrayListP1.iterator();
                        while (it6.hasNext()) {
                            String str = (String) it6.next();
                            Iterator it7 = arrayList3.iterator();
                            while (it7.hasNext()) {
                                String str2 = (String) it7.next();
                                d30.o0 o0Var = new d30.o0();
                                o0Var.f207679a = 3;
                                k30.g gVar = new k30.g(str2, 1, nt0.w1.s(), str, o0Var);
                                gVar.f285961i = "fav_search_send_img";
                                gVar.f285959g = 0;
                                ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
                            }
                        }
                    }
                }
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                Iterator it8 = arrayListP1.iterator();
                while (it8.hasNext()) {
                    String str3 = (String) it8.next();
                    ((b45.u5) p53.s1.a()).Fa(str3, stringExtra, nt0.b2.A(str3), 0);
                }
            }
        }
        R6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        transitionInflateTransition.excludeTarget(getWindow().getDecorView().findViewById(R.id.ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        this.E = new com.tencent.mm.sdk.platformtools.q3();
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        int intExtra = getIntent().getIntExtra("key_search_type", 0);
        this.f94848e = intExtra;
        if (1 == intExtra) {
            this.f94850g = getIntent().getStringExtra("key_to_user");
            this.f94851h = getIntent().getStringExtra("key_fav_item_id");
        }
        this.f94849f = getIntent().getIntExtra("key_preset_search_type", -1);
        this.f94859s = (ListView) findViewById(R.id.nx4);
        this.f94858r = (ListView) findViewById(R.id.mff);
        this.f94860t = findViewById(R.id.me2);
        this.f94862v = AnimationUtils.loadAnimation(getContext(), R.anim.ct);
        this.f94863w = AnimationUtils.loadAnimation(getContext(), R.anim.cu);
        W6();
        FavCapacityPanel favCapacityPanel = (FavCapacityPanel) View.inflate(getContext(), R.layout.aau, null);
        this.f94861u = favCapacityPanel;
        favCapacityPanel.f95861g = getIntent().getIntExtra("key_enter_fav_search_from", 0);
        this.f94856p = new d5(this, getContext());
        if (((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).sb().c() > 0) {
            this.f94859s.addHeaderView((TextView) View.inflate(getContext(), R.layout.abz, null));
        }
        this.f94859s.addFooterView(this.f94861u);
        this.f94859s.setAdapter((ListAdapter) this.f94856p);
        this.f94854n = new fa(getContext(), 16);
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = new com.tencent.mm.plugin.fav.ui.adapter.c(getContext(), this.f94854n, false);
        this.f94855o = cVar;
        cVar.f94927y = this;
        cVar.C = 2;
        cVar.F = this.f94858r;
        if (1 == this.f94848e) {
            this.f94852i = new HashSet();
            this.f94853m = new vz1.l2();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f94851h)) {
                for (String str : this.f94851h.split(",")) {
                    int iO = com.tencent.mm.sdk.platformtools.x8.O(str, Integer.MAX_VALUE);
                    if (Integer.MAX_VALUE != iO) {
                        ((HashSet) this.f94852i).add(Integer.valueOf(iO));
                    }
                }
            }
            com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = this.f94855o;
            cVar2.f94910f = this.f94852i;
            cVar2.f94911g = this.f94853m;
        }
        this.f94858r.setAdapter((ListAdapter) this.f94855o);
        this.f94858r.setOnItemClickListener(new i5(this));
        this.f94858r.setOnItemLongClickListener(this.N);
        this.f94858r.setOnTouchListener(new g4(this));
        a12.j jVar = new a12.j();
        this.M = jVar;
        jVar.a(findViewById(R.id.du7));
        this.M.f468i = new l4(this);
        com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var = new com.tencent.mm.plugin.fav.ui.gallery.i0(this, findViewById(R.id.dvb), this.f94854n);
        this.f94847J = i0Var;
        i0Var.f95388o = this;
        rg0.j1.e().k(new w4(this), 1000L);
        this.G = new z02.a();
        this.H = System.currentTimeMillis();
        this.G.f440937g = z02.a.a();
        this.G.f440941k = this.H;
        if (U6()) {
            this.f94857q.d(this.f94849f, false);
            this.f94858r.setVisibility(8);
            this.f94859s.setVisibility(8);
            this.f94847J.g(0);
            com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var2 = this.f94847J;
            if (i0Var2.f95374a != null) {
                i0Var2.f95389p = System.currentTimeMillis();
                ((com.tencent.mm.plugin.fav.ui.gallery.r1) i0Var2.f95374a).d(true, i0Var2.f95383j);
            }
            ArrayList arrayList = new ArrayList();
            this.f94864x = arrayList;
            arrayList.add(Integer.valueOf(this.f94849f));
        } else {
            int i16 = this.f94849f;
            if (i16 > 0) {
                this.f94857q.d(i16, true);
                this.f94847J.g(8);
                this.f94858r.setVisibility(0);
            }
        }
        ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).Ca(this, new qo3.e(xl0.class, 17, true));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        W6();
        MenuItem menuItemAdd = menu.add(0, R.id.jha, 0, R.string.tj);
        this.D = menuItemAdd;
        menuItemAdd.setActionView(this.f94857q);
        this.D.setShowAsAction(9);
        this.f94857q.post(new x4(this));
        this.D.setOnActionExpandListener(new g4.b0(new y4(this)));
        this.E.post(new z4(this));
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws UnsupportedEncodingException {
        int i16 = this.G.f440931a;
        if (!((i16 == 1 || i16 == 9) ? false : true)) {
            S6(1, 0);
        }
        this.f94847J.c();
        super.onDestroy();
        this.f94854n.f();
        this.f94854n = null;
        ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).sb().g(this.A);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (4 == i16 && this.f94855o.f94919q) {
            Q6();
            return true;
        }
        if (4 != i16 || !U6() || !this.f94847J.a()) {
            return super.onKeyUp(i16, keyEvent);
        }
        this.f94847J.h();
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        vz1.j2.c(getClass().getSimpleName(), "");
        if (U6()) {
            this.f94847J.d();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f94855o.c();
        this.f94855o.notifyDataSetChanged();
        FavCapacityPanel favCapacityPanel = this.f94861u;
        if (favCapacityPanel.f95859e != vz1.o1.H() / 1048576) {
            favCapacityPanel.f95859e = vz1.o1.H() / 1048576;
            TextView textView = favCapacityPanel.f95860f;
            Context context = textView.getContext();
            Object[] objArr = new Object[2];
            long j16 = favCapacityPanel.f95862h - favCapacityPanel.f95859e;
            if (j16 <= 0) {
                j16 = 0;
            }
            objArr[0] = Long.valueOf(j16);
            objArr[1] = Long.valueOf(favCapacityPanel.f95859e);
            textView.setText(context.getString(R.string.c9f, objArr));
        }
        vz1.j2.a(getClass().getSimpleName());
        if (U6()) {
            this.f94847J.e();
        }
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void p4(int i16, int i17) {
        T6(6, 0, 1, 2, this.G.f440940j, true);
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void y5(int i16, int i17) {
        z02.a aVar = this.G;
        aVar.f440938h = i16;
        aVar.f440940j = i17;
        T6(9, 0, 1, 2, i17, true);
    }
}
