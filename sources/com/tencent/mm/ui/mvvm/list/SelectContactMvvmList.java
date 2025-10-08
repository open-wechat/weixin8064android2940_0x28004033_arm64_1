package com.tencent.mm.ui.mvvm.list;

import androidx.lifecycle.y;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pb3.n0;
import ph5.c0;
import ph5.d0;
import ph5.g0;
import qb3.f;
import s25.h;
import s25.j;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012$\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/ui/mvvm/list/SelectContactMvvmList;", "Lcom/tencent/mm/plugin/mvvmlist/MvvmList;", "Ls25/j;", "Lqb3/f;", "Lqb3/c;", "Lqb3/d;", "dataSource", "Lpb3/n0;", "config", "Landroidx/lifecycle/y;", "lifecycleOwner", "<init>", "(Lqb3/f;Lpb3/n0;Landroidx/lifecycle/y;)V", "ui-selectcontact_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SelectContactMvvmList extends MvvmList<j> {
    public final ArrayList A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectContactMvvmList(f dataSource, n0 config, y lifecycleOwner) {
        super(dataSource, config, lifecycleOwner, null, null, 24, null);
        o.g(dataSource, "dataSource");
        o.g(config, "config");
        o.g(lifecycleOwner, "lifecycleOwner");
        this.A = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public String c() {
        return "MicroMsg.SelectContactLiveList";
    }

    @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
    public List e(List snapshotList) {
        o.g(snapshotList, "snapshotList");
        g0.s(snapshotList);
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (arrayList != null) {
            arrayList.add("\u1f50d");
        }
        String str = "";
        int i16 = 0;
        for (Object obj : snapshotList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            j jVar = (j) obj;
            int i18 = jVar.f351529e;
            h hVar = j.G;
            if (i18 == j.V || i18 == j.U || i18 == j.R || i18 == j.Q) {
                String str2 = jVar.f351537p;
                if (o.b(str2, str)) {
                    jVar.f351536o = false;
                } else {
                    jVar.f351536o = true;
                    int i19 = j.R;
                    int i26 = jVar.f351529e;
                    if (i26 != i19 && i26 != j.Q) {
                        if (i26 == j.U) {
                            if (arrayList != null) {
                                arrayList.add("\u2606");
                            }
                        } else if (arrayList != null) {
                            arrayList.add(str2);
                        }
                    }
                    str = str2;
                }
            }
            i16 = i17;
        }
        ArrayList arrayList2 = new ArrayList(d0.q(snapshotList, 10));
        Iterator it = snapshotList.iterator();
        while (it.hasNext()) {
            arrayList2.add((j) ((j) it.next()).F0());
        }
        return arrayList2;
    }
}
