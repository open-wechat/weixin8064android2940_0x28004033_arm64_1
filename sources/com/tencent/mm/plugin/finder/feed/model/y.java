package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.storage.ld0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public long f102599a;

    /* renamed from: b, reason: collision with root package name */
    public long f102600b;

    /* renamed from: c, reason: collision with root package name */
    public sf2.z0 f102601c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f102602d = new ArrayList();

    public final int a(sf2.y0 item) {
        int i16;
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentLoader", "addItem " + item.getItemId(), null);
        long jY0 = item.f355659d.y0();
        ArrayList arrayList = this.f102602d;
        if (jY0 == 0) {
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if (((sf2.y0) it.next()).f355659d.field_localCommentId == item.f355659d.field_localCommentId) {
                    break;
                }
                i16++;
            }
            i16 = -1;
        } else {
            Iterator it5 = arrayList.iterator();
            i16 = 0;
            while (it5.hasNext()) {
                if (((sf2.y0) it5.next()).f355659d.y0() == item.f355659d.y0()) {
                    break;
                }
                i16++;
            }
            i16 = -1;
        }
        if (i16 >= 0) {
            arrayList.set(i16, item);
            return i16;
        }
        if (item.f355659d.d1() != 0) {
            int iG = g(item.f355659d.d1(), true);
            arrayList.add(iG, item);
            return iG;
        }
        int size = arrayList.size();
        ld0 ld0Var = item.f355659d;
        if (ld0Var.field_state == -1 || ld0Var.Z || j42.x.c(ld0Var.I0())) {
            size = this.f102601c != null ? 1 : 0;
        }
        arrayList.add(size, item);
        return size;
    }

    public final void b(List itemList, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        List listD = d(itemList);
        int size = itemList.size() - ((ArrayList) listD).size();
        StringBuilder sb6 = new StringBuilder("reduce size: ");
        sb6.append(size);
        sb6.append(", data size: ");
        ArrayList arrayList = this.f102602d;
        sb6.append(arrayList.size());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentLoader", sb6.toString(), null);
        if (z16) {
            arrayList.addAll(this.f102601c == null ? 0 : 1, listD);
        } else if (z17) {
            arrayList.addAll(arrayList.size(), listD);
        }
    }

    public final oh5.l c(long j16) {
        ArrayList arrayList = this.f102602d;
        ArrayList arrayList2 = new ArrayList();
        int i16 = -1;
        int i17 = 0;
        for (Object obj : arrayList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.y0 y0Var = (sf2.y0) obj;
            if (y0Var.f355659d.y0() == j16) {
                i16 = i17;
            }
            if (y0Var.f355659d.y0() == j16 || y0Var.f355659d.d1() == j16) {
                arrayList2.add(obj);
            }
            i17 = i18;
        }
        int size = arrayList2.size();
        arrayList.removeAll(arrayList2);
        return new oh5.l(Integer.valueOf(i16), Integer.valueOf(size));
    }

    public final List d(List list) {
        int i16;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sf2.y0 y0Var = (sf2.y0) it.next();
            ArrayList arrayList2 = this.f102602d;
            Iterator it5 = arrayList2.iterator();
            int i17 = 0;
            while (true) {
                i16 = -1;
                if (!it5.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (((sf2.y0) it5.next()).f355659d.y0() == y0Var.f355659d.y0()) {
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
                if (((sf2.y0) it6.next()).f355659d.y0() == y0Var.f355659d.y0()) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
            if (i17 >= 0) {
                arrayList2.set(i17, y0Var);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentLoader", "filter1:" + y0Var.f355659d.y0() + ", " + y0Var.f355659d.getClientId(), null);
            } else if (i16 >= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentLoader", "filter2:" + y0Var.f355659d.y0(), null);
            } else {
                arrayList.add(y0Var);
            }
        }
        return arrayList;
    }

    public final int e(long j16) {
        Iterator it = this.f102602d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((sf2.y0) it.next()).f355659d.y0() == j16) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    public final sf2.y0 f(int i16) {
        Object obj = this.f102602d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (sf2.y0) obj;
    }

    public final int g(long j16, boolean z16) {
        int iNextIndex;
        ArrayList arrayList = this.f102602d;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((sf2.y0) it.next()).f355659d.y0() == j16) {
                break;
            }
            i16++;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (((sf2.y0) listIterator.previous()).f355659d.d1() == j16) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        return (z16 && iNextIndex >= 0) ? iNextIndex + 1 : i16 + 1;
    }

    public final int h() {
        return this.f102602d.size();
    }

    public final boolean i(sf2.y0 comment1, sf2.y0 comment2) {
        kotlin.jvm.internal.o.g(comment1, "comment1");
        kotlin.jvm.internal.o.g(comment2, "comment2");
        return comment1.f355659d.d1() != 0 && comment1.f355659d.d1() == comment2.f355659d.d1();
    }
}
