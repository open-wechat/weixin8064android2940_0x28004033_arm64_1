package kh1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.p0;
import rd5.t0;

/* loaded from: classes7.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f289480d;

    public m(int i16) {
        this.f289480d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.l lVar;
        List listB = v.f289500a.b();
        t tVar = t.f289494d;
        List list = t.f289498h;
        boolean zIsEmpty = list.isEmpty();
        p0 p0Var = p0.f327427d;
        if (zIsEmpty) {
            lVar = new oh5.l(p0Var, new ArrayList(listB));
        } else {
            ArrayList arrayList = (ArrayList) listB;
            if (arrayList.isEmpty()) {
                lVar = new oh5.l(new ArrayList(list), p0Var);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!arrayList.contains((ih1.d) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!list.contains((ih1.d) next)) {
                        arrayList3.add(next);
                    }
                }
                lVar = new oh5.l(arrayList2, arrayList3);
            }
        }
        List list2 = (List) lVar.f319907d;
        List list3 = (List) lVar.f319908e;
        if (list2.isEmpty() && list3.isEmpty()) {
            t.f289494d.a(this.f289480d + 1);
            return;
        }
        m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "Found storage volumes changed: removed device(%s), added device(%s)", list2, list3);
        ((t0) t0.f344539d).B(new l(list3, list2));
        t.f289498h = listB;
    }
}
