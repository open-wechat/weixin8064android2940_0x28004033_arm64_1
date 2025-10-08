package s72;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f353082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x6 f353083e;

    public k6(List list, x6 x6Var) {
        this.f353082d = list;
        this.f353083e = x6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        List list = this.f353082d;
        int size = list.size();
        x6 x6Var = this.f353083e;
        if (size == ((LinkedList) x6Var.f353484e).size()) {
            Iterator it = list.iterator();
            z16 = true;
            while (it.hasNext()) {
                if (!((LinkedList) x6Var.f353484e).contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                    z16 = false;
                }
            }
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "enableCmdIds old: " + x6Var.e(x6Var.f353484e) + " new:" + x6Var.e(list) + ' ' + x6Var.c(), null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (!((LinkedList) x6Var.f353484e).contains(Integer.valueOf(iIntValue))) {
                arrayList.add(obj);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            x6Var.f(((Number) it5.next()).intValue(), false, true);
        }
        List list2 = x6Var.f353484e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!list.contains(Integer.valueOf(((Number) obj2).intValue()))) {
                arrayList2.add(obj2);
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            x6Var.f(((Number) it6.next()).intValue(), true, false);
        }
        ((LinkedList) x6Var.f353484e).clear();
        ((LinkedList) x6Var.f353484e).addAll(list);
        x6.b(x6Var);
    }
}
