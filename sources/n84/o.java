package n84;

import b94.e2;
import b94.m1;
import com.tencent.unit_rc.BaseObject;
import gf5.bc0;
import z74.b0;

/* loaded from: classes9.dex */
public final class o extends BaseObject implements m1 {

    /* renamed from: d */
    public final g84.c f309417d;

    /* renamed from: e */
    public final oh5.g f309418e;

    public o(bc0 id6, g84.c playAppConfig) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(playAppConfig, "playAppConfig");
        this.f309417d = playAppConfig;
        this.f309418e = oh5.h.a(new n(this));
    }

    @Override // b94.m1
    public e2 F() {
        return ((b0) ((oh5.n) this.f309418e).getValue()).j0();
    }
}
