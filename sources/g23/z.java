package g23;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes7.dex */
public final class z implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f235224a;

    public z(c0 c0Var) {
        this.f235224a = c0Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[openClickLiteApp] callback actionName: " + str, null);
        if (!kotlin.jvm.internal.o.b("returntomakeredenvelopspage", str)) {
            return false;
        }
        ((t0) t0.f344539d).B(new y(this.f235224a));
        return false;
    }
}
