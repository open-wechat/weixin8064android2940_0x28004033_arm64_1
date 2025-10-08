package dk5;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.i0;
import ph5.p0;
import ti5.o1;
import ti5.v1;

/* loaded from: classes14.dex */
public abstract class l extends t {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f212248d = {i0.e(new kotlin.jvm.internal.a0(i0.a(l.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* renamed from: b, reason: collision with root package name */
    public final ti5.g f212249b;

    /* renamed from: c, reason: collision with root package name */
    public final jk5.x f212250c;

    public l(jk5.c0 storageManager, ti5.g containingClass) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(containingClass, "containingClass");
        this.f212249b = containingClass;
        this.f212250c = ((jk5.u) storageManager).b(new j(this));
    }

    @Override // dk5.t, dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        List list = (List) jk5.b0.a(this.f212250c, this, f212248d[0]);
        if (list.isEmpty()) {
            return p0.f327427d;
        }
        tk5.q qVar = new tk5.q();
        for (Object obj : list) {
            if ((obj instanceof v1) && kotlin.jvm.internal.o.b(((wi5.v) ((v1) obj)).getName(), name)) {
                qVar.add(obj);
            }
        }
        return qVar;
    }

    @Override // dk5.t, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        List list = (List) jk5.b0.a(this.f212250c, this, f212248d[0]);
        if (list.isEmpty()) {
            return p0.f327427d;
        }
        tk5.q qVar = new tk5.q();
        for (Object obj : list) {
            if ((obj instanceof o1) && kotlin.jvm.internal.o.b(((o1) obj).getName(), name)) {
                qVar.add(obj);
            }
        }
        return qVar;
    }

    @Override // dk5.t, dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return !kindFilter.a(i.f212237n.f212244b) ? p0.f327427d : (List) jk5.b0.a(this.f212250c, this, f212248d[0]);
    }

    public abstract List h();
}
