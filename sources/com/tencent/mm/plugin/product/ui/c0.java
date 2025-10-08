package com.tencent.mm.plugin.product.ui;

import android.widget.Filter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class c0 extends Filter {

    /* renamed from: a */
    public final /* synthetic */ e0 f144471a;

    public c0(e0 e0Var) {
        this.f144471a = e0Var;
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Filter.FilterResults filterResults = new Filter.FilterResults();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f144471a.f144477e).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && charSequence != null && str.contains(charSequence)) {
                arrayList.add(str);
            }
        }
        filterResults.values = arrayList;
        filterResults.count = arrayList.size();
        return filterResults;
    }

    @Override // android.widget.Filter
    public synchronized void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        e0 e0Var = this.f144471a;
        e0Var.f144478f = (List) filterResults.values;
        e0Var.notifyDataSetChanged();
    }
}
