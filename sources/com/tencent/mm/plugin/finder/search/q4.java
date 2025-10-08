package com.tencent.mm.plugin.finder.search;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes6.dex */
public final class q4 extends BaseAdapter {

    /* renamed from: d */
    public List f118388d;

    /* renamed from: e */
    public final /* synthetic */ t4 f118389e;

    public q4(t4 t4Var) {
        this.f118389e = t4Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f118388d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f118388d;
        SpannableString spannableString = list != null ? (SpannableString) list.get(i16) : null;
        kotlin.jvm.internal.o.d(spannableString);
        return spannableString;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        r4 r4Var;
        if (view == null) {
            kotlin.jvm.internal.o.d(viewGroup);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            t4 t4Var = this.f118389e;
            view = layoutInflaterFrom.inflate(t4Var.f118433e ? t4Var.f118434f ? R.layout.ajh : R.layout.ajg : t4Var.f118434f ? R.layout.b8j : R.layout.b8i, viewGroup, false);
            r4Var = new r4(t4Var);
            View viewFindViewById = view.findViewById(R.id.ci2);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            r4Var.f118398a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.ns3);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            view.setTag(r4Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderSearchSuggestionManager.SuggestionItemHolder");
            r4Var = (r4) tag;
        }
        TextView textView = r4Var.f118398a;
        SpannableString spannableString = null;
        if (textView == null) {
            kotlin.jvm.internal.o.o("contentTV");
            throw null;
        }
        List list = this.f118388d;
        if (list != null) {
            if (!(i16 < list.size())) {
                list = null;
            }
            if (list != null) {
                spannableString = (SpannableString) list.get(i16);
            }
        }
        textView.setText(spannableString);
        return view;
    }
}
