package com.tencent.mm.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class mh extends BaseAdapter {

    /* renamed from: d */
    public final Context f195995d;

    /* renamed from: e */
    public final int f195996e;

    /* renamed from: f */
    public final String f195997f;

    /* renamed from: g */
    public final LayoutInflater f195998g;

    /* renamed from: h */
    public final LinkedList f195999h = new LinkedList();

    /* renamed from: i */
    public final LinkedList f196000i = new LinkedList();

    /* renamed from: m */
    public final View.OnClickListener f196001m;

    /* renamed from: n */
    public final wu0.g f196002n;

    public mh(Context context, LayoutInflater layoutInflater, int i16, String str) {
        this.f195995d = context;
        this.f195996e = i16;
        this.f195997f = str;
        this.f195998g = layoutInflater;
        this.f196001m = new jh(this, i16);
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417297r = wt0.a.h();
        this.f196002n = fVar.a();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f195999h.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (kh) this.f195999h.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        lh lhVar;
        kh khVar = (kh) this.f195999h.get(i16);
        if (view == null) {
            view = this.f195998g.inflate(R.layout.ckh, viewGroup, false);
            lhVar = new lh(null);
            lhVar.f195930a = (ImageView) view.findViewById(R.id.a9o);
            lhVar.f195931b = (TextView) view.findViewById(R.id.obg);
            lhVar.f195932c = (TextView) view.findViewById(R.id.m1y);
            view.setTag(lhVar);
        } else {
            lhVar = (lh) view.getTag();
        }
        vu0.a.b().h(khVar.f195882b, lhVar.f195930a, this.f196002n);
        lhVar.f195931b.setText(khVar.f195883c);
        int i17 = this.f195996e;
        Context context = this.f195995d;
        if (i17 == 1) {
            lhVar.f195932c.setText(context.getString(R.string.hcu));
        } else {
            lhVar.f195932c.setText(context.getString(R.string.hcv));
        }
        lhVar.f195932c.setTag(khVar.f195881a);
        lhVar.f195932c.setOnClickListener(this.f196001m);
        return view;
    }
}
