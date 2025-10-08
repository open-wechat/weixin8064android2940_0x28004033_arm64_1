package dj5;

import cj5.p0;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.Map;
import ph5.c1;
import qi5.w;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a */
    public static final f f212050a = new f();

    /* renamed from: b */
    public static final sj5.g f212051b = sj5.g.k(StateEvent.Name.MESSAGE);

    /* renamed from: c */
    public static final sj5.g f212052c = sj5.g.k("allowedTargets");

    /* renamed from: d */
    public static final sj5.g f212053d = sj5.g.k("value");

    /* renamed from: e */
    public static final Map f212054e = c1.j(new oh5.l(w.f337550u, p0.f24325c), new oh5.l(w.f337553x, p0.f24326d), new oh5.l(w.f337554y, p0.f24328f));

    public final ui5.c a(sj5.c kotlinName, jj5.d annotationOwner, fj5.l c16) {
        jj5.a aVarA;
        kotlin.jvm.internal.o.g(kotlinName, "kotlinName");
        kotlin.jvm.internal.o.g(annotationOwner, "annotationOwner");
        kotlin.jvm.internal.o.g(c16, "c");
        if (kotlin.jvm.internal.o.b(kotlinName, w.f337543n)) {
            sj5.c DEPRECATED_ANNOTATION = p0.f24327e;
            kotlin.jvm.internal.o.f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            jj5.a aVarA2 = annotationOwner.a(DEPRECATED_ANNOTATION);
            if (aVarA2 != null || annotationOwner.b()) {
                return new j(aVarA2, c16);
            }
        }
        sj5.c cVar = (sj5.c) f212054e.get(kotlinName);
        if (cVar == null || (aVarA = annotationOwner.a(cVar)) == null) {
            return null;
        }
        return f212050a.b(aVarA, c16, false);
    }

    public final ui5.c b(jj5.a annotation, fj5.l c16, boolean z16) {
        kotlin.jvm.internal.o.g(annotation, "annotation");
        kotlin.jvm.internal.o.g(c16, "c");
        sj5.b bVarA = zi5.i.a(ci5.a.b(ci5.a.a(((zi5.j) annotation).f445129a)));
        if (kotlin.jvm.internal.o.b(bVarA, sj5.b.l(p0.f24325c))) {
            return new r(annotation, c16);
        }
        if (kotlin.jvm.internal.o.b(bVarA, sj5.b.l(p0.f24326d))) {
            return new p(annotation, c16);
        }
        if (kotlin.jvm.internal.o.b(bVarA, sj5.b.l(p0.f24328f))) {
            return new e(c16, annotation, w.f337554y);
        }
        if (kotlin.jvm.internal.o.b(bVarA, sj5.b.l(p0.f24327e))) {
            return null;
        }
        return new gj5.k(c16, annotation, z16);
    }
}
