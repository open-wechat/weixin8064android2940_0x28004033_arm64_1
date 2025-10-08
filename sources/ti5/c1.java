package ti5;

import java.util.List;

/* loaded from: classes14.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final jk5.c0 f364858a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f364859b;

    /* renamed from: c, reason: collision with root package name */
    public final jk5.v f364860c;

    /* renamed from: d, reason: collision with root package name */
    public final jk5.v f364861d;

    public c1(jk5.c0 storageManager, v0 module) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(module, "module");
        this.f364858a = storageManager;
        this.f364859b = module;
        this.f364860c = ((jk5.u) storageManager).c(new b1(this));
        this.f364861d = ((jk5.u) storageManager).c(new a1(this));
    }

    public final g a(sj5.b classId, List typeParametersCount) {
        kotlin.jvm.internal.o.g(classId, "classId");
        kotlin.jvm.internal.o.g(typeParametersCount, "typeParametersCount");
        return (g) ((jk5.r) this.f364861d).invoke(new y0(classId, typeParametersCount));
    }
}
