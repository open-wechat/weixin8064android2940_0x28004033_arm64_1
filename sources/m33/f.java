package m33;

import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.d0;

/* loaded from: classes8.dex */
public class f extends d0 {

    /* renamed from: d, reason: collision with root package name */
    public final b f302197d = new b();

    @Override // l23.c0
    public String f() {
        return "getSystemInfoSync";
    }

    @Override // l23.d0
    public a0 q(a0 data) {
        o.g(data, "data");
        HashMap mapA = this.f302197d.a();
        mapA.putAll(r());
        return l(mapA);
    }

    public HashMap r() {
        return new HashMap();
    }
}
