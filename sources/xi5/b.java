package xi5;

import java.util.Map;
import kotlin.jvm.internal.o;
import ti5.p2;
import ti5.s2;
import ti5.t2;
import ti5.u2;
import ti5.x2;
import ti5.y2;

/* loaded from: classes14.dex */
public final class b extends y2 {

    /* renamed from: c, reason: collision with root package name */
    public static final b f424047c = new b();

    public b() {
        super("protected_and_package", true);
    }

    @Override // ti5.y2
    public Integer a(y2 visibility) {
        o.g(visibility, "visibility");
        if (o.b(this, visibility)) {
            return 0;
        }
        if (visibility == p2.f364902c) {
            return null;
        }
        Map map = x2.f364929a;
        return Integer.valueOf(visibility == s2.f364907c || visibility == t2.f364915c ? 1 : -1);
    }

    @Override // ti5.y2
    public String b() {
        return "protected/*protected and package*/";
    }

    @Override // ti5.y2
    public y2 c() {
        return u2.f364923c;
    }
}
