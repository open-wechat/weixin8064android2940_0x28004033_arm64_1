package com.tencent.mm.plugin.product.ui;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import java.util.List;

/* loaded from: classes8.dex */
public class e0 extends BaseAdapter implements Filterable {

    /* renamed from: d, reason: collision with root package name */
    public final Context f144476d;

    /* renamed from: e, reason: collision with root package name */
    public final List f144477e;

    /* renamed from: f, reason: collision with root package name */
    public List f144478f = null;

    /* renamed from: g, reason: collision with root package name */
    public final Filter f144479g = new c0(this);

    public e0(Context context) {
        this.f144477e = null;
        this.f144476d = context;
        this.f144477e = mf3.e.aa().fa().f310918a;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f144478f;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return this.f144479g;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) this.f144478f.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        d0 d0Var;
        if (view == null) {
            d0Var = new d0(this);
            viewInflate = LayoutInflater.from(this.f144476d).inflate(R.layout.simple_list_item_1, (ViewGroup) null);
            d0Var.f144473a = (TextView) viewInflate.findViewById(R.id.text1);
            viewInflate.setTag(d0Var);
        } else {
            viewInflate = view;
            d0Var = (d0) view.getTag();
        }
        d0Var.f144473a.setText((String) this.f144478f.get(i16));
        return viewInflate;
    }
}
