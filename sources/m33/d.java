package m33;

import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public class d extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final b f302196e = new b();

    @Override // l23.c0
    public String f() {
        return "getSystemInfoAsync";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        HashMap mapA = this.f302196e.a();
        mapA.putAll(t());
        r().invoke(l(mapA));
    }

    public HashMap t() {
        return new HashMap();
    }
}
