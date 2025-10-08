package com.tencent.mm.plugin.finder.uniComments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes2.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f122584a = new ArrayList();

    public final int a(fm2.i item, boolean z16) {
        int i16;
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.FinderCommentLoader", "addItem " + item.getItemId() + ", sort:" + z16, null);
        long jY0 = item.f231789d.y0();
        int i17 = -1;
        int size = 0;
        ArrayList arrayList = this.f122584a;
        if (jY0 == 0) {
            Iterator it = arrayList.iterator();
            i16 = 0;
            while (it.hasNext()) {
                if (((fm2.i) it.next()).f231789d.field_localCommentId == item.f231789d.field_localCommentId) {
                    break;
                }
                i16++;
            }
            i16 = -1;
        } else {
            Iterator it5 = arrayList.iterator();
            i16 = 0;
            while (it5.hasNext()) {
                if (((fm2.i) it5.next()).f231789d.y0() == item.f231789d.y0()) {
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
        if (item.f231789d.Q0() != 0) {
            int iE = e(item.f231789d.Q0(), true);
            arrayList.add(iE, item);
            return iE;
        }
        int size2 = arrayList.size();
        fm2.c cVar = item.f231789d;
        if (cVar.field_state != -1 && cVar.F0() != 0) {
            if (z16) {
                Iterator it6 = arrayList.iterator();
                int i18 = 0;
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    if (((fm2.i) it6.next()).f231789d.F0() <= item.f231789d.F0()) {
                        i17 = i18;
                        break;
                    }
                    i18++;
                }
                size = i17 < 0 ? arrayList.size() : i17;
            } else {
                size = size2;
            }
        }
        arrayList.add(size, item);
        return size;
    }

    public final void b(List itemList, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        List listC = c(itemList);
        ArrayList arrayList = (ArrayList) listC;
        if (arrayList.size() > 1) {
            ph5.g0.t(listC, new n4());
        }
        int size = itemList.size() - arrayList.size();
        StringBuilder sb6 = new StringBuilder("reduce size: ");
        sb6.append(size);
        sb6.append(", data size: ");
        ArrayList arrayList2 = this.f122584a;
        sb6.append(arrayList2.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.FinderCommentLoader", sb6.toString(), null);
        if (z16) {
            arrayList2.addAll(0, listC);
        } else if (z17) {
            arrayList2.addAll(arrayList2.size(), listC);
        }
    }

    public final List c(List list) {
        int i16;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fm2.i iVar = (fm2.i) it.next();
            ArrayList arrayList2 = this.f122584a;
            Iterator it5 = arrayList2.iterator();
            int i17 = 0;
            while (true) {
                i16 = -1;
                if (!it5.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (((fm2.i) it5.next()).f231789d.y0() == iVar.f231789d.y0()) {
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
                if (((fm2.i) it6.next()).f231789d.y0() == iVar.f231789d.y0()) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
            if (i17 >= 0) {
                arrayList2.set(i17, iVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.FinderCommentLoader", "filter1:" + iVar.f231789d.y0() + ", " + iVar.f231789d.getClientId(), null);
            } else if (i16 >= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.FinderCommentLoader", "filter2:" + iVar.f231789d.y0(), null);
            } else {
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }

    public final fm2.i d(int i16) {
        Object obj = this.f122584a.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (fm2.i) obj;
    }

    public final int e(long j16, boolean z16) {
        int iNextIndex;
        ArrayList arrayList = this.f122584a;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((fm2.i) it.next()).f231789d.y0() == j16) {
                break;
            }
            i16++;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (((fm2.i) listIterator.previous()).f231789d.Q0() == j16) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        return (z16 && iNextIndex >= 0) ? iNextIndex + 1 : i16 + 1;
    }

    public final int f() {
        return this.f122584a.size();
    }

    public final boolean g(fm2.i comment1, fm2.i comment2) {
        kotlin.jvm.internal.o.g(comment1, "comment1");
        kotlin.jvm.internal.o.g(comment2, "comment2");
        return comment1.f231789d.Q0() != 0 && comment1.f231789d.Q0() == comment2.f231789d.Q0();
    }
}
