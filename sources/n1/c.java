package n1;

import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public final class c extends b implements ei5.e {

    /* renamed from: f, reason: collision with root package name */
    public final i f308066f;

    /* renamed from: g, reason: collision with root package name */
    public Object f308067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i parentIterator, Object obj, Object obj2) {
        super(obj, obj2);
        kotlin.jvm.internal.o.g(parentIterator, "parentIterator");
        this.f308066f = parentIterator;
        this.f308067g = obj2;
    }

    @Override // n1.b, java.util.Map.Entry
    public Object getValue() {
        return this.f308067g;
    }

    @Override // n1.b, java.util.Map.Entry
    public Object setValue(Object obj) {
        Object obj2 = this.f308067g;
        this.f308067g = obj;
        g gVar = this.f308066f.f308085d;
        f fVar = gVar.f308080g;
        Object obj3 = this.f308064d;
        if (fVar.containsKey(obj3)) {
            boolean z16 = gVar.f308073f;
            if (!z16) {
                fVar.put(obj3, obj);
            } else {
                if (!z16) {
                    throw new NoSuchElementException();
                }
                v vVar = gVar.f308071d[gVar.f308072e];
                Object obj4 = vVar.f308098d[vVar.f308100f];
                fVar.put(obj3, obj);
                gVar.d(obj4 != null ? obj4.hashCode() : 0, fVar.f308076f, obj4, 0);
            }
            gVar.f308083m = fVar.f308078h;
        }
        return obj2;
    }
}
