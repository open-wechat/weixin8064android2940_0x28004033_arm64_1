package com.tencent.mm.plugin.card.ui;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class a3 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f89551d;

    public a3(CardListSelectedUI cardListSelectedUI) {
        this.f89551d = cardListSelectedUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f89551d.f89505p.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (gm1.a) this.f89551d.f89505p.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        d3 d3Var;
        CardListSelectedUI cardListSelectedUI = this.f89551d;
        gm1.a aVar = (gm1.a) cardListSelectedUI.f89505p.get(i16);
        if (view == null) {
            view = View.inflate(cardListSelectedUI, R.layout.r2, null);
            d3Var = new d3(cardListSelectedUI);
            d3Var.f89599a = (ImageView) view.findViewById(R.id.iph);
            d3Var.f89600b = (TextView) view.findViewById(R.id.obc);
            d3Var.f89601c = (TextView) view.findViewById(R.id.nqr);
            d3Var.f89602d = (TextView) view.findViewById(R.id.a9l);
            d3Var.f89603e = (TextView) view.findViewById(R.id.bdd);
            d3Var.f89604f = view.findViewById(R.id.at5);
            d3Var.f89605g = (ImageView) view.findViewById(R.id.bbz);
            view.setTag(d3Var);
        } else {
            d3Var = (d3) view.getTag();
        }
        if (um1.a0.B(aVar.f254361b)) {
            d3Var.f89600b.setText(aVar.f254364e);
            if (TextUtils.isEmpty(aVar.f254363d)) {
                d3Var.f89601c.setVisibility(8);
            } else {
                d3Var.f89601c.setVisibility(0);
                d3Var.f89601c.setText(aVar.f254363d);
            }
            if (TextUtils.isEmpty(aVar.f254365f)) {
                d3Var.f89602d.setVisibility(8);
            } else {
                d3Var.f89602d.setVisibility(0);
                d3Var.f89602d.setText(aVar.f254365f);
            }
            d3Var.f89603e.setVisibility(x8.K0(aVar.f254375p) ? 8 : 0);
            d3Var.f89603e.setText(aVar.f254375p);
            um1.g0.b(d3Var.f89599a, aVar.f254362c, cardListSelectedUI.getBaseContext().getResources().getDimensionPixelSize(R.dimen.r6), R.drawable.cbt, true);
            Boolean bool = (Boolean) cardListSelectedUI.f89506q.get(Integer.valueOf(i16));
            if (bool == null || !bool.booleanValue()) {
                d3Var.f89605g.setImageResource(R.drawable.kn);
            } else {
                d3Var.f89605g.setImageResource(R.drawable.km);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "not support type", null);
        }
        return view;
    }
}
