package lk5;

import kk5.o0;
import kotlin.jvm.internal.i0;

/* loaded from: classes14.dex */
public final /* synthetic */ class e0 extends kotlin.jvm.internal.l implements di5.p {
    public e0(Object obj) {
        super(2, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "isStrictSupertype";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return i0.a(g0.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 p06 = (o0) obj;
        o0 p16 = (o0) obj2;
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        ((g0) this.receiver).getClass();
        u.f298639b.getClass();
        v vVar = t.f298638b;
        return Boolean.valueOf(vVar.b(p06, p16) && !vVar.b(p16, p06));
    }
}
