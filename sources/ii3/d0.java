package ii3;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class d0 extends e0 implements s0 {
    public r0 A;

    /* renamed from: z, reason: collision with root package name */
    public h0 f270312z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(c65.b lifeCycleKeeper, ArrayList images, int i16, int i17) {
        super(lifeCycleKeeper, images, i16);
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        kotlin.jvm.internal.o.g(images, "images");
        this.f270312z = new h0(lifeCycleKeeper, this.f270329m, this.f270325i, i17, new c0(this));
    }

    @Override // ii3.s0
    public void a(r0 r0Var) {
        this.A = r0Var;
    }

    @Override // ii3.e
    public q e() {
        return new b0();
    }

    @Override // ii3.e
    public void g(com.tencent.mm.protobuf.g gVar, boolean z16) {
        this.f270312z.a(z16, gVar, null);
    }

    @Override // ii3.s0
    public h0 getHelper() {
        return this.f270312z;
    }
}
