package wi5;

/* loaded from: classes14.dex */
public class o0 extends v implements ti5.k1 {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f392389n = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(o0.class), "fragments", "getFragments()Ljava/util/List;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(o0.class), "empty", "getEmpty()Z"))};

    /* renamed from: f, reason: collision with root package name */
    public final x0 f392390f;

    /* renamed from: g, reason: collision with root package name */
    public final sj5.c f392391g;

    /* renamed from: h, reason: collision with root package name */
    public final jk5.x f392392h;

    /* renamed from: i, reason: collision with root package name */
    public final jk5.x f392393i;

    /* renamed from: m, reason: collision with root package name */
    public final dk5.s f392394m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(x0 module, sj5.c fqName, jk5.c0 storageManager) {
        super(ui5.i.f373303a, fqName.g());
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        int i16 = ui5.k.Z0;
        this.f392390f = module;
        this.f392391g = fqName;
        jk5.u uVar = (jk5.u) storageManager;
        this.f392392h = uVar.b(new m0(this));
        this.f392393i = uVar.b(new l0(this));
        this.f392394m = new dk5.o(storageManager, new n0(this));
    }

    @Override // ti5.m
    public Object D(ti5.o visitor, Object obj) {
        kotlin.jvm.internal.o.g(visitor, "visitor");
        return visitor.i(this, obj);
    }

    @Override // ti5.m
    public ti5.m e() {
        sj5.c cVar = this.f392391g;
        if (cVar.d()) {
            return null;
        }
        sj5.c cVarE = cVar.e();
        kotlin.jvm.internal.o.f(cVarE, "parent(...)");
        return this.f392390f.T(cVarE);
    }

    public boolean equals(Object obj) {
        ti5.k1 k1Var = obj instanceof ti5.k1 ? (ti5.k1) obj : null;
        if (k1Var == null) {
            return false;
        }
        o0 o0Var = (o0) k1Var;
        return kotlin.jvm.internal.o.b(this.f392391g, o0Var.f392391g) && kotlin.jvm.internal.o.b(this.f392390f, o0Var.f392390f);
    }

    public int hashCode() {
        return (this.f392390f.hashCode() * 31) + this.f392391g.hashCode();
    }
}
