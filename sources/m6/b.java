package m6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f302747a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f302748b = new HashMap();

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LinkedMultimap( ");
        a aVar = this.f302747a;
        a aVar2 = aVar.f302746d;
        while (!o.b(aVar2, aVar)) {
            sb6.append('{');
            sb6.append(aVar2.f302743a);
            sb6.append(':');
            List list = aVar2.f302744b;
            sb6.append(list == null ? 0 : ((ArrayList) list).size());
            sb6.append('}');
            aVar2 = aVar2.f302746d;
            if (!o.b(aVar2, aVar)) {
                sb6.append(", ");
            }
        }
        sb6.append(" )");
        String string = sb6.toString();
        o.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
