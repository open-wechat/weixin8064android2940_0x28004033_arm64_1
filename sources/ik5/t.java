package ik5;

/* loaded from: classes14.dex */
public final /* synthetic */ class t extends kotlin.jvm.internal.l implements di5.l {
    public t(Object obj) {
        super(1, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(h.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lk5.l p06 = (lk5.l) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return new h((x) this.receiver, p06);
    }
}
