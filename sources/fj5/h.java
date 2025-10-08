package fj5;

import java.util.Iterator;
import jk5.u;
import jk5.w;
import ph5.n0;
import vk5.d0;
import vk5.y;

/* loaded from: classes14.dex */
public final class h implements ui5.k {

    /* renamed from: d, reason: collision with root package name */
    public final l f229892d;

    /* renamed from: e, reason: collision with root package name */
    public final jj5.d f229893e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f229894f;

    /* renamed from: g, reason: collision with root package name */
    public final w f229895g;

    public h(l c16, jj5.d annotationOwner, boolean z16) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(annotationOwner, "annotationOwner");
        this.f229892d = c16;
        this.f229893e = annotationOwner;
        this.f229894f = z16;
        this.f229895g = ((u) c16.f229900a.f229866a).d(new g(this));
    }

    @Override // ui5.k
    public boolean A(sj5.c cVar) {
        return ui5.j.b(this, cVar);
    }

    @Override // ui5.k
    public ui5.c a(sj5.c fqName) {
        ui5.c cVar;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        jj5.d dVar = this.f229893e;
        jj5.a aVarA = dVar.a(fqName);
        return (aVarA == null || (cVar = (ui5.c) this.f229895g.invoke(aVarA)) == null) ? dj5.f.f212050a.a(fqName, dVar, this.f229892d) : cVar;
    }

    @Override // ui5.k
    public boolean isEmpty() {
        jj5.d dVar = this.f229893e;
        return dVar.getAnnotations().isEmpty() && !dVar.b();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        jj5.d dVar = this.f229893e;
        return new vk5.f((vk5.g) d0.i(d0.s(d0.n(n0.H(dVar.getAnnotations()), this.f229895g), dj5.f.f212050a.a(qi5.w.f337543n, dVar, this.f229892d)), y.f384155d));
    }

    public /* synthetic */ h(l lVar, jj5.d dVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(lVar, dVar, (i16 & 4) != 0 ? false : z16);
    }
}
