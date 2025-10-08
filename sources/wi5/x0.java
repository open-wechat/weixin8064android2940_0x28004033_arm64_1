package wi5;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class x0 extends v implements ti5.v0 {

    /* renamed from: f */
    public final jk5.c0 f392443f;

    /* renamed from: g */
    public final qi5.o f392444g;

    /* renamed from: h */
    public final Map f392445h;

    /* renamed from: i */
    public final c1 f392446i;

    /* renamed from: m */
    public t0 f392447m;

    /* renamed from: n */
    public ti5.e1 f392448n;

    /* renamed from: o */
    public final boolean f392449o;

    /* renamed from: p */
    public final jk5.v f392450p;

    /* renamed from: q */
    public final oh5.g f392451q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(sj5.g moduleName, jk5.c0 storageManager, qi5.o builtIns, tj5.a aVar, Map capabilities, sj5.g gVar, int i16, kotlin.jvm.internal.i iVar) {
        super(ui5.i.f373303a, moduleName);
        capabilities = (i16 & 16) != 0 ? ph5.q0.f327432d : capabilities;
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(builtIns, "builtIns");
        kotlin.jvm.internal.o.g(capabilities, "capabilities");
        int i17 = ui5.k.Z0;
        this.f392443f = storageManager;
        this.f392444g = builtIns;
        if (!moduleName.f356878e) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f392445h = capabilities;
        c1.f392271a.getClass();
        c1 c1Var = (c1) o(a1.f392265b);
        this.f392446i = c1Var == null ? b1.f392268b : c1Var;
        this.f392449o = true;
        this.f392450p = ((jk5.u) storageManager).c(new w0(this));
        this.f392451q = oh5.h.a(new v0(this));
    }

    @Override // ti5.m
    public Object D(ti5.o visitor, Object obj) {
        kotlin.jvm.internal.o.g(visitor, "visitor");
        return visitor.k(this, obj);
    }

    @Override // ti5.v0
    public List J() {
        t0 t0Var = this.f392447m;
        if (t0Var != null) {
            return ((u0) t0Var).f392434c;
        }
        StringBuilder sb6 = new StringBuilder("Dependencies of module ");
        String str = getName().f356877d;
        kotlin.jvm.internal.o.f(str, "toString(...)");
        sb6.append(str);
        sb6.append(" were not set");
        throw new AssertionError(sb6.toString());
    }

    @Override // ti5.v0
    public ti5.k1 T(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        i0();
        return (ti5.k1) ((jk5.r) this.f392450p).invoke(fqName);
    }

    @Override // ti5.v0
    public boolean c0(ti5.v0 targetModule) {
        kotlin.jvm.internal.o.g(targetModule, "targetModule");
        if (kotlin.jvm.internal.o.b(this, targetModule)) {
            return true;
        }
        t0 t0Var = this.f392447m;
        kotlin.jvm.internal.o.d(t0Var);
        return ph5.n0.M(((u0) t0Var).f392433b, targetModule) || J().contains(targetModule) || targetModule.J().contains(this);
    }

    @Override // ti5.m
    public ti5.m e() {
        return null;
    }

    @Override // ti5.v0
    public qi5.o h() {
        return this.f392444g;
    }

    public void i0() {
        if (this.f392449o) {
            return;
        }
        ti5.u0 u0Var = ti5.q0.f364903a;
        s.e.a(o(ti5.q0.f364903a));
        throw new ti5.p0("Accessing invalid module descriptor " + this);
    }

    @Override // ti5.v0
    public Collection m(sj5.c fqName, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        i0();
        i0();
        return ((u) ((oh5.n) this.f392451q).getValue()).m(fqName, nameFilter);
    }

    @Override // ti5.v0
    public Object o(ti5.u0 capability) {
        kotlin.jvm.internal.o.g(capability, "capability");
        Object obj = this.f392445h.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // wi5.v
    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(v.N(this));
        if (!this.f392449o) {
            sb6.append(" !isValid");
        }
        sb6.append(" packageFragmentProvider: ");
        ti5.e1 e1Var = this.f392448n;
        sb6.append(e1Var != null ? e1Var.getClass().getSimpleName() : null);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
