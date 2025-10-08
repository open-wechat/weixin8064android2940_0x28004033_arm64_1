package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class m1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f170450d;

    /* renamed from: e, reason: collision with root package name */
    public final List f170451e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f170452f;

    public m1(Context context, List list) {
        this.f170450d = null;
        this.f170451e = new LinkedList();
        this.f170450d = LayoutInflater.from(context);
        this.f170451e = list;
        this.f170452f = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f170451e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f170451e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        l1 l1Var;
        if (view == null) {
            view = this.f170450d.inflate(R.layout.d5q, viewGroup, false);
            l1Var = new l1(this);
            l1Var.f170362a = (ImageView) view.findViewById(R.id.par);
            l1Var.f170363b = (TextView) view.findViewById(R.id.paq);
            l1Var.f170364c = (TextView) view.findViewById(R.id.pat);
            l1Var.f170365d = (TextView) view.findViewById(R.id.pas);
            view.setTag(l1Var);
        } else {
            l1Var = (l1) view.getTag();
        }
        me4.i1 i1Var = (me4.i1) getItem(i16);
        if (com.tencent.mm.sdk.platformtools.x8.K0(i1Var.f304543t)) {
            l1Var.f170363b.setVisibility(8);
        } else {
            l1Var.f170363b.setText(i1Var.f304543t);
            l1Var.f170363b.setVisibility(0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(i1Var.f304535i)) {
            l1Var.f170364c.setVisibility(8);
        } else {
            l1Var.f170364c.setText(i1Var.f304535i);
            l1Var.f170364c.setVisibility(0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(i1Var.f304537n)) {
            l1Var.f170365d.setVisibility(8);
        } else {
            l1Var.f170365d.setText(i1Var.f304537n);
            l1Var.f170365d.setVisibility(0);
        }
        String str = i1Var.f304544u;
        l1Var.f170362a.setImageBitmap(null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            wu0.f fVar = new wu0.f();
            fVar.f417286g = vj0.b.D();
            fVar.f417285f = uf4.b.a(str);
            fVar.f417281b = true;
            fVar.f417298s = true;
            vu0.a.b().h(str, l1Var.f170362a, fVar.a());
        }
        return view;
    }
}
