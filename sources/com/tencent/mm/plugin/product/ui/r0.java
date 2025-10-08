package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.text.TextPaint;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class r0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f144536d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f144537e;

    /* renamed from: f, reason: collision with root package name */
    public AdapterView.OnItemClickListener f144538f;

    /* renamed from: g, reason: collision with root package name */
    public final nf3.j f144539g = mf3.e.aa().da();

    public r0(Context context) {
        this.f144536d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f144537e;
        if (linkedList != null) {
            return linkedList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (of3.m) this.f144537e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        q0 q0Var;
        Pair pair;
        of3.m mVar = (of3.m) this.f144537e.get(i16);
        Context context = this.f144536d;
        if (view == null || view.getTag() == null) {
            q0Var = new q0(this);
            view = View.inflate(context, R.layout.cai, null);
            q0Var.f144530a = (TextView) view.findViewById(R.id.f42231ja5);
            q0Var.f144531b = (MaxGridView) view.findViewById(R.id.f42229ja3);
            q0Var.f144532c = new s0(context);
            view.setTag(q0Var);
        } else {
            q0Var = (q0) view.getTag();
        }
        q0Var.f144530a.setText(mVar.f319357e);
        q0Var.f144531b.setOnItemClickListener(this.f144538f);
        s0 s0Var = q0Var.f144532c;
        String str = mVar.f319356d;
        HashMap map = (HashMap) this.f144539g.f310912o;
        String str2 = map.containsKey(str) ? (String) map.get(str) : null;
        s0Var.f144543e = mVar;
        s0Var.f144544f = str2;
        LinkedList linkedList = mVar.f319358f;
        int iB = context.getResources().getDisplayMetrics().widthPixels - (is4.a.b(context, 16) * 2);
        TextPaint paint = ((TextView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.cah, (ViewGroup) null)).getPaint();
        Iterator it = linkedList.iterator();
        float f16 = 0.0f;
        while (it.hasNext()) {
            float fMeasureText = paint.measureText(((of3.h) it.next()).f319342e);
            if (f16 < fMeasureText) {
                f16 = fMeasureText;
            }
        }
        int iB2 = ((int) f16) + (is4.a.b(context, 10) * 2);
        int i17 = 4;
        int[] iArr = new int[4];
        int iB3 = is4.a.b(context, 12);
        int i18 = 0;
        while (i18 < 4) {
            int i19 = i18 + 1;
            iArr[i18] = (iB - (iB3 * i18)) / i19;
            i18 = i19;
        }
        while (true) {
            if (i17 < 1) {
                pair = new Pair(1, Integer.valueOf(iB));
                break;
            }
            int i26 = i17 - 1;
            if (iB2 < iArr[i26]) {
                pair = new Pair(Integer.valueOf(i17), Integer.valueOf(iArr[i26]));
                break;
            }
            i17 = i26;
        }
        pair.toString();
        q0Var.f144531b.setColumnWidth(((Integer) pair.second).intValue());
        q0Var.f144532c.notifyDataSetChanged();
        q0Var.f144531b.setAdapter((ListAdapter) q0Var.f144532c);
        return view;
    }
}
