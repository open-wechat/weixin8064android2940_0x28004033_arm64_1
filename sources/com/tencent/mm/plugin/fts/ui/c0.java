package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import android.database.Cursor;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.tencent.mm.storage.p3;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class c0 extends BaseAdapter implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final t0 f129711d;

    /* renamed from: f */
    public final SparseArray f129713f;

    /* renamed from: g */
    public int f129714g;

    /* renamed from: h */
    public String f129715h;

    /* renamed from: m */
    public long f129717m;

    /* renamed from: o */
    public a0 f129719o;

    /* renamed from: p */
    public b0 f129720p;

    /* renamed from: e */
    public final HashMap f129712e = new HashMap();

    /* renamed from: i */
    public boolean f129716i = false;

    /* renamed from: n */
    public boolean f129718n = false;

    public c0(t0 t0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseAdapter", "Create FTSBaseAdapter", null);
        this.f129711d = t0Var;
        this.f129713f = new SparseArray();
    }

    public void c() {
        this.f129713f.clear();
    }

    public abstract js2.g d(int i16);

    public abstract void f();

    public void g() {
        r();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f129712e.keySet());
        Cursor cursorB = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().B(arrayList, 1, null, "hidden_conv_parent");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                p3 p3Var = new p3();
                p3Var.convertFrom(cursorB);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21170, 1, p3Var.l1(), Integer.valueOf(nt0.e2.b(p3Var.l1())));
            }
            cursorB.close();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f129714g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (getItem(i16) != null) {
            return getItem(i16).f283903a;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTSBaseAdapter", "getItemViewType: get data item fail, return unknown Type, count=%d | position = %s", Integer.valueOf(this.f129714g), Integer.valueOf(i16));
        return -1;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        js2.g item = getItem(i16);
        if (view == null) {
            view = item.i().c(h(), viewGroup, view);
        }
        js2.e eVar = (js2.e) view.getTag();
        if (!item.f283905c) {
            item.a(h(), eVar, new Object[0]);
            n(h(), item);
            item.f283905c = true;
        }
        item.i().b(h(), eVar, item, new Object[0]);
        b0 b0Var = this.f129720p;
        if (b0Var != null) {
            n0 n0Var = ((j0) b0Var).f129787a.f129582s1;
            n0Var.getClass();
            k2 k2Var = new k2();
            k2Var.f129797a = item instanceof rs2.b1 ? 256 : 16386;
            n0Var.a(k2Var, item);
            n0Var.c(k2Var);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 22;
    }

    public Context h() {
        return this.f129711d.getContext();
    }

    @Override // android.widget.Adapter
    /* renamed from: j */
    public js2.g getItem(int i16) {
        SparseArray sparseArray = this.f129713f;
        if (sparseArray.indexOfKey(i16) >= 0) {
            return (js2.g) sparseArray.get(i16);
        }
        js2.g gVarD = (i16 < 0 || i16 >= this.f129714g) ? null : d(i16);
        if (gVarD == null) {
            return (js2.g) sparseArray.get(0);
        }
        sparseArray.put(i16, gVarD);
        return gVarD;
    }

    public abstract boolean k(View view, js2.g gVar, boolean z16);

    public void l(int i16, boolean z16) {
        a0 a0Var = this.f129719o;
        if (a0Var != null) {
            a0Var.Q3(i16, z16);
        }
    }

    public void m() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(Context context, js2.g gVar) {
        boolean z16 = gVar instanceof rs2.u1;
        HashMap map = this.f129712e;
        if (z16) {
            map.put(((rs2.u1) gVar).f349035s, Boolean.TRUE);
            return;
        }
        if (gVar instanceof rs2.s1) {
            map.put(((rs2.s1) gVar).f349154s, Boolean.TRUE);
            return;
        }
        if (gVar instanceof rs2.p0) {
            map.put(((rs2.p0) gVar).f349121s, Boolean.TRUE);
            return;
        }
        if (!(gVar instanceof rs2.d0)) {
            if (gVar instanceof sj1.x) {
                map.put(((ek1.s) ((sj1.x) gVar)).f221874s, Boolean.TRUE);
                return;
            }
            return;
        }
        int i16 = ((rs2.d0) gVar).f349008u.field_featureId;
        if (i16 == 23) {
            map.put("qqmail", Boolean.TRUE);
            return;
        }
        if (i16 == 27) {
            map.put("masssendapp", Boolean.TRUE);
            return;
        }
        if (i16 == 28) {
            map.put("newsapp", Boolean.TRUE);
            return;
        }
        if (i16 == 39) {
            map.put("filehelper", Boolean.TRUE);
            return;
        }
        if (i16 == 43) {
            map.put("gh_43f2581f6fd6", Boolean.TRUE);
            return;
        }
        if (i16 == 71) {
            map.put("appbrand_notify_message", Boolean.TRUE);
            return;
        }
        if (i16 == 69) {
            map.put("appbrandcustomerservicemsg", Boolean.TRUE);
            return;
        }
        if (i16 == 50 || i16 == 63 || i16 == 67) {
            map.put("officialaccounts", Boolean.TRUE);
        } else if (i16 == 74) {
            map.put("opencustomerservicemsg", Boolean.TRUE);
        } else if (i16 == 78) {
            map.put("gh_25d9ac85a4bc", Boolean.TRUE);
        }
    }

    public void o() {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSBaseAdapter", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        t0 t0Var = this.f129711d;
        t0Var.hideVKB();
        js2.g item = getItem(i16 - t0Var.getListView().getHeaderViewsCount());
        if (item != null) {
            t0Var.O4(view, item, k(view, item, item.i().d(h(), view, item, new Object[0])));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSBaseAdapter", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSBaseAdapter", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSBaseAdapter", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSBaseAdapter", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSBaseAdapter", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }

    public void p(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseAdapter", "setCount %d", Integer.valueOf(i16));
        this.f129714g = i16;
    }

    public void q(String str, boolean z16, boolean z17) {
        r();
        this.f129718n = z17;
        this.f129717m = System.currentTimeMillis();
        this.f129715h = str;
        this.f129716i = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseAdapter", "[fts] adapter.startSearch query=%s isFromVoice=%b, onlySug=%b", str, Boolean.valueOf(z16), Boolean.valueOf(z17));
        f();
    }

    public void r() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseAdapter", "[fts] adapter.stopSearch query=%s", this.f129715h);
        this.f129714g = 0;
        this.f129715h = "";
        c();
        notifyDataSetChanged();
    }
}
