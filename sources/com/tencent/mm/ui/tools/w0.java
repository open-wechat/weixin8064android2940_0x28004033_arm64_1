package com.tencent.mm.ui.tools;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class w0 extends BaseAdapter {

    /* renamed from: e, reason: collision with root package name */
    public final List f197472e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f197473f;

    /* renamed from: g, reason: collision with root package name */
    public String f197474g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f197475h;

    /* renamed from: d, reason: collision with root package name */
    public final List f197471d = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public boolean f197476i = false;

    public w0(Context context, List list) {
        this.f197473f = context;
        this.f197472e = list;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            this.f197471d.add((cv0.a) list.get(i16));
        }
        c();
    }

    public final String a(int i16) {
        if (!com.tencent.mm.sdk.platformtools.k2.m()) {
            return String.valueOf((char) i16);
        }
        return Integer.toString(i16) + "\u5283";
    }

    public final void c() {
        List list = this.f197472e;
        this.f197475h = new int[list.size()];
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            this.f197475h[i16] = ((cv0.a) list.get(i16)).f206382e;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f197472e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f197472e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        v0 v0Var;
        cv0.a aVar = (cv0.a) getItem(i16);
        if (view == null) {
            boolean zM = com.tencent.mm.sdk.platformtools.k2.m();
            Context context = this.f197473f;
            view = !zM ? View.inflate(context, R.layout.f44799a30, null) : View.inflate(context, R.layout.f44800a31, null);
            v0Var = new v0();
            v0Var.f197453a = (TextView) view.findViewById(R.id.cfx);
            v0Var.f197454b = (TextView) view.findViewById(R.id.f40552cg1);
            v0Var.f197455c = (TextView) view.findViewById(R.id.cg6);
            view.setTag(v0Var);
        } else {
            v0Var = (v0) view.getTag();
        }
        int i17 = i16 >= 1 ? this.f197475h[i16 - 1] : -1;
        if (i16 == 0) {
            v0Var.f197453a.setVisibility(0);
            v0Var.f197453a.setText(a(this.f197475h[i16]));
        } else if (i16 <= 0 || this.f197475h[i16] == i17) {
            v0Var.f197453a.setVisibility(8);
        } else {
            v0Var.f197453a.setVisibility(0);
            v0Var.f197453a.setText(a(this.f197475h[i16]));
        }
        v0Var.f197454b.setText(aVar.f206380c);
        v0Var.f197455c.setText(aVar.f206379b);
        if (this.f197476i) {
            v0Var.f197455c.setVisibility(0);
        } else {
            v0Var.f197455c.setVisibility(4);
        }
        return view;
    }
}
