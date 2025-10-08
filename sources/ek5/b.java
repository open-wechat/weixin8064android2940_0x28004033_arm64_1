package ek5;

import kk5.o0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class b extends a implements f {

    /* renamed from: b, reason: collision with root package name */
    public final ti5.g f221957b;

    /* renamed from: c, reason: collision with root package name */
    public final sj5.g f221958c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ti5.g classDescriptor, o0 receiverType, sj5.g gVar, g gVar2) {
        super(receiverType, gVar2);
        o.g(classDescriptor, "classDescriptor");
        o.g(receiverType, "receiverType");
        this.f221957b = classDescriptor;
        this.f221958c = gVar;
    }

    @Override // ek5.f
    public sj5.g a() {
        return this.f221958c;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f221957b + " }";
    }
}
