package l33;

import l23.a0;
import l23.b0;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class m extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final q f295624e = new q();

    @Override // l23.c0
    public String f() {
        return "removeLocalData";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        z zVarA = this.f295624e.a(data, e().f302069a);
        if (kotlin.jvm.internal.o.b(zVarA, x.f295367a)) {
            r().invoke(k());
        } else {
            r().invoke(h(zVarA.f295377a, zVarA.f295378b));
        }
    }
}
