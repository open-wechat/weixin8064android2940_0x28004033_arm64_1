package l33;

import l23.a0;
import l23.b0;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class e extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final a f295616e = new a();

    @Override // l23.c0
    public String f() {
        return "clearLocalData";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        z zVarA = this.f295616e.a(data, e().f302069a);
        if (kotlin.jvm.internal.o.b(zVarA, x.f295367a)) {
            r().invoke(k());
        } else {
            r().invoke(h(zVarA.f295377a, zVarA.f295378b));
        }
    }
}
