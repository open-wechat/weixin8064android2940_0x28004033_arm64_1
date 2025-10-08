package com.tencent.mm.plugin.finder.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.ul2;

/* loaded from: classes2.dex */
public final class h5 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ l5 f118278d;

    public h5(l5 l5Var) {
        this.f118278d = l5Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        j5 j5Var = j5.f118298a;
        return j5.f118299b.getList(0).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        j5 j5Var = j5.f118298a;
        Object obj = j5.f118299b.getList(0).get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        k5 k5Var;
        l5 l5Var = this.f118278d;
        if (view == null) {
            kotlin.jvm.internal.o.d(viewGroup);
            view = LayoutInflater.from(viewGroup.getContext()).inflate(l5Var.f118327a ? R.layout.b8f : R.layout.b8e, viewGroup, false);
            k5Var = new k5(l5Var);
            View viewFindViewById = view.findViewById(R.id.ci2);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            k5Var.f118311a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.bzh);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            k5Var.f118312b = (ImageView) viewFindViewById2;
            k5Var.f118313c = view.findViewById(R.id.g1v);
            view.setTag(k5Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.RingtoneSearchHistoryLogic.HistoryItemHolder");
            k5Var = (k5) tag;
        }
        j5 j5Var = j5.f118298a;
        String string = ((ul2) j5.f118299b.getList(0).get(i16)).getString(1);
        TextView textView = k5Var.f118311a;
        if (textView == null) {
            kotlin.jvm.internal.o.o("contentTV");
            throw null;
        }
        textView.setText(string);
        ImageView imageView = k5Var.f118312b;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("closeIV");
            throw null;
        }
        imageView.setOnClickListener(new g5(l5Var, i16, string));
        View view2 = k5Var.f118313c;
        if (view2 != null) {
            view2.setTag(R.id.e5o, string);
        }
        return view;
    }
}
