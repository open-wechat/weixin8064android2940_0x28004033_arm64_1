package com.tencent.mm.plugin.finder.presenter.contract.message;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.dd;
import hi2.a;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.g0;
import ph5.n0;
import sf2.g;
import wq4.i86;
import wq4.x94;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/message/FinderMessageLoaderData;", "Lhi2/a;", "Lsf2/g;", "Companion", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMessageLoaderData extends a {

    /* renamed from: k, reason: collision with root package name */
    public long f116357k;

    /* renamed from: l, reason: collision with root package name */
    public x94 f116358l;

    /* renamed from: m, reason: collision with root package name */
    public i86 f116359m;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/message/FinderMessageLoaderData$Companion;", "", "()V", "TAG", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    static {
        new Companion(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMessageLoaderData(List feeds, boolean z16) {
        super(feeds, false, null, z16, 6, null);
        o.g(feeds, "feeds");
    }

    @Override // hi2.a, hi2.e1
    public void b(List dataList) {
        int iNextIndex;
        dd ddVar;
        o.g(dataList, "dataList");
        dataList.size();
        boolean zIsEmpty = dataList.isEmpty();
        List list = this.f261793a;
        if (zIsEmpty) {
            dataList.addAll(list);
            return;
        }
        n0.i0(dataList);
        Iterator it = n0.v0(list).iterator();
        while (true) {
            int i16 = -1;
            if (!it.hasNext()) {
                break;
            }
            g gVar = (g) it.next();
            Iterator it5 = dataList.iterator();
            int i17 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i17 = -1;
                    break;
                }
                dd ddVar2 = ((g) it5.next()).f355358d;
                long j16 = ddVar2.field_id;
                dd ddVar3 = gVar.f355358d;
                if (j16 == ddVar3.field_id && ddVar2.field_createTime == ddVar3.field_createTime) {
                    break;
                } else {
                    i17++;
                }
            }
            if (i17 == -1) {
                dd ddVar4 = gVar.f355358d;
                if (ddVar4.field_type == 10 && !x8.K0(ddVar4.field_clientMsgId)) {
                    Iterator it6 = dataList.iterator();
                    int i18 = 0;
                    while (true) {
                        boolean zHasNext = it6.hasNext();
                        ddVar = gVar.f355358d;
                        if (!zHasNext) {
                            break;
                        }
                        if (o.b(((g) it6.next()).f355358d.field_clientMsgId, ddVar.field_clientMsgId)) {
                            i16 = i18;
                            break;
                        }
                        i18++;
                    }
                    if (i16 >= 0) {
                        dataList.remove(i16);
                        m2.j("Finder.MessageLoaderData", "remove same clientMsgId, " + ddVar.field_clientMsgId, null);
                    }
                }
                dataList.add(gVar);
            } else {
                dataList.set(i17, gVar);
            }
        }
        g0.t(dataList, new Comparator() { // from class: com.tencent.mm.plugin.finder.presenter.contract.message.FinderMessageLoaderData$sortMentionList$comparator$1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                dd ddVar5 = ((g) obj).f355358d;
                int i19 = ddVar5.field_createTime;
                dd ddVar6 = ((g) obj2).f355358d;
                int i26 = ddVar6.field_createTime;
                return i19 == i26 ? o.j(ddVar6.field_id, ddVar5.field_id) : o.i(i26, i19);
            }
        });
        m2.j("Finder.MessageLoaderData", "increment size " + list.size(), null);
        if (!list.isEmpty()) {
            long j17 = this.f116357k;
            if (j17 > 0) {
                ListIterator listIterator = dataList.listIterator(dataList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else {
                        if (((g) listIterator.previous()).f355358d.field_id == j17) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    }
                }
                m2.j("Finder.MessageLoaderData", "unread index " + iNextIndex + ", dataList size " + dataList.size(), null);
                if (iNextIndex != -1) {
                    if (iNextIndex >= 0) {
                        int i19 = 0;
                        while (true) {
                            ((g) dataList.get(i19)).f355359e = false;
                            if (i19 == iNextIndex) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                    }
                    if (iNextIndex != c0.h(dataList)) {
                        ((g) dataList.get(iNextIndex)).f355359e = true;
                    }
                }
            }
        }
    }
}
