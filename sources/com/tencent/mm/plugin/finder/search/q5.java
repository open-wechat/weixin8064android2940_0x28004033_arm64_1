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
public final class q5 extends BaseAdapter {

    /* renamed from: d */
    public List f118390d;

    /* renamed from: e */
    public final /* synthetic */ t5 f118391e;

    public q5(t5 t5Var) {
        this.f118391e = t5Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f118390d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f118390d;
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
        r5 r5Var;
        if (view == null) {
            kotlin.jvm.internal.o.d(viewGroup);
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.b8i, viewGroup, false);
            r5Var = new r5(this.f118391e);
            View viewFindViewById = view.findViewById(R.id.ci2);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            r5Var.f118399a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.ns3);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            view.setTag(r5Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.RingtoneSearchSuggestionManager.SuggestionItemHolder");
            r5Var = (r5) tag;
        }
        TextView textView = r5Var.f118399a;
        SpannableString spannableString = null;
        if (textView == null) {
            kotlin.jvm.internal.o.o("contentTV");
            throw null;
        }
        List list = this.f118390d;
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
