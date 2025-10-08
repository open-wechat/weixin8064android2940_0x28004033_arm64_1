package jh3;

import android.widget.Filter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class w extends Filter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f280060a;

    public w(y yVar, r rVar) {
        this.f280060a = yVar;
    }

    public final int[] a(String str, String str2) {
        if (str.equals(str2)) {
            return ih3.a.f270047f;
        }
        if (str2 != null && str.length() == str2.length()) {
            int[] iArr = {-1, -1};
            int i16 = 0;
            for (int length = str.length() - 1; length > 0; length--) {
                if (str2.charAt(length) != str.charAt(length)) {
                    i16++;
                    if (i16 > 2) {
                        break;
                    }
                    iArr[i16 - 1] = length;
                }
            }
            if (i16 <= 2) {
                return iArr;
            }
        }
        return ih3.a.f270048g;
    }

    @Override // android.widget.Filter
    public synchronized Filter.FilterResults performFiltering(CharSequence charSequence) {
        boolean z16;
        Filter.FilterResults filterResults = new Filter.FilterResults();
        ArrayList arrayList = new ArrayList();
        String strA = charSequence != null ? ih3.b.a(charSequence.toString()) : "";
        if (strA.equals(this.f280060a.f280069h) && !strA.equals("")) {
            this.f280060a.f280071m.post(new v(this));
            filterResults.count = this.f280060a.f280065d.size();
            filterResults.values = this.f280060a.f280065d;
            return filterResults;
        }
        y yVar = this.f280060a;
        yVar.f280069h = strA;
        List list = yVar.f280067f;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.f280060a.f280067f.iterator();
            while (it.hasNext()) {
                ((ih3.a) it.next()).f270053e = ih3.a.f270047f;
            }
        }
        if (this.f280060a.f280072n.b()) {
            System.currentTimeMillis();
            int i16 = y.f280064q;
            m2.j("MicroMsg.MobileHistoryAdapter", "performFiltering2 " + ((Object) charSequence), null);
            ih3.a aVarGa = hh3.e.ga();
            if (aVarGa != null && strA.equals(aVarGa.f270049a)) {
                return filterResults;
            }
            List list2 = this.f280060a.f280073o;
            if (list2 == null || list2.isEmpty()) {
                y yVar2 = this.f280060a;
                yVar2.f280073o = qo4.b.e(yVar2.f280070i);
            }
            List<String[]> list3 = this.f280060a.f280073o;
            if (list3 != null) {
                for (String[] strArr : list3) {
                    String strA2 = ih3.b.a(strArr[2]);
                    int[] iArrA = a(this.f280060a.f280069h, strA2);
                    if (ih3.a.f270047f.equals(iArrA)) {
                        return filterResults;
                    }
                    if (!ih3.a.f270048g.equals(iArrA) && arrayList.size() < 4) {
                        ih3.a aVar = new ih3.a(strA2, strArr[1], 1);
                        aVar.f270053e = iArrA;
                        arrayList.add(aVar);
                    }
                }
            }
            for (ih3.a aVar2 : hh3.e.da().fa()) {
                int[] iArrA2 = a(this.f280060a.f280069h, ih3.b.a(aVar2.f270049a));
                if (ih3.a.f270047f.equals(iArrA2)) {
                    return filterResults;
                }
                if (!ih3.a.f270048g.equals(iArrA2) && arrayList.size() < 4) {
                    aVar2.f270053e = iArrA2;
                    arrayList.add(aVar2);
                }
            }
            int i17 = y.f280064q;
            System.currentTimeMillis();
            z16 = true;
        } else {
            if (x8.K0(this.f280060a.f280069h)) {
                arrayList.addAll(this.f280060a.f280067f);
            } else {
                int i18 = y.f280064q;
                m2.j("MicroMsg.MobileHistoryAdapter", "performFiltering1 " + ((Object) charSequence), null);
                for (ih3.a aVar3 : this.f280060a.f280067f) {
                    if (aVar3.f270049a.startsWith(this.f280060a.f280069h)) {
                        arrayList.add(aVar3);
                    }
                }
            }
            z16 = false;
        }
        filterResults.count = arrayList.size();
        filterResults.values = arrayList;
        this.f280060a.f280066e = z16;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Object obj = filterResults.values;
        y yVar = this.f280060a;
        if (obj == null) {
            yVar.f280065d = new ArrayList();
        } else {
            yVar.f280065d = (List) obj;
        }
        if (filterResults.count == 0) {
            yVar.f280072n.L = true;
        } else {
            yVar.f280072n.L = false;
        }
        int i16 = y.f280064q;
        m2.j("MicroMsg.MobileHistoryAdapter", "results.count " + filterResults.count, null);
        if (filterResults.count > 0) {
            yVar.notifyDataSetChanged();
        }
    }
}
