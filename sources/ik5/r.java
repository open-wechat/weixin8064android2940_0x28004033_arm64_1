package ik5;

/* loaded from: classes14.dex */
public final /* synthetic */ class r extends kotlin.jvm.internal.l implements di5.l {
    public r(Object obj) {
        super(1, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "getValueClassPropertyType";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(x.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g p06 = (sj5.g) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return ((x) this.receiver).v0(p06);
    }
}
