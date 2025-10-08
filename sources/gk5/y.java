package gk5;

/* loaded from: classes14.dex */
public abstract class y extends v {

    /* renamed from: m, reason: collision with root package name */
    public final pj5.a f248065m;

    /* renamed from: n, reason: collision with root package name */
    public final ik5.z f248066n;

    /* renamed from: o, reason: collision with root package name */
    public final pj5.h f248067o;

    /* renamed from: p, reason: collision with root package name */
    public final u0 f248068p;

    /* renamed from: q, reason: collision with root package name */
    public nj5.r0 f248069q;

    /* renamed from: r, reason: collision with root package name */
    public dk5.s f248070r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(sj5.c fqName, jk5.c0 storageManager, ti5.v0 module, nj5.r0 proto, pj5.a metadataVersion, ik5.z zVar) {
        super(fqName, storageManager, module);
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        this.f248065m = metadataVersion;
        this.f248066n = zVar;
        nj5.e1 e1Var = proto.f312288g;
        kotlin.jvm.internal.o.f(e1Var, "getStrings(...)");
        nj5.b1 b1Var = proto.f312289h;
        kotlin.jvm.internal.o.f(b1Var, "getQualifiedNames(...)");
        pj5.h hVar = new pj5.h(e1Var, b1Var);
        this.f248067o = hVar;
        this.f248068p = new u0(proto, hVar, metadataVersion, new w(this));
        this.f248069q = proto;
    }

    @Override // ti5.d1
    public dk5.s U() {
        dk5.s sVar = this.f248070r;
        if (sVar != null) {
            return sVar;
        }
        kotlin.jvm.internal.o.o("_memberScope");
        throw null;
    }

    @Override // gk5.v
    public void u0(q components) {
        kotlin.jvm.internal.o.g(components, "components");
        nj5.r0 r0Var = this.f248069q;
        if (r0Var == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
        }
        this.f248069q = null;
        nj5.o0 o0Var = r0Var.f312290i;
        kotlin.jvm.internal.o.f(o0Var, "getPackage(...)");
        this.f248070r = new ik5.m0(this, o0Var, this.f248067o, this.f248065m, this.f248066n, components, "scope of " + this, new x(this));
    }
}
