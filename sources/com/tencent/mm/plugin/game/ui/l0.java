package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f133012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f133013e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GameCenterUI5 f133014f;

    public l0(GameCenterUI5 gameCenterUI5, com.tencent.mm.protobuf.f fVar, long j16) {
        this.f133014f = gameCenterUI5;
        this.f133012d = fVar;
        this.f133013e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        vv2.a2 a2Var;
        com.tencent.mm.protobuf.f fVar = this.f133012d;
        if (fVar == null) {
            a2Var = new vv2.a2();
        } else {
            a2Var = (vv2.a2) fVar;
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().R0("pb_index_4", a2Var);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new k0(this, new com.tencent.mm.plugin.game.model.x1(a2Var, true)));
    }
}
