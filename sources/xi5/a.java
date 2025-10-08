package xi5;

import java.util.Map;
import kotlin.jvm.internal.o;
import ti5.s2;
import ti5.t2;
import ti5.u2;
import ti5.x2;
import ti5.y2;

/* loaded from: classes14.dex */
public final class a extends y2 {

    /* renamed from: c, reason: collision with root package name */
    public static final a f424046c = new a();

    public a() {
        super("package", false);
    }

    @Override // ti5.y2
    public Integer a(y2 visibility) {
        o.g(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        Map map = x2.f364929a;
        return visibility == s2.f364907c || visibility == t2.f364915c ? 1 : -1;
    }

    @Override // ti5.y2
    public String b() {
        return "public/*package*/";
    }

    @Override // ti5.y2
    public y2 c() {
        return u2.f364923c;
    }
}
