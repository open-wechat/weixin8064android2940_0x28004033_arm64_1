package sw0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import rd5.t0;

/* loaded from: classes13.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a f359405d;

    /* renamed from: e */
    public final /* synthetic */ tw0.b f359406e;

    public n(a aVar, tw0.b bVar) {
        this.f359405d = aVar;
        this.f359406e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strValueOf = String.valueOf(this.f359405d.hashCode());
        o oVar = o.f359407a;
        HashMap map = o.f359408b;
        String str = (String) map.get(strValueOf);
        if (str == null) {
            str = "SubscribeMsgTask" + strValueOf;
            map.put(strValueOf, str);
        }
        tw0.b bVar = this.f359406e;
        bVar.hashCode();
        boolean z16 = bVar.f367408c;
        HashMap map2 = o.f359409c;
        if (z16 && bVar.f367407b) {
            List<tw0.b> list = (List) map2.get(bVar.b());
            if (list != null) {
                list.size();
            }
            if (list != null) {
                for (tw0.b bVar2 : list) {
                    bVar2.hashCode();
                    bVar2.a();
                }
            }
            if (list != null) {
                list.clear();
            }
        }
        List arrayList = (List) map2.get(bVar.b());
        if (arrayList == null || arrayList.isEmpty()) {
            arrayList = new ArrayList();
        }
        if (arrayList != null) {
            arrayList.add(bVar);
        }
        String strB = bVar.b();
        kotlin.jvm.internal.o.d(arrayList);
        map2.put(strB, arrayList);
        o.f359410d.put(Long.valueOf(bVar.hashCode()), bVar);
        ((t0) t0.f344539d).h(new m(this.f359406e), str);
    }
}
