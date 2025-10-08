package kk5;

import java.util.ArrayDeque;
import java.util.Set;

/* loaded from: classes14.dex */
public class b2 {

    /* renamed from: a */
    public final boolean f291120a;

    /* renamed from: b */
    public final boolean f291121b;

    /* renamed from: c */
    public final nk5.o f291122c;

    /* renamed from: d */
    public final m f291123d;

    /* renamed from: e */
    public final n f291124e;

    /* renamed from: f */
    public int f291125f;

    /* renamed from: g */
    public ArrayDeque f291126g;

    /* renamed from: h */
    public Set f291127h;

    public b2(boolean z16, boolean z17, boolean z18, nk5.o typeSystemContext, m kotlinTypePreparator, n kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.o.g(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f291120a = z16;
        this.f291121b = z17;
        this.f291122c = typeSystemContext;
        this.f291123d = kotlinTypePreparator;
        this.f291124e = kotlinTypeRefiner;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f291126g;
        kotlin.jvm.internal.o.d(arrayDeque);
        arrayDeque.clear();
        Set set = this.f291127h;
        kotlin.jvm.internal.o.d(set);
        ((tk5.u) set).clear();
    }

    public boolean b(nk5.i subType, nk5.i superType) {
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(superType, "superType");
        return true;
    }

    public final void c() {
        if (this.f291126g == null) {
            this.f291126g = new ArrayDeque(4);
        }
        if (this.f291127h == null) {
            this.f291127h = tk5.u.f365346f.a();
        }
    }

    public final nk5.i d(nk5.i type) {
        kotlin.jvm.internal.o.g(type, "type");
        return ((lk5.j) this.f291123d).a(type);
    }

    public final nk5.i e(nk5.i type) {
        kotlin.jvm.internal.o.g(type, "type");
        ((lk5.k) this.f291124e).getClass();
        return (o0) type;
    }
}
