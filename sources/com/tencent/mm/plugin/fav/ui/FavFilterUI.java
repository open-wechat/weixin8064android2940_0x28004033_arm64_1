package com.tencent.mm.plugin.fav.ui;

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
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavSearchActionView;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.gk;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.xl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavFilterUI extends MMSecDataActivity implements w02.h, com.tencent.mm.plugin.fav.ui.gallery.h0 {
    public static final /* synthetic */ int G = 0;
    public com.tencent.mm.plugin.fav.ui.gallery.i0 B;
    public vz1.d2 D;
    public a12.j E;

    /* renamed from: e, reason: collision with root package name */
    public int f94784e;

    /* renamed from: g, reason: collision with root package name */
    public String f94786g;

    /* renamed from: h, reason: collision with root package name */
    public String f94787h;

    /* renamed from: i, reason: collision with root package name */
    public Set f94788i;

    /* renamed from: m, reason: collision with root package name */
    public vz1.p3 f94789m;

    /* renamed from: n, reason: collision with root package name */
    public View f94790n;

    /* renamed from: o, reason: collision with root package name */
    public fa f94791o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.fav.ui.adapter.c f94792p;

    /* renamed from: q, reason: collision with root package name */
    public ListView f94793q;

    /* renamed from: r, reason: collision with root package name */
    public Animation f94794r;

    /* renamed from: s, reason: collision with root package name */
    public Animation f94795s;

    /* renamed from: y, reason: collision with root package name */
    public z02.a f94801y;

    /* renamed from: z, reason: collision with root package name */
    public long f94802z;

    /* renamed from: f, reason: collision with root package name */
    public int f94785f = -1;

    /* renamed from: t, reason: collision with root package name */
    public final List f94796t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final List f94797u = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final List f94798v = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final Set f94799w = new HashSet();

    /* renamed from: x, reason: collision with root package name */
    public List f94800x = new ArrayList();
    public final String A = "";
    public final int[] C = new int[2];
    public final AdapterView.OnItemLongClickListener F = new w1(this);

    public static void L6(FavFilterUI favFilterUI) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(favFilterUI.getContext());
        r1Var.g(favFilterUI.getContext().getString(R.string.c_k));
        r1Var.n(favFilterUI.getContext().getString(R.string.c_g));
        r1Var.l(new k2(favFilterUI));
        r1Var.o();
    }

    public static void M6(FavFilterUI favFilterUI, View view, int i16, vz1.d2 d2Var) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(favFilterUI.getContext());
        r1Var.g(favFilterUI.getContext().getString(R.string.c_j));
        r1Var.j(favFilterUI.getContext().getString(R.string.c_c));
        r1Var.n(favFilterUI.getContext().getString(R.string.caz));
        r1Var.c(new l2(favFilterUI), new m2(favFilterUI, view, i16, d2Var));
        r1Var.o();
    }

    @Override // w02.h
    public void H4(long j16, boolean z16) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94792p;
        if (cVar.f94919q) {
            this.E.b(cVar.k() > 0);
        }
    }

    public final void N6() {
        this.f94792p.f(false, null);
        this.f94793q.setOnItemLongClickListener(this.F);
        this.E.c();
        if (R6()) {
            this.B.h();
        }
    }

    public final boolean O6() {
        if (this.f94792p.f94919q) {
            N6();
            return true;
        }
        if (!R6() || !this.B.a()) {
            return false;
        }
        this.B.h();
        return true;
    }

    public final void P6(int i16, int i17, int i18, int i19, int i26, boolean z16) {
        int i27 = this.f94784e;
        int i28 = i27 != 0 ? i27 != 1 ? i27 != 2 ? 0 : 3 : 2 : 1;
        z02.a aVar = this.f94801y;
        String str = aVar.f440937g;
        int i29 = aVar.f440938h;
        if (!z16) {
            i29 = (int) (aVar.f440942l - aVar.f440941k);
        }
        aVar.f440931a = i16;
        aVar.f440933c = i28;
        aVar.f440932b = i19;
        aVar.f440936f = i18;
        aVar.f440934d = ((int) (System.currentTimeMillis() - this.f94802z)) / 1000;
        z02.a aVar2 = this.f94801y;
        aVar2.f440935e = this.A;
        aVar2.f440937g = str;
        aVar2.f440938h = i29;
        aVar2.f440939i = String.format("%d", Integer.valueOf(i17));
        z02.a aVar3 = this.f94801y;
        aVar3.f440940j = i26;
        aVar3.b();
    }

    public final void Q6(int i16, int i17, boolean z16) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94792p;
        int iC = 0;
        int i18 = cVar != null ? cVar.D : 0;
        List list = this.f94796t;
        if (list != null && ((LinkedList) list).size() > 0) {
            iC = z02.a.c(((Integer) ((LinkedList) list).get(0)).intValue());
        }
        P6(i16, i17, iC, i18, this.f94792p.getCount() - 1, z16);
    }

    public final boolean R6() {
        return this.f94785f == 21;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44851ab2;
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void i3(int i16, int i17) {
        P6(3, i16, 1, 2, i17, true);
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void l(int i16) {
        P6(2, 0, 1, 2, this.f94801y.f440940j, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        int iP;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFilterUI", "onActivityResult reqCode: %d, retCod: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            if (i16 == 4105) {
                com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94792p;
                if (cVar == null) {
                    return;
                }
                ob.f(this, "", cVar.j(false), false);
                return;
            }
            if (i16 == 4106 && this.D != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D);
                ob.f(this, "", arrayList, false);
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("custom_send_text");
        String stringExtra2 = intent.getStringExtra("Select_Conv_User");
        if (i16 != 1) {
            if (i16 == 4103) {
                long longExtra = intent.getLongExtra("key_fav_result_local_id", -1L);
                String stringExtra3 = intent.getStringExtra("key_fav_result_fake_local_id");
                if (-1 == longExtra || -1 == (iP = this.f94792p.p(longExtra, stringExtra3))) {
                    return;
                }
                this.f94793q.setSelection(iP);
                return;
            }
            if (i16 == 4105) {
                ob.b(getContext(), this.f94792p.j(false), stringExtra, stringExtra2, "MicroMsg.FavFilterUI");
            } else if (i16 == 4106) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.D);
                ob.b(getContext(), arrayList2, stringExtra, stringExtra2, "MicroMsg.FavFilterUI");
            }
        } else {
            if (i17 != -1) {
                return;
            }
            List list = this.B.f95392s;
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                return;
            }
            ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(","));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.fav.ui.gallery.j0 j0Var = (com.tencent.mm.plugin.fav.ui.gallery.j0) it.next();
                if (j0Var != null) {
                    if (new vz1.l2().a(j0Var.f95395a)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFilterUI", "[FavFilterUI] notDownload cause by FavSendFilter", null);
                        tw4.e1.S(getContext(), getString(R.string.f45678e));
                        return;
                    }
                    boolean zD = j0Var.d();
                    zk0 zk0Var = j0Var.f95396b;
                    if (zD || j0Var.c()) {
                        v1 v1Var = new v1(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null));
                        Iterator it5 = arrayListP1.iterator();
                        while (it5.hasNext()) {
                            q5.k(this, (String) it5.next(), zk0Var, v1Var);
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
                                gVar.f285961i = "fav_filter_send_img";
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
        O6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        transitionInflateTransition.excludeTarget(getWindow().getDecorView().findViewById(R.id.f39176ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        this.f94785f = getIntent().getIntExtra("key_preset_search_type", -1);
        setMMTitle(FavSearchActionView.a(getContext(), this.f94785f));
        setBackBtn(new x1(this));
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        this.f94784e = getIntent().getIntExtra("key_search_type", 0);
        this.f94790n = findViewById(R.id.f43025me2);
        if (1 == this.f94784e) {
            this.f94786g = getIntent().getStringExtra("key_to_user");
            this.f94787h = getIntent().getStringExtra("key_fav_item_id");
        }
        this.f94794r = AnimationUtils.loadAnimation(getContext(), R.anim.f34682ct);
        this.f94795s = AnimationUtils.loadAnimation(getContext(), R.anim.f34683cu);
        this.f94793q = (ListView) findViewById(R.id.mff);
        this.f94791o = new fa(getContext(), 16);
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = new com.tencent.mm.plugin.fav.ui.adapter.c(getContext(), this.f94791o, false);
        this.f94792p = cVar;
        cVar.f94927y = this;
        cVar.C = 2;
        cVar.F = this.f94793q;
        if (1 == this.f94784e) {
            this.f94788i = new HashSet();
            this.f94789m = new vz1.l2();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f94787h)) {
                for (String str : this.f94787h.split(",")) {
                    int iO = com.tencent.mm.sdk.platformtools.x8.O(str, Integer.MAX_VALUE);
                    if (Integer.MAX_VALUE != iO) {
                        ((HashSet) this.f94788i).add(Integer.valueOf(iO));
                    }
                }
            }
            com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = this.f94792p;
            cVar2.f94910f = this.f94788i;
            cVar2.f94911g = this.f94789m;
        }
        this.f94793q.setAdapter((ListAdapter) this.f94792p);
        this.f94793q.setOnItemClickListener(new d2(this));
        this.f94793q.setOnItemLongClickListener(this.F);
        this.f94793q.setOnTouchListener(new e2(this));
        a12.j jVar = new a12.j();
        this.E = jVar;
        jVar.a(findViewById(R.id.du7));
        this.E.f468i = new j2(this);
        com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var = new com.tencent.mm.plugin.fav.ui.gallery.i0(this, findViewById(R.id.dvb), this.f94791o);
        this.B = i0Var;
        i0Var.f95388o = this;
        rg0.j1.e().k(new y1(this), 1000L);
        this.f94801y = new z02.a();
        this.f94802z = System.currentTimeMillis();
        this.f94801y.f440937g = z02.a.a();
        this.f94801y.f440941k = this.f94802z;
        List list = this.f94796t;
        LinkedList linkedList = (LinkedList) list;
        linkedList.clear();
        linkedList.add(Integer.valueOf(this.f94785f));
        if (R6()) {
            this.f94793q.setVisibility(8);
            this.B.g(0);
            this.f94801y.f440937g = z02.a.a();
            com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var2 = this.B;
            if (i0Var2.f95374a != null) {
                i0Var2.f95389p = System.currentTimeMillis();
                ((com.tencent.mm.plugin.fav.ui.gallery.r1) i0Var2.f95374a).d(true, i0Var2.f95383j);
            }
        } else if (this.f94785f > 0) {
            this.f94792p.d(list, this.f94797u, this.f94798v);
            this.f94792p.notifyDataSetChanged();
            if (8 != this.B.f95386m.getVisibility()) {
                this.B.g(8);
            }
            if (this.f94792p.isEmpty()) {
                if (this.f94790n.getVisibility() != 0) {
                    View view = this.f94790n;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavFilterUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavFilterUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f94790n.startAnimation(this.f94794r);
                }
                if (8 != this.f94793q.getVisibility()) {
                    this.f94793q.setVisibility(8);
                    this.f94793q.startAnimation(this.f94795s);
                }
            } else {
                if (8 != this.f94790n.getVisibility()) {
                    View view2 = this.f94790n;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavFilterUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavFilterUI", "refreshResultView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f94790n.startAnimation(this.f94795s);
                }
                if (this.f94793q.getVisibility() != 0) {
                    this.f94793q.setVisibility(0);
                    this.f94793q.startAnimation(this.f94794r);
                }
            }
            this.f94801y.f440942l = System.currentTimeMillis();
            Q6(9, 0, false);
            hideVKB();
            this.B.g(8);
            this.f94793q.setVisibility(0);
        }
        ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).Ca(this, new qo3.e(xl0.class, 17, true));
        this.f94801y.e((xl0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 17, xl0.class));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem menuItemAdd = menu.add(0, 10, 0, R.string.jzr);
        menuItemAdd.setIcon(gk.e(getContext(), R.raw.actionbar_icon_dark_search, getContext().getResources().getColor(R.color.FG_0)));
        menuItemAdd.setShowAsAction(2);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws UnsupportedEncodingException {
        int i16 = this.f94801y.f440931a;
        if (!((i16 == 1 || i16 == 9) ? false : true)) {
            Q6(1, 0, false);
        }
        this.B.c();
        super.onDestroy();
        this.f94791o.f();
        this.f94791o = null;
        ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).sb().g(this.f94799w);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (4 == i16 && this.f94792p.f94919q) {
            N6();
            return true;
        }
        if (4 != i16 || !R6() || !this.B.a()) {
            return super.onKeyUp(i16, keyEvent);
        }
        this.B.h();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 10) {
            return super.onOptionsItemSelected(menuItem);
        }
        Intent intent = new Intent();
        intent.putExtra("key_enter_fav_search_from", 0);
        intent.putExtra("key_preset_search_type", this.f94785f);
        intent.putExtra("key_search_type", this.f94784e);
        try {
            intent.putExtra("ReportKey.CommonReportObjKey", ((xl0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this, 17, xl0.class)).toByteArray());
        } catch (IOException unused) {
        }
        ob.e(getContext(), this.f94792p.f94919q, intent);
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        vz1.j2.c(getClass().getSimpleName(), "");
        if (R6()) {
            this.B.d();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f94792p.c();
        this.f94792p.notifyDataSetChanged();
        vz1.j2.a(getClass().getSimpleName());
        if (R6()) {
            this.B.e();
        }
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void p4(int i16, int i17) {
        P6(6, 0, 1, 2, this.f94801y.f440940j, true);
    }

    @Override // com.tencent.mm.plugin.fav.ui.gallery.h0
    public void y5(int i16, int i17) {
        z02.a aVar = this.f94801y;
        aVar.f440938h = i16;
        aVar.f440940j = i17;
        P6(9, 0, 1, 2, i17, true);
    }
}
