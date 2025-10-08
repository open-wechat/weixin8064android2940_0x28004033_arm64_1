package ii3;

/* loaded from: classes12.dex */
public final class n0 extends p0 implements s0 {
    public h0 E;
    public r0 F;

    public /* synthetic */ n0(c65.b bVar, String str, long j16, long j17, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(bVar, str, j16, j17, i16, (i18 & 32) != 0 ? 1 : i17);
    }

    @Override // ii3.s0
    public void a(r0 r0Var) {
        this.F = r0Var;
    }

    @Override // ii3.e
    public q e() {
        return new b0();
    }

    @Override // ii3.e
    public void g(com.tencent.mm.protobuf.g gVar, boolean z16) {
        this.E.a(z16, gVar, null);
    }

    @Override // ii3.s0
    public h0 getHelper() {
        return this.E;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(c65.b lifeCycleKeeper, String videoPath, long j16, long j17, int i16, int i17) {
        super(lifeCycleKeeper, videoPath, j16, j17, i16);
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        this.E = new h0(lifeCycleKeeper, this.f270329m, this.f270325i, i17, new m0(this));
    }
}
