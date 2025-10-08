package o35;

import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.v2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes2.dex */
public class b0 extends v2 {

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f316377c = new ConcurrentHashMap();

    @Override // androidx.recyclerview.widget.v2
    public void a() {
        this.f316377c.clear();
    }

    @Override // androidx.recyclerview.widget.v2
    public h3 b(int i16) {
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) this.f316377c.get(Integer.valueOf(i16));
        if (concurrentLinkedDeque != null) {
            return (h3) concurrentLinkedDeque.pollFirst();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.v2
    public void d(h3 h3Var) {
        Object objPutIfAbsent;
        if (h3Var != null) {
            ConcurrentHashMap concurrentHashMap = this.f316377c;
            Integer numValueOf = Integer.valueOf(h3Var.getItemViewType());
            Object concurrentLinkedDeque = concurrentHashMap.get(numValueOf);
            if (concurrentLinkedDeque == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (concurrentLinkedDeque = new ConcurrentLinkedDeque()))) != null) {
                concurrentLinkedDeque = objPutIfAbsent;
            }
            ((ConcurrentLinkedDeque) concurrentLinkedDeque).offerLast(h3Var);
        }
    }
}
