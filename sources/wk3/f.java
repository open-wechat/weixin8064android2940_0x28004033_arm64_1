package wk3;

import android.util.Pair;
import android.widget.Filter;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class f extends Filter {

    /* renamed from: a */
    public final List f393164a = new ArrayList();

    /* renamed from: b */
    public final /* synthetic */ h f393165b;

    public f(h hVar, e eVar) {
        this.f393165b = hVar;
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        List list = this.f393164a;
        ((ArrayList) list).clear();
        h hVar = this.f393165b;
        ((ArrayList) hVar.f393171f).clear();
        for (TransferRecordParcel transferRecordParcel : hVar.f393169d) {
            if (!x8.J0(charSequence) && transferRecordParcel.f147169i.contains(charSequence)) {
                String str = transferRecordParcel.f147169i;
                int iIndexOf = str.indexOf((String) charSequence);
                int length = charSequence.length() + iIndexOf;
                m2.j("MicroMsg.PayeeAutoCompleteAdapter", "match payee: %s, start: %s, end: %s", str, Integer.valueOf(iIndexOf), Integer.valueOf(length));
                ((ArrayList) hVar.f393171f).add(new Pair(Integer.valueOf(iIndexOf), Integer.valueOf(length)));
                ((ArrayList) list).add(transferRecordParcel);
            }
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        filterResults.count = ((ArrayList) list).size();
        filterResults.values = list;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        List list = (List) filterResults.values;
        h hVar = this.f393165b;
        hVar.f393170e = list;
        m2.j("MicroMsg.PayeeAutoCompleteAdapter", "match count: %d", Integer.valueOf(list.size()));
        hVar.notifyDataSetChanged();
    }
}
