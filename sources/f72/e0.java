package f72;

import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class e0 extends x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(y62.k controller, com.tencent.mm.plugin.lite.s liteAppStore) {
        super(controller, liteAppStore);
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(liteAppStore, "liteAppStore");
    }

    @Override // f72.x
    public boolean d(long j16, String str, Object obj, int i16) {
        ld2.u.d(this.f226338a, p1.f293216c, null, new d0(obj, this, j16, i16, null), 2, null);
        return true;
    }

    @Override // f72.x
    public String e() {
        return "ModPromoteInfoList";
    }
}
