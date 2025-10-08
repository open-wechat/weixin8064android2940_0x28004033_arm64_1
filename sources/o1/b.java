package o1;

import java.util.Iterator;
import l1.g;
import n1.d;
import ph5.o;

/* loaded from: classes12.dex */
public final class b extends o implements g {

    /* renamed from: g, reason: collision with root package name */
    public static final b f315885g;

    /* renamed from: d, reason: collision with root package name */
    public final Object f315886d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f315887e;

    /* renamed from: f, reason: collision with root package name */
    public final d f315888f;

    static {
        p1.b bVar = p1.b.f323641a;
        f315885g = new b(bVar, bVar, d.f308068f);
    }

    public b(Object obj, Object obj2, d hashMap) {
        kotlin.jvm.internal.o.g(hashMap, "hashMap");
        this.f315886d = obj;
        this.f315887e = obj2;
        this.f315888f = hashMap;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f315888f.containsKey(obj);
    }

    @Override // ph5.b
    public int d() {
        d dVar = this.f315888f;
        dVar.getClass();
        return dVar.f308070e;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new c(this.f315886d, this.f315888f);
    }
}
