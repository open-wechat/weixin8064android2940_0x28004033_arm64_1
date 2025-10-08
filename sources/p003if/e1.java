package p003if;

import af.f;
import l61.e;
import l61.j;
import l61.k;
import t81.g1;

/* loaded from: classes8.dex */
public class e1 extends f {

    /* renamed from: c, reason: collision with root package name */
    public static final k f269641c = new c1();

    /* renamed from: d, reason: collision with root package name */
    public static final e f269642d = new d1();

    /* renamed from: b, reason: collision with root package name */
    public final j f269643b;

    public e1(f fVar) {
        super(fVar);
        this.f269643b = new g1(fVar);
    }

    @Override // af.x
    public e a() {
        return f269642d;
    }

    @Override // af.x
    public k b() {
        return f269641c;
    }

    @Override // af.x
    public j c() {
        return this.f269643b;
    }
}
