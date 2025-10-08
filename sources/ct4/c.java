package ct4;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f205952d;

    /* renamed from: e */
    public final /* synthetic */ ft4.b f205953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, ft4.b bVar) {
        super(0);
        this.f205952d = fVar;
        this.f205953e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        ConcurrentHashMap concurrentHashMap = f.f205963c;
        f fVar = this.f205952d;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) concurrentHashMap.get(fVar.i());
        if (copyOnWriteArrayList != null) {
            if (!copyOnWriteArrayList.isEmpty()) {
                concurrentHashMap.put(fVar.i(), new CopyOnWriteArrayList());
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    f fVar2 = (f) ((WeakReference) it.next()).get();
                    if (fVar2 != null) {
                        z zVar = (z) ((v) this.f205953e).f206002b.c();
                        r rVar = fVar2.f206001a;
                        rVar.e(-1, zVar);
                        rVar.c();
                    }
                }
            }
            fVar.i();
            copyOnWriteArrayList.size();
        }
        return oh5.f0.f319900a;
    }
}
