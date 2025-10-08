package ni5;

import java.lang.reflect.Field;

/* loaded from: classes14.dex */
public final class u extends y {

    /* renamed from: a, reason: collision with root package name */
    public final Field f311774a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Field field) {
        super(null);
        kotlin.jvm.internal.o.g(field, "field");
        this.f311774a = field;
    }

    @Override // ni5.y
    public String a() {
        StringBuilder sb6 = new StringBuilder();
        Field field = this.f311774a;
        String name = field.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        sb6.append(cj5.o0.a(name));
        sb6.append("()");
        Class<?> type = field.getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        sb6.append(zi5.i.b(type));
        return sb6.toString();
    }
}
