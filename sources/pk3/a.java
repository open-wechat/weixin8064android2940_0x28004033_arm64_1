package pk3;

import gj4.i;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.q;
import ph5.c0;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f327989d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = i.f247392a;
        List<jj4.a> listI = c0.i(c.f327991d, e.f327993d, d.f327992d);
        HashMap map = new HashMap();
        for (jj4.a aVar : listI) {
            map.put(aVar.c(), aVar);
        }
        return map;
    }
}
