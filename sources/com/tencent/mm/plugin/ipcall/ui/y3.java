package com.tencent.mm.plugin.ipcall.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import wq4.ai3;
import wq4.is6;

/* loaded from: classes10.dex */
public class y3 extends BaseAdapter {

    /* renamed from: e, reason: collision with root package name */
    public final IPCallRechargeUI f134609e;

    /* renamed from: d, reason: collision with root package name */
    public List f134608d = null;

    /* renamed from: f, reason: collision with root package name */
    public ai3 f134610f = null;

    public y3(IPCallRechargeUI iPCallRechargeUI) {
        this.f134609e = null;
        nh5.a.g(null, iPCallRechargeUI != null);
        this.f134609e = iPCallRechargeUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f134608d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f134608d;
        if (list != null) {
            return list.get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws IOException {
        x3 x3Var;
        cz2.d dVar;
        String str = null;
        IPCallRechargeUI iPCallRechargeUI = this.f134609e;
        if (view == null) {
            view = ((LayoutInflater) iPCallRechargeUI.getSystemService("layout_inflater")).inflate(R.layout.bm7, viewGroup, false);
            x3Var = new x3(this, null);
            x3Var.f134595a = (TextView) view.findViewById(R.id.okn);
            x3Var.f134596b = (TextView) view.findViewById(R.id.okl);
            x3Var.f134597c = (TextView) view.findViewById(R.id.okk);
            x3Var.f134598d = (TextView) view.findViewById(R.id.okj);
            x3Var.f134599e = (Button) view.findViewById(R.id.azl);
            view.setTag(x3Var);
        } else {
            x3Var = (x3) view.getTag();
        }
        is6 is6Var = (is6) getItem(i16);
        if (is6Var == null) {
            return view;
        }
        x3Var.f134595a.setText(is6Var.f401858h);
        x3Var.f134596b.setText(is6Var.f401859i);
        x3Var.f134597c.setText(is6Var.f401860m);
        if (x8.K0(is6Var.f401860m)) {
            x3Var.f134597c.setVisibility(8);
        } else {
            x3Var.f134597c.setVisibility(0);
        }
        if (this.f134610f != null) {
            TextView textView = x3Var.f134598d;
            String string = iPCallRechargeUI.getString(R.string.g4f);
            Object[] objArr = new Object[2];
            String str2 = this.f134610f.f394816g;
            HashMap map = cz2.c.f207028b;
            if (map.size() == 0) {
                cz2.c.k();
            }
            if (!x8.K0(str2) && (dVar = (cz2.d) map.get(str2)) != null) {
                str = dVar.f207035c;
            }
            objArr[0] = str;
            objArr[1] = String.valueOf(is6Var.f401856f);
            textView.setText(String.format(string, objArr));
        }
        x3Var.f134599e.setTag(Integer.valueOf(i16));
        x3Var.f134599e.setOnClickListener(new w3(this));
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
