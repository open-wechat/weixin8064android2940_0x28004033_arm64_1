package qb2;

/* loaded from: classes3.dex */
public final class r8 {

    /* renamed from: a, reason: collision with root package name */
    public static final r8 f334869a = new r8();

    public final void a(boolean z16, int i16, int i17, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicWatcher", "onCloseMicFail isAnchor: " + z16 + " errCode: " + i16 + " errType: " + i17 + " liveId: " + j16, null);
        if (z16) {
            com.tencent.mm.plugin.finder.assist.u8 u8Var = com.tencent.mm.plugin.finder.assist.u8.f97112a;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.u8.f97115d, 64L);
        } else {
            com.tencent.mm.plugin.finder.assist.d9 d9Var = com.tencent.mm.plugin.finder.assist.d9.f96622a;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.d9.f96629h, 73L);
        }
        ah0.z.a(np2.b.f313277b, "mic_closeMicFail", false, null, null, false, false, new n8(z16, i16, i17, j16), 60, null);
    }
}
