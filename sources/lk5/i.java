package lk5;

import kotlin.jvm.internal.i0;

/* loaded from: classes14.dex */
public final /* synthetic */ class i extends kotlin.jvm.internal.l implements di5.l {
    public i(Object obj) {
        super(1, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "prepareType";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return i0.a(j.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        nk5.i p06 = (nk5.i) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return ((j) this.receiver).a(p06);
    }
}
