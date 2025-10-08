package com.tencent.mm.ui.contact.address;

import androidx.lifecycle.y;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import h05.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pb3.n0;
import ph5.d0;
import ph5.g0;
import qb3.f;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012$\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/ui/contact/address/AddressLiveList;", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Lh05/g;", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lpb3/n0;", "config", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lqb3/f;Lpb3/n0;Landroidx/lifecycle/y;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class AddressLiveList extends MvvmList<g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressLiveList(f dataSource, n0 config, y lifecycleOwner) {
        super(dataSource, config, lifecycleOwner, null, null, 24, null);
        o.g(dataSource, "dataSource");
        o.g(config, "config");
        o.g(lifecycleOwner, "lifecycleOwner");
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public String c() {
        return "MicroMsg.Mvvm.AddressLiveList";
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public List e(List snapshotList) {
        o.g(snapshotList, "snapshotList");
        g0.s(snapshotList);
        Iterator it = snapshotList.iterator();
        String str = "";
        while (it.hasNext()) {
            g gVar = (g) it.next();
            int i16 = gVar.f257297e;
            if (i16 == 2 || i16 == 1) {
                String str2 = gVar.f257300h;
                if (o.b(str2, str)) {
                    gVar.f257299g = false;
                } else {
                    gVar.f257299g = true;
                    str = str2;
                }
            } else {
                gVar.f257299g = false;
            }
        }
        ArrayList arrayList = new ArrayList(d0.q(snapshotList, 10));
        Iterator it5 = snapshotList.iterator();
        while (it5.hasNext()) {
            arrayList.add((g) ((g) it5.next()).F0());
        }
        return arrayList;
    }
}
