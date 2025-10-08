package pi5;

import cj5.p0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ph5.c0;
import sj5.b;
import sj5.c;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f327720a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f327721b;

    static {
        List listI = c0.i(p0.f24323a, p0.f24330h, p0.f24331i, p0.f24325c, p0.f24326d, p0.f24328f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(b.l((c) it.next()));
        }
        f327720a = linkedHashSet;
        f327721b = b.l(p0.f24329g);
    }
}
