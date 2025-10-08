package gj5;

/* loaded from: classes14.dex */
public final /* synthetic */ class t extends kotlin.jvm.internal.l implements di5.l {
    public t(Object obj) {
        super(1, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "searchMethodsByNameWithoutBuiltinMagic";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(e0.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g p06 = (sj5.g) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return e0.v((e0) this.receiver, p06);
    }
}
