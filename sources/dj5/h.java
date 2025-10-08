package dj5;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph5.c1;
import ph5.d0;
import ph5.h0;
import ph5.r0;
import qi5.w;
import zi5.c0;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f212056a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f212057b = c1.j(new oh5.l("PACKAGE", EnumSet.noneOf(ui5.u.class)), new oh5.l("TYPE", EnumSet.of(ui5.u.f373320f, ui5.u.f373332u)), new oh5.l("ANNOTATION_TYPE", EnumSet.of(ui5.u.f373321g)), new oh5.l("TYPE_PARAMETER", EnumSet.of(ui5.u.f373322h)), new oh5.l("FIELD", EnumSet.of(ui5.u.f373324m)), new oh5.l("LOCAL_VARIABLE", EnumSet.of(ui5.u.f373325n)), new oh5.l("PARAMETER", EnumSet.of(ui5.u.f373326o)), new oh5.l("CONSTRUCTOR", EnumSet.of(ui5.u.f373327p)), new oh5.l("METHOD", EnumSet.of(ui5.u.f373328q, ui5.u.f373329r, ui5.u.f373330s)), new oh5.l("TYPE_USE", EnumSet.of(ui5.u.f373331t)));

    /* renamed from: c, reason: collision with root package name */
    public static final Map f212058c = c1.j(new oh5.l("RUNTIME", ui5.t.f373315d), new oh5.l("CLASS", ui5.t.f373316e), new oh5.l("SOURCE", ui5.t.f373317f));

    public final yj5.g a(List arguments) {
        kotlin.jvm.internal.o.g(arguments, "arguments");
        ArrayList arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof jj5.m) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f212057b.get(sj5.g.k(((c0) ((jj5.m) it.next())).f445112b.name()).h());
            if (iterable == null) {
                iterable = r0.f327433d;
            }
            h0.u(arrayList2, iterable);
        }
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList3.add(new yj5.k(sj5.b.l(w.f337551v), sj5.g.k(((ui5.u) it5.next()).name())));
        }
        return new yj5.b(arrayList3, g.f212055d);
    }
}
