package lj5;

import java.util.List;
import ti5.x1;

/* loaded from: classes14.dex */
public final class t extends g {

    /* renamed from: d */
    public final ti5.v0 f298479d;

    /* renamed from: e */
    public final ti5.c1 f298480e;

    /* renamed from: f */
    public final gk5.g f298481f;

    /* renamed from: g */
    public rj5.g f298482g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ti5.v0 module, ti5.c1 notFoundClasses, jk5.c0 storageManager, k0 kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(kotlinClassFinder, "kotlinClassFinder");
        this.f298479d = module;
        this.f298480e = notFoundClasses;
        this.f298481f = new gk5.g(module, notFoundClasses);
        this.f298482g = rj5.g.f346667g;
    }

    public static final yj5.g u(t tVar, sj5.g gVar, Object obj) {
        yj5.g gVarB = yj5.i.f437459a.b(obj, tVar.f298479d);
        if (gVarB != null) {
            return gVarB;
        }
        String message = "Unsupported annotation argument: " + gVar;
        kotlin.jvm.internal.o.g(message, "message");
        return new yj5.l(message);
    }

    @Override // lj5.l
    public m0 q(sj5.b annotationClassId, x1 source, List result) {
        kotlin.jvm.internal.o.g(annotationClassId, "annotationClassId");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(result, "result");
        return new s(this, ti5.l0.c(this.f298479d, annotationClassId, this.f298480e), annotationClassId, result, source);
    }
}
