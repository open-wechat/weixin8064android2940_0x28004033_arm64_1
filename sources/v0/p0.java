package v0;

import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class p0 implements d5 {

    /* renamed from: d */
    public Object f377558d;

    /* renamed from: e */
    public Object f377559e;

    /* renamed from: f */
    public final v2 f377560f;

    /* renamed from: g */
    public o f377561g;

    /* renamed from: h */
    public final j1.u2 f377562h;

    /* renamed from: i */
    public z1 f377563i;

    /* renamed from: m */
    public boolean f377564m;

    /* renamed from: n */
    public boolean f377565n;

    /* renamed from: o */
    public long f377566o;

    /* renamed from: p */
    public final /* synthetic */ v0 f377567p;

    public p0(v0 v0Var, Object obj, Object obj2, v2 typeConverter, o animationSpec) {
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        this.f377567p = v0Var;
        this.f377558d = obj;
        this.f377559e = obj2;
        this.f377560f = typeConverter;
        this.f377561g = animationSpec;
        this.f377562h = r4.c(obj, null, 2, null);
        this.f377563i = new z1(this.f377561g, typeConverter, this.f377558d, this.f377559e, null, 16, null);
    }

    @Override // j1.d5
    public Object getValue() {
        return this.f377562h.getValue();
    }
}
