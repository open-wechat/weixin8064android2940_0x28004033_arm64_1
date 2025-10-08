package com.tencent.mm.plugin.finder.ui.at;

import com.tencent.mm.plugin.mvvmlist.MMSearchLiveList;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import pb3.n0;
import ph5.d0;
import ph5.g0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BQ\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/at/FinderAtSomeoneLiveList;", "Lcom/tencent/mm/plugin/mvvmlist/MMSearchLiveList;", "Lcom/tencent/mm/plugin/finder/ui/at/s;", "", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lqb3/b;", "searchDataSource", "Lpb3/n0;", "config", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lqb3/f;Lqb3/b;Lpb3/n0;Landroidx/lifecycle/y;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderAtSomeoneLiveList extends MMSearchLiveList<s, String> {
    public final ArrayList C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderAtSomeoneLiveList(qb3.f dataSource, qb3.b searchDataSource, n0 config, androidx.lifecycle.y lifecycleOwner) {
        super(dataSource, searchDataSource, config, lifecycleOwner);
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        kotlin.jvm.internal.o.g(searchDataSource, "searchDataSource");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        this.C = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public String c() {
        return "MicroMsg.Mvvm.MvvmList";
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public List e(List snapshotList) {
        kotlin.jvm.internal.o.g(snapshotList, "snapshotList");
        g0.s(snapshotList);
        ArrayList arrayList = this.C;
        arrayList.clear();
        arrayList.add("\u1f50d");
        Iterator it = snapshotList.iterator();
        String str = "";
        while (it.hasNext()) {
            s sVar = (s) it.next();
            int i16 = sVar.f121235f;
            if (i16 == 1) {
                if (kotlin.jvm.internal.o.b(sVar.f121240n, str)) {
                    sVar.f121238i = false;
                } else {
                    sVar.f121238i = true;
                    str = sVar.f121240n;
                    arrayList.add(str);
                }
            } else if (i16 != 0) {
                sVar.f121238i = false;
            } else if (x8.K0(sVar.f121240n) || kotlin.jvm.internal.o.b(sVar.f121240n, str)) {
                sVar.f121238i = false;
            } else {
                sVar.f121238i = true;
                str = sVar.f121240n;
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(snapshotList, 10));
        Iterator it5 = snapshotList.iterator();
        while (it5.hasNext()) {
            arrayList2.add((s) ((s) it5.next()).F0());
        }
        return arrayList2;
    }
}
