package wi5;

import java.util.List;
import kk5.c2;
import kk5.z2;
import ti5.d2;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class l extends w implements d2 {

    /* renamed from: h */
    public final jk5.c0 f392374h;

    /* renamed from: i */
    public final ti5.g0 f392375i;

    /* renamed from: m */
    public List f392376m;

    /* renamed from: n */
    public final k f392377n;

    static {
        kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(l.class), "constructors", "getConstructors()Ljava/util/Collection;"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(jk5.c0 storageManager, ti5.m containingDeclaration, ui5.k annotations, sj5.g name, x1 sourceElement, ti5.g0 visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(sourceElement, "sourceElement");
        kotlin.jvm.internal.o.g(visibilityImpl, "visibilityImpl");
        this.f392374h = storageManager;
        this.f392375i = visibilityImpl;
        ((jk5.u) storageManager).b(new i(this));
        this.f392377n = new k(this);
    }

    @Override // ti5.m
    public Object D(ti5.o visitor, Object obj) {
        kotlin.jvm.internal.o.g(visitor, "visitor");
        return visitor.h(this, obj);
    }

    @Override // wi5.w, wi5.v, ti5.m
    public ti5.j a() {
        return this;
    }

    @Override // ti5.r0
    public boolean d0() {
        return false;
    }

    @Override // ti5.j
    public c2 g() {
        return this.f392377n;
    }

    @Override // ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        return this.f392375i;
    }

    @Override // wi5.w
    /* renamed from: i0 */
    public ti5.p a() {
        return this;
    }

    @Override // ti5.r0
    public boolean isExternal() {
        return false;
    }

    @Override // ti5.r0
    public boolean k0() {
        return false;
    }

    @Override // ti5.k
    public List l() {
        List list = this.f392376m;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.o.o("declaredTypeParametersImpl");
        throw null;
    }

    @Override // ti5.k
    public boolean q() {
        return z2.c(((ik5.p0) this).v0(), new j(this));
    }

    @Override // wi5.v
    public String toString() {
        return "typealias " + getName().h();
    }

    @Override // wi5.w, wi5.v, ti5.m
    public ti5.m a() {
        return this;
    }
}
