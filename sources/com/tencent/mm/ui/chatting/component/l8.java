package com.tencent.mm.ui.chatting.component;

/* loaded from: classes6.dex */
public final class l8 implements zh1.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f187729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f187730b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f187731c;

    public l8(int i16, boolean z16, long j16) {
        this.f187729a = i16;
        this.f187730b = z16;
        this.f187731c = j16;
    }

    @Override // zh1.v
    public final void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallComponent", "onChattingResume fromScene: %d, canShowMessageFloatBall: %b, addMessageBallResult: %d", Integer.valueOf(this.f187729a), Boolean.valueOf(this.f187730b), Integer.valueOf(i16));
        zh1.u uVarAa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa();
        if (uVarAa != null) {
            uVarAa.a(this.f187731c, i16);
        }
    }
}
