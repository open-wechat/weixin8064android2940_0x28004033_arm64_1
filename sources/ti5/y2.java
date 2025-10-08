package ti5;

import java.util.Map;

/* loaded from: classes14.dex */
public abstract class y2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f364932a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f364933b;

    public y2(String name, boolean z16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f364932a = name;
        this.f364933b = z16;
    }

    public Integer a(y2 visibility) {
        kotlin.jvm.internal.o.g(visibility, "visibility");
        Map map = x2.f364929a;
        if (this == visibility) {
            return 0;
        }
        qh5.m mVar = (qh5.m) x2.f364929a;
        Integer num = (Integer) mVar.get(this);
        Integer num2 = (Integer) mVar.get(visibility);
        if (num == null || num2 == null || kotlin.jvm.internal.o.b(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public String b() {
        return this.f364932a;
    }

    public y2 c() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
