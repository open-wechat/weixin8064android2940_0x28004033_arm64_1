package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class h1 extends BaseAdapter {

    /* renamed from: e */
    public final List f134369e;

    /* renamed from: f */
    public final IPCallCountryCodeSelectUI f134370f;

    /* renamed from: g */
    public String f134371g;

    /* renamed from: h */
    public int[] f134372h;

    /* renamed from: d */
    public final List f134368d = new ArrayList();

    /* renamed from: i */
    public boolean f134373i = false;

    /* renamed from: m */
    public boolean f134374m = false;

    public h1(IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI, List list) {
        this.f134370f = iPCallCountryCodeSelectUI;
        this.f134369e = list;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            this.f134368d.add((a) list.get(i16));
        }
        this.f134370f.f134118r.setVisibility(8);
        c();
    }

    public final String a(int i16) {
        char c16 = (char) i16;
        String strValueOf = String.valueOf(c16);
        String[] strArr = IPCallCountryCodeScrollbar.f134096r;
        for (int i17 = 0; i17 < 26; i17++) {
            if (strArr[i17].equals(String.valueOf(c16))) {
                return strValueOf;
            }
        }
        return "#";
    }

    public final void c() {
        List list = this.f134369e;
        this.f134372h = new int[list.size()];
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            this.f134372h[i16] = ((a) list.get(i16)).a();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f134369e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f134369e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        g1 g1Var;
        a aVar = (a) getItem(i16);
        IPCallCountryCodeSelectUI iPCallCountryCodeSelectUI = this.f134370f;
        if (view == null) {
            view = View.inflate(iPCallCountryCodeSelectUI, R.layout.bln, null);
            g1Var = new g1();
            g1Var.f134357a = (TextView) view.findViewById(R.id.cfx);
            g1Var.f134358b = (TextView) view.findViewById(R.id.cg1);
            g1Var.f134359c = (TextView) view.findViewById(R.id.cg6);
            view.setTag(g1Var);
        } else {
            g1Var = (g1) view.getTag();
        }
        int i17 = i16 >= 1 ? this.f134372h[i16 - 1] : -1;
        if (i16 == 0) {
            g1Var.f134357a.setVisibility(0);
            if (this.f134374m) {
                g1Var.f134357a.setText(R.string.hl0);
            } else {
                g1Var.f134357a.setText(a(this.f134372h[i16]));
            }
        } else if (i16 <= 0 || this.f134372h[i16] == i17) {
            g1Var.f134357a.setVisibility(8);
        } else {
            g1Var.f134357a.setVisibility(0);
            g1Var.f134357a.setText(a(this.f134372h[i16]));
        }
        if (x8.K0(this.f134371g)) {
            g1Var.f134358b.setText(aVar.f134266a);
            g1Var.f134359c.setText(" (+" + aVar.f134267b + ")");
        } else {
            g1Var.f134358b.setText(es2.q.c(iPCallCountryCodeSelectUI, aVar.f134266a, this.f134371g));
            g1Var.f134359c.setText(es2.q.c(iPCallCountryCodeSelectUI, " (+" + aVar.f134267b + ")", this.f134371g));
        }
        if (this.f134373i) {
            g1Var.f134359c.setVisibility(0);
        } else {
            g1Var.f134359c.setVisibility(4);
        }
        return view;
    }
}
