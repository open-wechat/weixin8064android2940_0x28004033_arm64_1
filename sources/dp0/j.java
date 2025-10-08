package dp0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import di5.p;
import gp0.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;

/* loaded from: classes6.dex */
public final class j extends ro0.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        o.g(onItemClickListener, "onItemClickListener");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dgj, parent, false);
        o.d(viewInflate);
        return new i(viewInflate);
    }

    public final void unselectAll() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = this.f347609d;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            n nVar = (n) obj;
            if (nVar.f255129d) {
                linkedHashMap.put(Integer.valueOf(i16), n.a(nVar, null, null, 0, false, false, 23, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            n nVar2 = (n) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (nVar2 != null) {
                arrayList.set(iIntValue, nVar2);
                notifyItemChanged(iIntValue);
            }
        }
    }

    public final void x(int i16, n nVar) {
        ArrayList arrayList = this.f347609d;
        if (nVar == null) {
            nVar = (n) n0.Y(arrayList, i16);
        }
        n nVar2 = nVar;
        if (nVar2 != null) {
            arrayList.set(i16, n.a(nVar2, null, null, 0, true, false, 23, null));
            notifyItemChanged(i16);
        }
    }
}
