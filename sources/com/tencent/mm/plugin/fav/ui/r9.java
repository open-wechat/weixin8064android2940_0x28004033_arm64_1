package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import wq4.zk0;

/* loaded from: classes13.dex */
public class r9 extends UIComponent implements w02.h {
    public boolean A;
    public View B;
    public final AdapterView.OnItemLongClickListener C;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f95716d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f95717e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f95718f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f95719g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f95720h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.fav.ui.gallery.i0 f95721i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.fav.ui.adapter.c f95722m;

    /* renamed from: n, reason: collision with root package name */
    public w2 f95723n;

    /* renamed from: o, reason: collision with root package name */
    public final fa f95724o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f95725p;

    /* renamed from: q, reason: collision with root package name */
    public vz1.d2 f95726q;

    /* renamed from: r, reason: collision with root package name */
    public a12.j f95727r;

    /* renamed from: s, reason: collision with root package name */
    public List f95728s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f95729t;

    /* renamed from: u, reason: collision with root package name */
    public String f95730u;

    /* renamed from: v, reason: collision with root package name */
    public String f95731v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f95732w;

    /* renamed from: x, reason: collision with root package name */
    public final vz1.p3 f95733x;

    /* renamed from: y, reason: collision with root package name */
    public final HashSet f95734y;

    /* renamed from: z, reason: collision with root package name */
    public ArrayList f95735z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f95716d = oh5.h.a(new e9(context));
        this.f95717e = oh5.h.a(new f9(context));
        this.f95718f = oh5.h.a(new g9(context));
        this.f95719g = oh5.h.a(new d9(context));
        this.f95720h = oh5.h.a(new c9(context));
        this.f95724o = new fa(context, 16);
        this.f95725p = new int[2];
        this.f95728s = new ArrayList();
        this.f95733x = new vz1.l2();
        this.f95734y = new HashSet();
        this.f95735z = new ArrayList();
        new ArrayList();
        new ArrayList();
        this.C = new i9(this);
    }

    public static final void B3(r9 r9Var, View view, int i16, vz1.d2 d2Var) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(r9Var.getContext());
        r1Var.g(r9Var.getContext().getString(R.string.c_j));
        r1Var.j(r9Var.getContext().getString(R.string.c_c));
        r1Var.n(r9Var.getContext().getString(R.string.caz));
        r1Var.c(k9.f95554a, new l9(r9Var, view, i16, d2Var));
        r1Var.o();
    }

    public final boolean C3() {
        w2 w2Var = this.f95723n;
        if (w2Var == null) {
            kotlin.jvm.internal.o.o("mFavFinderManager");
            throw null;
        }
        if (w2Var.b().f419177d) {
            w2 w2Var2 = this.f95723n;
            if (w2Var2 != null) {
                w2Var2.b().C3();
                return true;
            }
            kotlin.jvm.internal.o.o("mFavFinderManager");
            throw null;
        }
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        if (cVar.f94919q) {
            cVar.f(false, null);
            E3().setOnItemLongClickListener(this.C);
            a12.j jVar = this.f95727r;
            kotlin.jvm.internal.o.d(jVar);
            jVar.c();
            if (getActivity() instanceof FavBaseUI) {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.FavBaseUI");
                ((FavBaseUI) activity).R6();
            }
            return true;
        }
        com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var = this.f95721i;
        if (i0Var == null) {
            kotlin.jvm.internal.o.o("mFavGallery");
            throw null;
        }
        if (i0Var.f95386m.getVisibility() != 8) {
            com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var2 = this.f95721i;
            if (i0Var2 == null) {
                kotlin.jvm.internal.o.o("mFavGallery");
                throw null;
            }
            if (i0Var2.a()) {
                com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var3 = this.f95721i;
                if (i0Var3 != null) {
                    i0Var3.h();
                    return true;
                }
                kotlin.jvm.internal.o.o("mFavGallery");
                throw null;
            }
        }
        return false;
    }

    public final ListView D3() {
        Object value = ((oh5.n) this.f95716d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ListView) value;
    }

    public final ListView E3() {
        Object value = ((oh5.n) this.f95717e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ListView) value;
    }

    public final View F3() {
        Object value = ((oh5.n) this.f95718f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void G3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[refreshNormalResult]", null);
        D3().setVisibility(8);
        com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var = this.f95721i;
        if (i0Var == null) {
            kotlin.jvm.internal.o.o("mFavGallery");
            throw null;
        }
        i0Var.g(8);
        w2 w2Var = this.f95723n;
        if (w2Var == null) {
            kotlin.jvm.internal.o.o("mFavFinderManager");
            throw null;
        }
        w2Var.f95831d.setVisibility(8);
        w2Var.f95837m = false;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        if (cVar.isEmpty()) {
            View viewF3 = F3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshNormalResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshNormalResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            E3().setVisibility(8);
            return;
        }
        View viewF32 = F3();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewF32, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshNormalResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF32.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewF32, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshNormalResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        E3().setVisibility(0);
    }

    @Override // w02.h
    public void H4(long j16, boolean z16) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        if (cVar.f94919q) {
            a12.j jVar = this.f95727r;
            kotlin.jvm.internal.o.d(jVar);
            com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = this.f95722m;
            if (cVar2 == null) {
                kotlin.jvm.internal.o.o("mResultAdapter");
                throw null;
            }
            jVar.b(cVar2.k() > 0);
            if (getActivity() instanceof FavBaseUI) {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.FavBaseUI");
                FavBaseUI favBaseUI = (FavBaseUI) activity;
                com.tencent.mm.plugin.fav.ui.adapter.c cVar3 = this.f95722m;
                if (cVar3 != null) {
                    favBaseUI.P6(cVar3.k());
                } else {
                    kotlin.jvm.internal.o.o("mResultAdapter");
                    throw null;
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (this.f95729t) {
            w2 w2Var = this.f95723n;
            if (w2Var == null) {
                kotlin.jvm.internal.o.o("mFavFinderManager");
                throw null;
            }
            if (w2Var.f95837m) {
                return;
            }
            if (i17 != -1) {
                if (i16 == 4105) {
                    Activity context = getContext();
                    com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95722m;
                    if (cVar != null) {
                        ob.f(context, "", cVar.j(false), false);
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("mResultAdapter");
                        throw null;
                    }
                }
                if (i16 == 4106 && this.f95726q != null) {
                    ArrayList arrayList = new ArrayList();
                    vz1.d2 d2Var = this.f95726q;
                    kotlin.jvm.internal.o.d(d2Var);
                    arrayList.add(d2Var);
                    ob.f(getContext(), "", arrayList, false);
                    return;
                }
                return;
            }
            kotlin.jvm.internal.o.d(intent);
            String stringExtra = intent.getStringExtra("custom_send_text");
            String stringExtra2 = intent.getStringExtra("Select_Conv_User");
            if (i16 == 1) {
                if (i17 != -1) {
                    return;
                }
                com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var = this.f95721i;
                if (i0Var == null) {
                    kotlin.jvm.internal.o.o("mFavGallery");
                    throw null;
                }
                List list = i0Var.f95392s;
                kotlin.jvm.internal.o.f(list, "getTransList(...)");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    return;
                }
                kotlin.jvm.internal.o.d(stringExtra2);
                ArrayList<String> arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1((String[]) new wk5.t(",").e(stringExtra2, 0).toArray(new String[0]));
                kotlin.jvm.internal.o.f(arrayListP1, "stringsToList(...)");
                ArrayList arrayList2 = (ArrayList) list;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (new vz1.l2().b(((com.tencent.mm.plugin.fav.ui.gallery.j0) it.next()).f95396b)) {
                        tw4.e1.S(getContext(), getString(R.string.f45678e));
                        return;
                    }
                }
                Iterator it5 = arrayList2.iterator();
                boolean z16 = false;
                while (it5.hasNext()) {
                    com.tencent.mm.plugin.fav.ui.gallery.j0 j0Var = (com.tencent.mm.plugin.fav.ui.gallery.j0) it5.next();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "select %s for sending", stringExtra2);
                    boolean zD = j0Var.d();
                    zk0 zk0Var = j0Var.f95396b;
                    if (zD || j0Var.c()) {
                        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
                        kotlin.jvm.internal.o.f(r3VarP, "showProgressDlg(...)");
                        h9 h9Var = new h9(r3VarP);
                        Iterator it6 = arrayListP1.iterator();
                        while (it6.hasNext()) {
                            q5.k(getContext(), (String) it6.next(), zk0Var, h9Var);
                        }
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(vz1.o1.x(zk0Var));
                        for (String str : arrayListP1) {
                            Iterator it7 = arrayList3.iterator();
                            while (it7.hasNext()) {
                                String str2 = (String) it7.next();
                                d30.o0 o0Var = new d30.o0();
                                o0Var.f207679a = 3;
                                kotlin.jvm.internal.o.d(str2);
                                String strS = nt0.w1.s();
                                kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
                                k30.g gVar = new k30.g(str2, 0, strS, str, o0Var);
                                gVar.f285959g = 0;
                                gVar.f285961i = "fav_top_send_img";
                                ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
                            }
                        }
                    }
                    z16 = true;
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    for (String str3 : arrayListP1) {
                        ((b45.u5) p53.s1.a()).Fa(str3, stringExtra, nt0.b2.A(str3), 0);
                    }
                }
                if (z16) {
                    com.tencent.mm.ui.widget.snackbar.j.b(getContext().getString(R.string.c9u), null, getContext(), null, null);
                }
            } else if (i16 != 305) {
                switch (i16) {
                    case 4104:
                        if (intent.getBooleanExtra("key_fav_need_show_tips", false)) {
                            tw4.u7.i(getContext(), is4.a.r(getContext(), R.string.c_7), R.raw.toast_ok);
                            break;
                        }
                        break;
                    case 4105:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "select %s for sending", stringExtra2);
                        Activity context2 = getContext();
                        com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = this.f95722m;
                        if (cVar2 == null) {
                            kotlin.jvm.internal.o.o("mResultAdapter");
                            throw null;
                        }
                        ob.b(context2, cVar2.j(false), stringExtra, stringExtra2, "MicroMsg.FavSearchManager");
                        break;
                    case 4106:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "select %s for sending", stringExtra2);
                        ArrayList arrayList4 = new ArrayList();
                        vz1.d2 d2Var2 = this.f95726q;
                        kotlin.jvm.internal.o.d(d2Var2);
                        arrayList4.add(d2Var2);
                        ob.b(getContext(), arrayList4, stringExtra, stringExtra2, "MicroMsg.FavSearchManager");
                        break;
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "requestCode = EDIT_TAG_REQUEST_CODE, call update tag", null);
                com.tencent.mm.plugin.fav.ui.adapter.c cVar3 = this.f95722m;
                if (cVar3 == null) {
                    kotlin.jvm.internal.o.o("mResultAdapter");
                    throw null;
                }
                cVar3.c();
                com.tencent.mm.plugin.fav.ui.adapter.c cVar4 = this.f95722m;
                if (cVar4 == null) {
                    kotlin.jvm.internal.o.o("mResultAdapter");
                    throw null;
                }
                cVar4.notifyDataSetChanged();
            }
            C3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (C3()) {
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = new com.tencent.mm.plugin.fav.ui.adapter.c(getContext(), this.f95724o, false);
        this.f95722m = cVar;
        cVar.H = new a9(this);
        cVar.C = 2;
        cVar.f94927y = this;
        cVar.F = E3();
        ListView listViewE3 = E3();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = this.f95722m;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        listViewE3.setAdapter((ListAdapter) cVar2);
        E3().setOnItemLongClickListener(this.C);
        E3().setClickable(true);
        E3().setOnTouchListener(new b9(this));
        E3().setOnItemClickListener(new z8(this));
        a12.j jVar = new a12.j();
        this.f95727r = jVar;
        jVar.a(findViewById(R.id.dtg));
        a12.j jVar2 = this.f95727r;
        kotlin.jvm.internal.o.d(jVar2);
        jVar2.f468i = new v8(this);
        List listL = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().L();
        kotlin.jvm.internal.o.f(listL, "getFavLocalIdList(...)");
        this.f95728s = listL;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        Activity context = getContext();
        Object value = ((oh5.n) this.f95719g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        this.f95721i = new com.tencent.mm.plugin.fav.ui.gallery.i0(context, (View) value, this.f95724o);
        View viewFindViewById = findViewById(R.id.dxs);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        Activity context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f95723n = new w2((FrameLayout) viewFindViewById, (MMActivity) context2);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f95732w = false;
        this.f95730u = null;
        this.f95731v = null;
        com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var = this.f95721i;
        if (i0Var == null) {
            kotlin.jvm.internal.o.o("mFavGallery");
            throw null;
        }
        i0Var.c();
        this.f95724o.f();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95722m;
        if (cVar != null) {
            cVar.G.dead();
        } else {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95722m;
        if (cVar != null) {
            cVar.f94925w = true;
        } else {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar.f94925w = false;
        if (cVar.f94926x) {
            cVar.notifyDataSetChanged();
        }
    }
}
