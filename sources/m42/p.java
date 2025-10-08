package m42;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f302370d;

    public p(q qVar) {
        this.f302370d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        q qVar = this.f302370d;
        qVar.e(concurrentHashMap, linkedList, linkedList2);
        int i16 = 0;
        if (!concurrentHashMap.isEmpty()) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            int i17 = 0;
            while (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) it.next()).getValue()).intValue();
                l[] lVarArr = l.f302355d;
                if (iIntValue == 1) {
                    i17++;
                }
            }
            i16 = i17;
        }
        qVar.f302379g = i16;
        concurrentHashMap.forEach(new o(qVar));
        qVar.f302378f.clear();
        qVar.f302378f.addAll(linkedList);
        qVar.f302380h.clear();
        qVar.f302380h.addAll(linkedList2);
        m2.j(qVar.f302375c, "updateBusinessInfo businessCnt=" + qVar.f302379g + ",businessSeq=" + qVar.f302378f, null);
    }
}
