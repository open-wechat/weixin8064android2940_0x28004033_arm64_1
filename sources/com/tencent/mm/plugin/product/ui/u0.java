package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes13.dex */
public class u0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f144554d;

    /* renamed from: e, reason: collision with root package name */
    public List f144555e;

    /* renamed from: f, reason: collision with root package name */
    public AdapterView.OnItemClickListener f144556f;

    public u0(Context context) {
        this.f144554d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f144555e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (nf3.v) this.f144555e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        t0 t0Var;
        nf3.v vVar = (nf3.v) this.f144555e.get(i16);
        if (view == null || view.getTag() == null) {
            t0Var = new t0(this);
            Context context = this.f144554d;
            View viewInflate = View.inflate(context, R.layout.cal, null);
            t0Var.f144549a = (TextView) viewInflate.findViewById(R.id.ja9);
            t0Var.f144550b = (MaxGridView) viewInflate.findViewById(R.id.ja8);
            t0Var.f144551c = new v0(context);
            viewInflate.setTag(t0Var);
            view = viewInflate;
        } else {
            t0Var = (t0) view.getTag();
        }
        t0Var.f144549a.setText(vVar.f310961a);
        t0Var.f144550b.setOnItemClickListener(this.f144556f);
        v0 v0Var = t0Var.f144551c;
        v0Var.f144558e = vVar.f310962b;
        v0Var.notifyDataSetChanged();
        t0Var.f144550b.setAdapter((ListAdapter) t0Var.f144551c);
        return view;
    }
}
