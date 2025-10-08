package ti5;

import java.util.List;

/* loaded from: classes14.dex */
public final class o0 extends j2 {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.g f364899a;

    /* renamed from: b, reason: collision with root package name */
    public final nk5.j f364900b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(sj5.g underlyingPropertyName, nk5.j underlyingType) {
        super(null);
        kotlin.jvm.internal.o.g(underlyingPropertyName, "underlyingPropertyName");
        kotlin.jvm.internal.o.g(underlyingType, "underlyingType");
        this.f364899a = underlyingPropertyName;
        this.f364900b = underlyingType;
    }

    @Override // ti5.j2
    public boolean a(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        return kotlin.jvm.internal.o.b(this.f364899a, name);
    }

    @Override // ti5.j2
    public List b() {
        return ph5.b0.c(new oh5.l(this.f364899a, this.f364900b));
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f364899a + ", underlyingType=" + this.f364900b + ')';
    }
}
