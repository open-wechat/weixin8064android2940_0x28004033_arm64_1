package com.tencent.mm.plugin.finder.uniComments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes2.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f122566a = new ArrayList();

    public final int a(fm2.d item, boolean z16) {
        int i16;
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentLoader", "addItem " + item.getItemId() + ", sort:" + z16, null);
        long jY0 = item.f231773d.y0();
        int i17 = -1;
        ArrayList arrayList = this.f122566a;
        if (jY0 == 0) {
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if (((fm2.d) it.next()).f231773d.field_localCommentId == item.f231773d.field_localCommentId) {
                    i17 = i16;
                    break;
                }
                i16++;
            }
        } else {
            Iterator it5 = arrayList.iterator();
            i16 = 0;
            while (it5.hasNext()) {
                if (((fm2.d) it5.next()).f231773d.y0() == item.f231773d.y0()) {
                    i17 = i16;
                    break;
                }
                i16++;
            }
        }
        if (i17 >= 0) {
            arrayList.set(i17, item);
            return i17;
        }
        if (item.f231773d.J0() == 0) {
            arrayList.add(item);
            return arrayList.size() - 1;
        }
        int iD = d(item.f231773d.J0(), true);
        arrayList.add(iD, item);
        return iD;
    }

    public final void b(List itemList, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        List listC = c(itemList);
        int size = itemList.size() - ((ArrayList) listC).size();
        StringBuilder sb6 = new StringBuilder("reduce size: ");
        sb6.append(size);
        sb6.append(", data size: ");
        ArrayList arrayList = this.f122566a;
        sb6.append(arrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentLoader", sb6.toString(), null);
        if (z16) {
            arrayList.addAll(0, listC);
        } else if (z17) {
            arrayList.addAll(arrayList.size(), listC);
        }
    }

    public final List c(List list) {
        int i16;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fm2.d dVar = (fm2.d) it.next();
            ArrayList arrayList2 = this.f122566a;
            Iterator it5 = arrayList2.iterator();
            int i17 = 0;
            while (true) {
                i16 = -1;
                if (!it5.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (((fm2.d) it5.next()).f231773d.y0() == dVar.f231773d.y0()) {
                    break;
                }
                i17++;
            }
            Iterator it6 = arrayList.iterator();
            int i18 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                if (((fm2.d) it6.next()).f231773d.y0() == dVar.f231773d.y0()) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
            if (i17 >= 0) {
                arrayList2.set(i17, dVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentLoader", "filter1:" + dVar.f231773d.y0() + ", " + dVar.f231773d.getClientId(), null);
            } else if (i16 >= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentLoader", "filter2:" + dVar.f231773d.y0(), null);
            } else {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public final int d(long j16, boolean z16) {
        int iNextIndex;
        ArrayList arrayList = this.f122566a;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((fm2.d) it.next()).f231773d.y0() == j16) {
                break;
            }
            i16++;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (((fm2.d) listIterator.previous()).f231773d.J0() == j16) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        return (z16 && iNextIndex >= 0) ? iNextIndex + 1 : i16 + 1;
    }

    public final int e() {
        return this.f122566a.size();
    }

    public final boolean f(fm2.d comment1, fm2.d comment2) {
        kotlin.jvm.internal.o.g(comment1, "comment1");
        kotlin.jvm.internal.o.g(comment2, "comment2");
        return comment1.f231773d.J0() != 0 && comment1.f231773d.J0() == comment2.f231773d.J0();
    }
}
