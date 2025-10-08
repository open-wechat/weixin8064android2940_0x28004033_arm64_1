package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.vr;

/* loaded from: classes4.dex */
public class f4 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardShopUI f89628d;

    public f4(CardShopUI cardShopUI, y3 y3Var) {
        this.f89628d = cardShopUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f89628d.f89527g.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (vr) this.f89628d.f89527g.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        e4 e4Var;
        CardShopUI cardShopUI = this.f89628d;
        if (view == null) {
            view = View.inflate(cardShopUI.getContext(), R.layout.f44461r6, null);
            e4Var = new e4(this);
            e4Var.f89620a = (TextView) view.findViewById(R.id.mu6);
            e4Var.f89621b = (TextView) view.findViewById(R.id.f43140mu2);
            e4Var.f89622c = (TextView) view.findViewById(R.id.mtz);
            e4Var.f89623d = view.findViewById(R.id.mu9);
            view.setTag(e4Var);
        } else {
            e4Var = (e4) view.getTag();
        }
        vr vrVar = (vr) cardShopUI.f89527g.get(i16);
        if (vrVar == null) {
            e4Var.f89620a.setText("");
            e4Var.f89621b.setText("");
            e4Var.f89622c.setText("");
            return view;
        }
        e4Var.f89620a.setText(vrVar.f412745d);
        if (vrVar.f412752n <= 0.0f) {
            e4Var.f89621b.setVisibility(8);
        } else {
            e4Var.f89621b.setText(um1.a0.D(cardShopUI.getBaseContext(), vrVar.f412752n));
            e4Var.f89621b.setVisibility(0);
        }
        e4Var.f89622c.setText(vrVar.f412749h + vrVar.f412750i + vrVar.f412751m);
        e4Var.f89623d.setOnClickListener(cardShopUI.f89536s);
        e4Var.f89623d.setTag(vrVar);
        return view;
    }
}
