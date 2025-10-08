package si5;

import java.util.Collection;
import kotlin.jvm.internal.i0;
import ph5.o1;
import ph5.r0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class i implements vi5.c {

    /* renamed from: g */
    public static final sj5.g f356707g;

    /* renamed from: h */
    public static final sj5.b f356708h;

    /* renamed from: a */
    public final v0 f356709a;

    /* renamed from: b */
    public final di5.l f356710b;

    /* renamed from: c */
    public final jk5.x f356711c;

    /* renamed from: e */
    public static final /* synthetic */ ki5.v[] f356705e = {i0.e(new kotlin.jvm.internal.a0(i0.a(i.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};

    /* renamed from: d */
    public static final g f356704d = new g(null);

    /* renamed from: f */
    public static final sj5.c f356706f = qi5.x.f337566k;

    static {
        sj5.e eVar = qi5.w.f337532d;
        sj5.g gVarG = eVar.g();
        kotlin.jvm.internal.o.f(gVarG, "shortName(...)");
        f356707g = gVarG;
        f356708h = sj5.b.l(eVar.h());
    }

    public i(jk5.c0 storageManager, v0 moduleDescriptor, di5.l computeContainingDeclaration, int i16, kotlin.jvm.internal.i iVar) {
        computeContainingDeclaration = (i16 & 4) != 0 ? f.f356701d : computeContainingDeclaration;
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.o.g(computeContainingDeclaration, "computeContainingDeclaration");
        this.f356709a = moduleDescriptor;
        this.f356710b = computeContainingDeclaration;
        this.f356711c = ((jk5.u) storageManager).b(new h(this, storageManager));
    }

    @Override // vi5.c
    public Collection a(sj5.c packageFqName) {
        kotlin.jvm.internal.o.g(packageFqName, "packageFqName");
        return kotlin.jvm.internal.o.b(packageFqName, f356706f) ? o1.a((wi5.t) jk5.b0.a(this.f356711c, this, f356705e[0])) : r0.f327433d;
    }

    @Override // vi5.c
    public boolean b(sj5.c packageFqName, sj5.g name) {
        kotlin.jvm.internal.o.g(packageFqName, "packageFqName");
        kotlin.jvm.internal.o.g(name, "name");
        return kotlin.jvm.internal.o.b(name, f356707g) && kotlin.jvm.internal.o.b(packageFqName, f356706f);
    }

    @Override // vi5.c
    public ti5.g c(sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        if (kotlin.jvm.internal.o.b(classId, f356708h)) {
            return (wi5.t) jk5.b0.a(this.f356711c, this, f356705e[0]);
        }
        return null;
    }
}
