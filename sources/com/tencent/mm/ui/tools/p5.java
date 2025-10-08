package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p5 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f197330d;

    public p5(q5 q5Var, n5 n5Var) {
        this.f197330d = q5Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        q5 q5Var = this.f197330d;
        return q5Var.f197365s ? q5Var.f197366t.size() + 1 : q5Var.f197366t.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return (this.f197330d.f197365s && i16 == 0) ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        o5 o5Var;
        o5 o5Var2;
        q5 q5Var = this.f197330d;
        boolean z16 = q5Var.f197365s;
        if (z16 && i16 == 0) {
            if (view == null) {
                view = q5Var.f197363q.inflate(R.layout.c1j, viewGroup, false);
                o5Var2 = new o5(this, null);
                o5Var2.f197315a = (TextView) view.findViewById(R.id.obc);
                o5Var2.f197316b = (ImageView) view.findViewById(R.id.h5n);
                view.setTag(o5Var2);
            } else {
                o5Var2 = (o5) view.getTag();
            }
            TextView textView = o5Var2.f197315a;
            tw4.g4 g4Var = q5Var.f197366t;
            CharSequence charSequence = g4Var.f367633e;
            textView.setText((charSequence == null || charSequence.length() == 0) ? q5Var.f197185e.getResources().getString(R.string.f46323sk) : g4Var.f367633e);
        } else {
            if (z16) {
                i16--;
            }
            if (view == null) {
                view = q5Var.f197363q.inflate(R.layout.c1i, viewGroup, false);
                o5Var = new o5(this, null);
                o5Var.f197315a = (TextView) view.findViewById(R.id.obc);
                o5Var.f197316b = (ImageView) view.findViewById(R.id.h5n);
                o5Var.f197317c = view.findViewById(R.id.m7g);
                view.setTag(o5Var);
            } else {
                o5Var = (o5) view.getTag();
            }
            MenuItem item = q5Var.f197366t.getItem(i16);
            o5Var.f197315a.setText(item.getTitle());
            if (item.getIcon() != null) {
                o5Var.f197316b.setVisibility(0);
                o5Var.f197316b.setImageDrawable(item.getIcon());
            } else {
                o5Var.f197316b.setVisibility(8);
            }
            if (i16 == r0.size() - 1) {
                o5Var.f197317c.setBackgroundResource(R.drawable.b4h);
            } else {
                o5Var.f197317c.setBackgroundResource(R.drawable.b4g);
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.f197330d.f197365s ? 2 : 1;
    }
}
