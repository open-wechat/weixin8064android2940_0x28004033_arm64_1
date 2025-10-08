package t42;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class n2 {

    /* renamed from: b, reason: collision with root package name */
    public static final m2 f361110b = new m2(null);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f361111c = oh5.h.a(l2.f361062d);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue f361112a = new ConcurrentLinkedQueue();

    public n2() {
        new ConcurrentHashMap();
    }

    public final void a(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FinderObjectDesc objectDesc = ((FinderItem) it.next()).getFeedObject().getObjectDesc();
            if (objectDesc != null) {
                objectDesc.getDescription();
            }
        }
        Iterator it5 = this.f361112a.iterator();
        if (it5.hasNext()) {
            s.e.a(it5.next());
            kotlin.jvm.internal.o.d(null);
            throw null;
        }
    }
}
