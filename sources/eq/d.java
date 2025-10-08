package eq;

import com.tencent.mm.plugin.report.service.g0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class d extends a {

    /* renamed from: f, reason: collision with root package name */
    public final g f223041f;

    /* renamed from: g, reason: collision with root package name */
    public final i f223042g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f223043h;

    public d(c65.b bVar) {
        super(bVar);
        this.f223041f = new g();
        this.f223042g = new i(bVar);
        this.f223043h = new LinkedList();
    }

    public static final void a(d dVar, List list, List list2) {
        boolean z16;
        dVar.getClass();
        int size = list2.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (list.size() >= 100) {
                g0.INSTANCE.B(1418L, 25, 1L);
                return;
            }
            p pVar = (p) list2.get(i16);
            if (list.isEmpty()) {
                z16 = true;
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!(!kotlin.jvm.internal.o.b(((p) it.next()).f223064a.getMd5(), pVar.f223064a.getMd5()))) {
                        z16 = false;
                        break;
                    }
                }
                z16 = true;
            }
            if (z16) {
                pVar.f223065b.f223063d = list.size() + 1;
                list.add(list2.get(i16));
            }
        }
    }
}
