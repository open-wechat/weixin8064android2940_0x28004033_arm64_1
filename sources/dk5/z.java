package dk5;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.i0;
import ph5.n0;
import ti5.o1;
import ti5.v1;

/* loaded from: classes14.dex */
public final class z extends t {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f212260f = {i0.e(new kotlin.jvm.internal.a0(i0.a(z.class), "functions", "getFunctions()Ljava/util/List;")), i0.e(new kotlin.jvm.internal.a0(i0.a(z.class), "properties", "getProperties()Ljava/util/List;"))};

    /* renamed from: b, reason: collision with root package name */
    public final ti5.g f212261b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f212262c;

    /* renamed from: d, reason: collision with root package name */
    public final jk5.x f212263d;

    /* renamed from: e, reason: collision with root package name */
    public final jk5.x f212264e;

    public z(jk5.c0 storageManager, ti5.g containingClass, boolean z16) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(containingClass, "containingClass");
        this.f212261b = containingClass;
        this.f212262c = z16;
        containingClass.j();
        ti5.h hVar = ti5.h.f364884d;
        jk5.u uVar = (jk5.u) storageManager;
        this.f212263d = uVar.b(new x(this));
        this.f212264e = uVar.b(new y(this));
    }

    @Override // dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return null;
    }

    @Override // dk5.t, dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        List list = (List) jk5.b0.a(this.f212263d, this, f212260f[0]);
        tk5.q qVar = new tk5.q();
        for (Object obj : list) {
            if (kotlin.jvm.internal.o.b(((wi5.v) ((v1) obj)).getName(), name)) {
                qVar.add(obj);
            }
        }
        return qVar;
    }

    @Override // dk5.t, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        List list = (List) jk5.b0.a(this.f212264e, this, f212260f[1]);
        tk5.q qVar = new tk5.q();
        for (Object obj : list) {
            if (kotlin.jvm.internal.o.b(((o1) obj).getName(), name)) {
                qVar.add(obj);
            }
        }
        return qVar;
    }

    @Override // dk5.t, dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        jk5.x xVar = this.f212263d;
        ki5.v[] vVarArr = f212260f;
        return n0.r0((List) jk5.b0.a(xVar, this, vVarArr[0]), (List) jk5.b0.a(this.f212264e, this, vVarArr[1]));
    }
}
