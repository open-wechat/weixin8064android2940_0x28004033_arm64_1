package eb3;

import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f220076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f220077e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(long j16, h0 h0Var) {
        super(0);
        this.f220076d = j16;
        this.f220077e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ca3.t.g().a().c((int) this.f220076d);
        ca3.t.g().a().pause();
        w wVar = (w) this.f220077e.f292782d;
        if (wVar != null) {
            wVar.x(true);
        }
        return f0.f319900a;
    }
}
