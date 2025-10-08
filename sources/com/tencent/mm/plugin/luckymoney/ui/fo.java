package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.content.res.Resources;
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
public class fo extends BaseAdapter {

    /* renamed from: e, reason: collision with root package name */
    public String f138287e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f138288f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f138289g;

    /* renamed from: h, reason: collision with root package name */
    public final LayoutInflater f138290h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnClickListener f138291i;

    /* renamed from: d, reason: collision with root package name */
    public List f138286d = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f138292m = 1;

    /* renamed from: n, reason: collision with root package name */
    public Cdo f138293n = null;

    public fo(Context context) {
        this.f138289g = context;
        this.f138290h = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f138286d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (com.tencent.mm.plugin.luckymoney.model.u4) this.f138286d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        eo eoVar;
        Context context = this.f138289g;
        if (view == null) {
            view = this.f138290h.inflate(R.layout.bv7, viewGroup, false);
            eoVar = new eo(this);
            eoVar.f138242a = view.findViewById(R.id.m7g);
            eoVar.f138243b = (ImageView) view.findViewById(R.id.j6l);
            eoVar.f138244c = (TextView) view.findViewById(R.id.j6p);
            eoVar.f138245d = (TextView) view.findViewById(R.id.j6q);
            eoVar.f138246e = (TextView) view.findViewById(R.id.j6j);
            eoVar.f138247f = (TextView) view.findViewById(R.id.j6k);
            eoVar.f138248g = (TextView) view.findViewById(R.id.j6r);
            eoVar.f138249h = (ImageView) view.findViewById(R.id.j6m);
            eoVar.f138250i = (TextView) view.findViewById(R.id.j6n);
            if (this.f138293n != null) {
                int color = context.getResources().getColor(R.color.f36174x0);
                int color2 = context.getResources().getColor(R.color.f36175x1);
                int color3 = context.getResources().getColor(R.color.f36185xa);
                eoVar.f138242a.setBackgroundResource(R.color.a9e);
                eoVar.f138242a.setPadding(0, context.getResources().getDimensionPixelOffset(R.dimen.f36695hx), 0, context.getResources().getDimensionPixelOffset(R.dimen.f36695hx));
                eoVar.f138244c.setTextColor(color);
                eoVar.f138245d.setTextColor(color2);
                eoVar.f138246e.setTextColor(color);
                eoVar.f138247f.setTextColor(color);
                eoVar.f138248g.setTextColor(color3);
            }
            view.setTag(eoVar);
        } else {
            eoVar = (eo) view.getTag();
        }
        com.tencent.mm.plugin.luckymoney.model.u4 u4Var = (com.tencent.mm.plugin.luckymoney.model.u4) this.f138286d.get(i16);
        com.tencent.mm.plugin.luckymoney.model.z4.b(eoVar.f138243b, u4Var.f136926e, u4Var.f136932n);
        String str = u4Var.f136930i;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(this.f138287e) && this.f138288f) {
            eoVar.f138248g.setOnClickListener(this.f138291i);
            eoVar.f138248g.setVisibility(0);
            eoVar.f138247f.setVisibility(8);
            eoVar.f138245d.setVisibility(8);
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var.f136929h)) {
                eoVar.f138247f.setVisibility(8);
            } else {
                com.tencent.mm.plugin.luckymoney.model.z4.E(context, eoVar.f138247f, u4Var.f136929h);
                eoVar.f138247f.setVisibility(0);
            }
            eoVar.f138245d.setText(com.tencent.mm.plugin.luckymoney.model.z4.f(context, com.tencent.mm.sdk.platformtools.x8.U(u4Var.f136928g, 0L) * 1000));
            eoVar.f138245d.setVisibility(0);
            eoVar.f138248g.setVisibility(8);
        }
        com.tencent.mm.plugin.luckymoney.model.z4.E(context, eoVar.f138244c, u4Var.f136925d);
        eoVar.f138246e.setText(context.getString(R.string.gna, com.tencent.mm.wallet_core.ui.r1.o(u4Var.f136927f / 100.0d)));
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var.f136931m)) {
            eoVar.f138249h.setVisibility(8);
            eoVar.f138250i.setVisibility(8);
        } else {
            eoVar.f138250i.setText(u4Var.f136931m);
            if (this.f138292m == 2) {
                eoVar.f138249h.setImageResource(R.drawable.c_a);
            } else {
                eoVar.f138249h.setImageResource(R.drawable.c99);
            }
            eoVar.f138249h.setVisibility(0);
            eoVar.f138250i.setVisibility(0);
        }
        return view;
    }
}
