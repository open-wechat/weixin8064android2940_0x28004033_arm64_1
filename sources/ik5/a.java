package ik5;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class a implements ui5.k {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f270695e = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(a.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* renamed from: d, reason: collision with root package name */
    public final jk5.x f270696d;

    public a(jk5.c0 storageManager, di5.a compute) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(compute, "compute");
        this.f270696d = ((jk5.u) storageManager).b(compute);
    }

    @Override // ui5.k
    public boolean A(sj5.c cVar) {
        return ui5.j.b(this, cVar);
    }

    @Override // ui5.k
    public ui5.c a(sj5.c cVar) {
        return ui5.j.a(this, cVar);
    }

    @Override // ui5.k
    public boolean isEmpty() {
        return ((List) jk5.b0.a(this.f270696d, this, f270695e[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return ((List) jk5.b0.a(this.f270696d, this, f270695e[0])).iterator();
    }
}
