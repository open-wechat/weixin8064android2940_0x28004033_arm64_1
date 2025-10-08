package ev4;

import android.os.Looper;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f224286a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Queue f224287b = new ArrayDeque();

    public synchronized Object a(Looper looper) {
        return ((ArrayDeque) this.f224287b).size() != 0 ? ((ArrayDeque) this.f224287b).poll() : null;
    }

    public synchronized void b(Looper looper) {
        if (this.f224286a.containsKey(looper)) {
            LinkedList linkedList = (LinkedList) this.f224286a.remove(looper);
            if (((ArrayDeque) this.f224287b).size() < 40) {
                ((ArrayDeque) this.f224287b).addAll(linkedList);
            }
        }
    }

    public synchronized void c(Looper looper, Object obj) {
        LinkedList linkedList;
        if (this.f224286a.containsKey(looper)) {
            linkedList = (LinkedList) this.f224286a.get(looper);
        } else {
            linkedList = new LinkedList();
            this.f224286a.put(looper, linkedList);
        }
        if (linkedList.size() < 20) {
            linkedList.add(obj);
        }
    }
}
