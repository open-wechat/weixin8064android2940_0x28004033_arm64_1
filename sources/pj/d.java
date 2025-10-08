package pj;

import dj.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import ph5.n0;

/* loaded from: classes7.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f327724d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        List list = c.f327723a;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ph5.h) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((b0) next).f211809e) {
                arrayList.add(next);
            }
        }
        return n0.Q0(arrayList);
    }
}
