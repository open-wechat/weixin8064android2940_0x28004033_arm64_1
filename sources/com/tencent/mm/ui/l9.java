package com.tencent.mm.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l9 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m9 f195918d;

    public l9(m9 m9Var) {
        this.f195918d = m9Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f195918d.f195956b;
        if (linkedList != null) {
            return linkedList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        LinkedList linkedList = this.f195918d.f195956b;
        if (linkedList == null) {
            return null;
        }
        return (yi0.a) linkedList.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return -1L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        m9 m9Var = this.f195918d;
        if (view == null) {
            m9Var.getClass();
            throw null;
        }
        s.e.a(view.getTag());
        LinkedList linkedList = m9Var.f195956b;
        (linkedList == null ? null : (yi0.a) linkedList.get(i16)).getClass();
        throw null;
    }
}
