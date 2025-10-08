package com.tencent.mm.ui.chatting.atsomeone;

import androidx.lifecycle.y;
import com.tencent.mm.plugin.mvvmlist.MMSearchLiveList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pb3.n0;
import ph5.d0;
import ph5.g0;
import qb3.f;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BQ\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/ui/chatting/atsomeone/AtSomeoneLiveList;", "Lcom/tencent/mm/plugin/mvvmlist/MMSearchLiveList;", "Lcom/tencent/mm/ui/chatting/atsomeone/b;", "", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lqb3/b;", "searchDataSource", "Lpb3/n0;", "config", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lqb3/f;Lqb3/b;Lpb3/n0;Landroidx/lifecycle/y;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class AtSomeoneLiveList extends MMSearchLiveList<b, String> {
    public final ArrayList C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtSomeoneLiveList(f dataSource, qb3.b searchDataSource, n0 config, y lifecycleOwner) {
        super(dataSource, searchDataSource, config, lifecycleOwner);
        o.g(dataSource, "dataSource");
        o.g(searchDataSource, "searchDataSource");
        o.g(config, "config");
        o.g(lifecycleOwner, "lifecycleOwner");
        this.C = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public String c() {
        return "MicroMsg.Mvvm.AtSomeoneLiveList";
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public List e(List snapshotList) {
        o.g(snapshotList, "snapshotList");
        g0.s(snapshotList);
        ArrayList arrayList = this.C;
        arrayList.clear();
        arrayList.add("\u1f50d");
        Iterator it = snapshotList.iterator();
        String str = "";
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f186832f == 2) {
                String str2 = bVar.f186836m;
                if (o.b(str2, str)) {
                    bVar.f186834h = false;
                } else {
                    bVar.f186834h = true;
                    arrayList.add(str2);
                    str = str2;
                }
            } else {
                bVar.f186834h = false;
            }
        }
        ArrayList arrayList2 = new ArrayList(d0.q(snapshotList, 10));
        Iterator it5 = snapshotList.iterator();
        while (it5.hasNext()) {
            arrayList2.add((b) ((b) it5.next()).F0());
        }
        return arrayList2;
    }
}
