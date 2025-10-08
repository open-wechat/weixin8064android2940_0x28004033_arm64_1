package ki3;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import wq4.lj0;

/* loaded from: classes13.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f290046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xh3.f0 f290047e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f290048f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f290049g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(r4 r4Var, xh3.f0 f0Var, kotlin.jvm.internal.h0 h0Var, RecordConfigProvider recordConfigProvider) {
        super(0);
        this.f290046d = r4Var;
        this.f290047e = f0Var;
        this.f290048f = h0Var;
        this.f290049g = recordConfigProvider;
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4Var = this.f290046d;
        xh3.f0 f0Var = this.f290047e;
        ei3.s sVar = r4Var.f290248i;
        kotlin.jvm.internal.o.d(sVar);
        lj0 lj0Var = (lj0) this.f290048f.f292782d;
        RecordConfigProvider recordConfigProvider = this.f290049g;
        long j16 = recordConfigProvider.f146454J;
        ei3.r rVar = this.f290046d.f290249m;
        int i16 = recordConfigProvider.F;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "mix in background", null);
        ((rd5.t0) rd5.t0.f344539d).g(new n4(r4Var, f0Var, rVar, sVar, lj0Var, j16, i16));
        return oh5.f0.f319900a;
    }
}
