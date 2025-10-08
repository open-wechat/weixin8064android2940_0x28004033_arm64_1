package lk5;

import kk5.o0;
import kotlin.jvm.internal.i0;

/* loaded from: classes14.dex */
public final /* synthetic */ class f0 extends kotlin.jvm.internal.l implements di5.p {
    public f0(Object obj) {
        super(2, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "equalTypes";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return i0.a(v.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 p06 = (o0) obj;
        o0 p16 = (o0) obj2;
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        return Boolean.valueOf(((v) this.receiver).a(p06, p16));
    }
}
