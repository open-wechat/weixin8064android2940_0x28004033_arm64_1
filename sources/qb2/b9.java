package qb2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class b9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f334201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f334202e;

    public b9(List list, p9 p9Var) {
        this.f334201d = list;
        this.f334202e = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        List list = this.f334201d;
        int size = list.size();
        p9 p9Var = this.f334202e;
        if (size == ((LinkedList) p9Var.f334790e).size()) {
            Iterator it = list.iterator();
            z16 = true;
            while (it.hasNext()) {
                if (!((LinkedList) p9Var.f334790e).contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                    z16 = false;
                }
            }
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "enableCmdIds old: " + p9Var.d(p9Var.f334790e) + " new:" + p9Var.d(list) + ' ' + p9Var.c(), null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (!((LinkedList) p9Var.f334790e).contains(Integer.valueOf(iIntValue))) {
                arrayList.add(obj);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            p9Var.g(((Number) it5.next()).intValue(), false, true);
        }
        List list2 = p9Var.f334790e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!list.contains(Integer.valueOf(((Number) obj2).intValue()))) {
                arrayList2.add(obj2);
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            p9Var.g(((Number) it6.next()).intValue(), true, false);
        }
        ((LinkedList) p9Var.f334790e).clear();
        ((LinkedList) p9Var.f334790e).addAll(list);
        p9.b(p9Var);
    }
}
