package com.tencent.mm.ui.gridviewheaders;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailOldUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ko1.a3;
import ko1.w2;
import qp4.m1;

/* loaded from: classes10.dex */
public class x extends BaseAdapter implements b {

    /* renamed from: d, reason: collision with root package name */
    public final t f195611d;

    /* renamed from: e, reason: collision with root package name */
    public List f195612e;

    public x(t tVar) {
        this.f195611d = tVar;
        tVar.registerDataSetObserver(new v(this, null));
        this.f195612e = a(tVar);
    }

    public List a(t tVar) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            w2 w2Var = (w2) tVar;
            if (i16 >= w2Var.getCount()) {
                return arrayList;
            }
            long jB = ((jo1.l) w2Var.f292513f.get(i16)).b();
            w wVar = (w) map.get(Long.valueOf(jB));
            if (wVar == null) {
                wVar = new w(this, i16);
                arrayList.add(wVar);
            }
            wVar.f195609a++;
            map.put(Long.valueOf(jB), wVar);
            i16++;
        }
    }

    @Override // com.tencent.mm.ui.gridviewheaders.b
    public int b(int i16) {
        try {
            return ((w) this.f195612e.get(i16)).f195609a;
        } catch (IndexOutOfBoundsException e16) {
            e16.toString();
            return 0;
        }
    }

    @Override // com.tencent.mm.ui.gridviewheaders.b
    public int e() {
        return this.f195612e.size();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((w2) this.f195611d).getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((w2) this.f195611d).getItem(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        ((w2) this.f195611d).getClass();
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return ((w2) this.f195611d).getView(i16, view, viewGroup);
    }

    @Override // com.tencent.mm.ui.gridviewheaders.b
    public View i(int i16, View view, ViewGroup viewGroup) {
        a3 a3Var;
        int i17 = ((w) this.f195612e.get(i16)).f195610b;
        w2 w2Var = (w2) this.f195611d;
        CleanChattingDetailOldUI cleanChattingDetailOldUI = w2Var.f292512e;
        boolean z16 = false;
        if (view == null) {
            view = cleanChattingDetailOldUI.getLayoutInflater().inflate(R.layout.f44732yr, viewGroup, false);
            a3Var = new a3();
            a3Var.f291830b = (TextView) view.findViewById(R.id.gzf);
            a3Var.f291831c = (CheckBox) view.findViewById(R.id.gz5);
            view.setTag(a3Var);
        } else {
            a3Var = (a3) view.getTag();
        }
        jo1.l item = w2Var.getItem(i17);
        a3Var.f291829a = i17;
        a3Var.f291830b.setText(m1.d(cleanChattingDetailOldUI.getString(R.string.f47998fe4), item.f281576g / 1000));
        CheckBox checkBox = a3Var.f291831c;
        long jB = item.b();
        HashSet hashSet = new HashSet();
        int i18 = 0;
        while (true) {
            if (i18 >= w2Var.f292513f.size()) {
                break;
            }
            if (((jo1.l) r5.get(i18)).b() == jB) {
                hashSet.add(Integer.valueOf(i18));
            }
            i18++;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = true;
                break;
            }
            if (!w2Var.f292511d.contains(Integer.valueOf(((Integer) it.next()).intValue()))) {
                break;
            }
        }
        checkBox.setChecked(z16);
        return view;
    }
}
