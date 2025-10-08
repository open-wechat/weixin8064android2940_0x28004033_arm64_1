package xg0;

import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f423321a = new ConcurrentHashMap();

    public synchronized void a(g gVar) {
        if (gVar != null) {
            CharSequence charSequence = gVar.f423351d;
            if (charSequence != null) {
                LinkedList linkedList = (LinkedList) this.f423321a.get(charSequence.toString());
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(gVar);
                this.f423321a.put(gVar.f423351d.toString(), linkedList);
            }
        }
    }
}
