package nb1;

import com.tencent.mm.plugin.appbrand.utils.d4;
import com.tencent.mm.plugin.appbrand.utils.p2;

/* loaded from: classes8.dex */
public final class r implements p2 {

    /* renamed from: b */
    public static final q f309633b = new q(null);

    /* renamed from: a */
    public final n f309634a;

    public r(n orientationHandler) {
        kotlin.jvm.internal.o.g(orientationHandler, "orientationHandler");
        this.f309634a = orientationHandler;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.p2
    public d4 a() {
        m mVarA = this.f309634a.a();
        kotlin.jvm.internal.o.f(mVarA, "getCurrentOrientation(...)");
        int iOrdinal = mVarA.ordinal();
        if (iOrdinal == 0) {
            return d4.f85171e;
        }
        if (iOrdinal == 1) {
            return d4.f85170d;
        }
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
            return d4.f85172f;
        }
        throw new oh5.j();
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.p2
    public String getName() {
        return "WxaOrientationGetter";
    }
}
