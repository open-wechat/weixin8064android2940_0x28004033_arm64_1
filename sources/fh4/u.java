package fh4;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f229402a = new HashMap();

    public void a(b bVar) {
        Iterator it = bVar.a().iterator();
        while (it.hasNext()) {
            this.f229402a.put(Integer.valueOf(((Integer) it.next()).intValue()), bVar);
        }
    }
}
