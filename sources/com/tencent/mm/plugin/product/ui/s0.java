package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class s0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f144542d;

    /* renamed from: e, reason: collision with root package name */
    public of3.m f144543e;

    /* renamed from: f, reason: collision with root package name */
    public String f144544f;

    public s0(Context context) {
        this.f144542d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f144543e.f319358f;
        if (linkedList != null) {
            return linkedList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (of3.h) this.f144543e.f319358f.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        of3.h hVar = (of3.h) this.f144543e.f319358f.get(i16);
        if (view == null || view.getTag() == null) {
            view = View.inflate(this.f144542d, R.layout.cah, null);
        }
        CheckBox checkBox = (CheckBox) view;
        checkBox.setText(hVar.f319342e);
        checkBox.setEnabled(hVar.f319343f);
        checkBox.setChecked(hVar.f319341d.equals(this.f144544f));
        if (!hVar.f319343f) {
            view.setBackgroundResource(R.drawable.cd6);
        } else if (hVar.f319341d.equals(this.f144544f)) {
            view.setBackgroundResource(R.drawable.cd8);
        } else {
            view.setBackgroundResource(R.drawable.cd7);
        }
        view.setTag(new Pair(this.f144543e.f319356d, hVar.f319341d));
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        return ((of3.h) this.f144543e.f319358f.get(i16)).f319343f;
    }
}
