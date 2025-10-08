package bh3;

import android.widget.Filter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class o2 extends Filter {

    /* renamed from: a */
    public final /* synthetic */ q2 f16067a;

    public o2(q2 q2Var, e2 e2Var) {
        this.f16067a = q2Var;
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Filter.FilterResults filterResults = new Filter.FilterResults();
        q2 q2Var = this.f16067a;
        if (q2Var.f16094g == null) {
            synchronized (q2Var.f16092e) {
                this.f16067a.f16094g = new ArrayList(this.f16067a.f16091d);
            }
        }
        if (charSequence == null || charSequence.length() == 0) {
            synchronized (this.f16067a.f16092e) {
                ArrayList arrayList = new ArrayList(this.f16067a.f16094g);
                filterResults.values = arrayList;
                filterResults.count = arrayList.size();
            }
        } else {
            String lowerCase = charSequence.toString().toLowerCase();
            ArrayList arrayList2 = this.f16067a.f16094g;
            int size = arrayList2.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i16 = 0; i16 < size; i16++) {
                xg3.u uVar = (xg3.u) arrayList2.get(i16);
                if (uVar.f423518e.toLowerCase().contains(lowerCase) || uVar.f423519f.toLowerCase().contains(lowerCase)) {
                    arrayList3.add(uVar);
                }
            }
            filterResults.values = arrayList3;
            filterResults.count = arrayList3.size();
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        List list = (List) filterResults.values;
        q2 q2Var = this.f16067a;
        q2Var.f16091d = list;
        if (filterResults.count > 0) {
            q2Var.notifyDataSetChanged();
        } else {
            q2Var.f16091d = new ArrayList(q2Var.f16094g);
            q2Var.notifyDataSetInvalidated();
        }
    }
}
