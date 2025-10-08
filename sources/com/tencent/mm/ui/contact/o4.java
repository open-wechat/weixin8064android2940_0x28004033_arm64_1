package com.tencent.mm.ui.contact;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;

/* loaded from: classes7.dex */
public abstract class o4 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final k4 f194112d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f194113e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public boolean f194114f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f194115g;

    /* renamed from: h, reason: collision with root package name */
    public final int f194116h;

    public o4(k4 k4Var, boolean z16, int i16, boolean z17) {
        this.f194112d = k4Var;
        this.f194114f = z16;
        this.f194116h = i16;
        this.f194115g = z17;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return -1L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (getItem(i16) != null) {
            return getItem(i16).f193910a;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSelectContactAdapter", "getItemViewType: get data item fail, return unkown Type, totalCount=%d | position = %s", Integer.valueOf(getCount()), Integer.valueOf(i16));
        return -1;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        com.tencent.mm.ui.contact.item.d item = getItem(i16);
        k4 k4Var = this.f194112d;
        if (view == null) {
            view = item.b().a(k4Var.getActivity(), viewGroup, view);
        }
        com.tencent.mm.ui.contact.item.b bVar = (com.tencent.mm.ui.contact.item.b) view.getTag();
        nh5.a.d(null, bVar);
        if (!item.f193913d) {
            item.a(k4Var.getActivity(), bVar);
            item.f193913d = true;
        }
        item.f193914e = p();
        item.f193915f = k4Var.P5(item);
        item.b().c(k4Var.getActivity(), bVar, item, k4Var.m5(item), k4Var.t4(item));
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 10;
    }

    public void h() {
        SparseArray sparseArray = this.f194113e;
        if (sparseArray != null) {
            sparseArray.clear();
        }
    }

    public abstract com.tencent.mm.ui.contact.item.d j(int i16);

    public void k() {
        h();
    }

    @Override // android.widget.Adapter
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.ui.contact.item.d getItem(int i16) {
        SparseArray sparseArray = this.f194113e;
        if (sparseArray.indexOfKey(i16) >= 0) {
            return (com.tencent.mm.ui.contact.item.d) sparseArray.get(i16);
        }
        if (i16 < 0 || i16 >= getCount()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSelectContactAdapter", "getItem Occur error !!!!!!!!! position = %d", Integer.valueOf(i16));
            return null;
        }
        com.tencent.mm.ui.contact.item.d dVarJ = j(i16);
        if (dVarJ != null) {
            dVarJ.f193918i = o(dVarJ);
            sparseArray.put(i16, dVarJ);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSelectContactAdapter", "createDataItem Occur error !!!!!!!!! position = %d", Integer.valueOf(i16));
        }
        return dVarJ;
    }

    public int m() {
        return 0;
    }

    public boolean n(AdapterView adapterView, View view, int i16, long j16) {
        return false;
    }

    public boolean o(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    public boolean p() {
        return this.f194114f;
    }

    public void q(boolean z16) {
        this.f194114f = z16;
        notifyDataSetChanged();
    }
}
