package f72;

import kotlinx.coroutines.p1;
import pp2.xa;

/* loaded from: classes.dex */
public final class h0 extends x {

    /* renamed from: d, reason: collision with root package name */
    public xa f226270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(y62.k controller, com.tencent.mm.plugin.lite.s liteAppStore) {
        super(controller, liteAppStore);
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(liteAppStore, "liteAppStore");
    }

    @Override // f72.x
    public boolean d(long j16, String str, Object obj, int i16) {
        ld2.u.d(this.f226338a, p1.f293216c, null, new g0(obj, this, j16, i16, null), 2, null);
        return true;
    }

    @Override // f72.x
    public String e() {
        return "ModifyBlackList";
    }
}
