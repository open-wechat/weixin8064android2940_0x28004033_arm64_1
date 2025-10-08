package ik5;

import gk5.j1;
import nj5.l1;

/* loaded from: classes14.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.l implements di5.l {
    public q(Object obj) {
        super(1, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "simpleType";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(kotlin.jvm.internal.n.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l1 p06 = (l1) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return ((j1) this.receiver).d(p06, true);
    }
}
