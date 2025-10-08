package f22;

import androidx.lifecycle.c1;
import d05.u;
import dz0.w6;
import hi2.a0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import to2.d2;

/* loaded from: classes2.dex */
public final class d implements a0 {

    /* renamed from: d */
    public final String f225725d;

    /* renamed from: e */
    public final d2 f225726e;

    public d(String key) {
        o.g(key, "key");
        this.f225725d = key;
        c1 c1VarA = u.f207372a.e(w6.class).a(d2.class);
        o.f(c1VarA, "get(...)");
        this.f225726e = (d2) c1VarA;
    }

    @Override // hi2.a0
    public Object d(Continuation continuation) {
        return new c(this.f225726e.A3(this.f225725d, false).f366173b);
    }
}
