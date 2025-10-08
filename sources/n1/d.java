package n1;

/* loaded from: classes12.dex */
public final class d extends ph5.j implements l1.f {

    /* renamed from: f, reason: collision with root package name */
    public static final d f308068f = new d(u.f308093e, 0);

    /* renamed from: d, reason: collision with root package name */
    public final u f308069d;

    /* renamed from: e, reason: collision with root package name */
    public final int f308070e;

    public d(u node, int i16) {
        kotlin.jvm.internal.o.g(node, "node");
        this.f308069d = node;
        this.f308070e = i16;
    }

    public d b(Object obj, Object obj2) {
        t tVarU = this.f308069d.u(obj != null ? obj.hashCode() : 0, obj, obj2, 0);
        return tVarU == null ? this : new d(tVarU.f308091a, this.f308070e + tVarU.f308092b);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f308069d.d(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f308069d.g(obj != null ? obj.hashCode() : 0, obj, 0);
    }
}
