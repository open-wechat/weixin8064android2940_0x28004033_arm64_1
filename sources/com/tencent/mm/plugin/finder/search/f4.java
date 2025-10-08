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
public final class f4 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ j4 f118255d;

    public f4(j4 j4Var) {
        this.f118255d = j4Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        h4 h4Var = h4.f118275a;
        return h4.f118276b.getList(0).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        h4 h4Var = h4.f118275a;
        Object obj = h4.f118276b.getList(0).get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        i4 i4Var;
        j4 j4Var = this.f118255d;
        if (view == null) {
            kotlin.jvm.internal.o.d(viewGroup);
            view = LayoutInflater.from(viewGroup.getContext()).inflate(j4Var.f118296d ? j4Var.f118297e ? R.layout.ajf : R.layout.aje : j4Var.f118297e ? R.layout.b8f : R.layout.b8e, viewGroup, false);
            i4Var = new i4(j4Var);
            View viewFindViewById = view.findViewById(R.id.ci2);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            i4Var.f118284a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.bzh);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            i4Var.f118285b = (ImageView) viewFindViewById2;
            i4Var.f118286c = view.findViewById(R.id.g1v);
            view.setTag(i4Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderSearchHistoryLogic.HistoryItemHolder");
            i4Var = (i4) tag;
        }
        h4 h4Var = h4.f118275a;
        String string = ((ul2) h4.f118276b.getList(0).get(i16)).getString(1);
        TextView textView = i4Var.f118284a;
        if (textView == null) {
            kotlin.jvm.internal.o.o("contentTV");
            throw null;
        }
        textView.setText(string);
        ImageView imageView = i4Var.f118285b;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("closeIV");
            throw null;
        }
        imageView.setOnClickListener(new e4(i16, j4Var));
        View view2 = i4Var.f118286c;
        if (view2 != null) {
            view2.setTag(R.id.e5o, string);
        }
        return view;
    }
}
