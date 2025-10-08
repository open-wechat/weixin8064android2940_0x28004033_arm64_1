package gk5;

import java.util.Set;
import ph5.o1;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public static final Set f247991c = o1.a(sj5.b.l(qi5.w.f337532d.h()));

    /* renamed from: a, reason: collision with root package name */
    public final q f247992a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f247993b;

    public m(q components) {
        kotlin.jvm.internal.o.g(components, "components");
        this.f247992a = components;
        this.f247993b = ((jk5.u) components.f248008a).d(new l(this));
    }

    public final ti5.g a(sj5.b classId, i iVar) {
        kotlin.jvm.internal.o.g(classId, "classId");
        return (ti5.g) ((jk5.q) this.f247993b).invoke(new k(classId, iVar));
    }
}
