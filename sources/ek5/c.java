package ek5;

import kk5.o0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class c extends a implements f {

    /* renamed from: b, reason: collision with root package name */
    public final ti5.b f221959b;

    /* renamed from: c, reason: collision with root package name */
    public final sj5.g f221960c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ti5.b declarationDescriptor, o0 receiverType, sj5.g gVar, g gVar2) {
        super(receiverType, gVar2);
        o.g(declarationDescriptor, "declarationDescriptor");
        o.g(receiverType, "receiverType");
        this.f221959b = declarationDescriptor;
        this.f221960c = gVar;
    }

    @Override // ek5.f
    public sj5.g a() {
        return this.f221960c;
    }

    public String toString() {
        return "Cxt { " + this.f221959b + " }";
    }
}
