package ni5;

/* loaded from: classes14.dex */
public final /* synthetic */ class j1 extends kotlin.jvm.internal.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f311686d = new j1();

    public j1() {
        super(2);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "loadProperty";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(gk5.s0.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        gk5.s0 p06 = (gk5.s0) obj;
        nj5.u0 p16 = (nj5.u0) obj2;
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        return p06.f(p16);
    }
}
