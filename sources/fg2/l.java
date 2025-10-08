package fg2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.dy3;

/* loaded from: classes9.dex */
public final class l implements l62.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f229113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f229114b;

    public l(i0 i0Var, long j16) {
        this.f229113a = i0Var;
        this.f229114b = j16;
    }

    @Override // l62.d
    public void a(dy3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        i0 i0Var = this.f229113a;
        m2.j(i0Var.t(), "checkAutoPlayByOutside: liveId=" + this.f229114b + " charge_live liveFreeTimeManager callback freeTomeToWatch=" + info.getInteger(1), null);
        if (info.getInteger(1) <= 0) {
            y00.i0.c(i0Var, null, 1, null);
        }
    }
}
