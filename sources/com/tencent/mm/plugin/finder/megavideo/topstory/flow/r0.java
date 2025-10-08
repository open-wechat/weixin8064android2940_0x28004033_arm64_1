package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import urgen.ur_54A4.UR_E667;

/* loaded from: classes12.dex */
public final class r0 extends zh1.d0 {
    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        n53.i0 i0VarA;
        m2.j("Finder.MegaVideo.MegaVideoFlutterViewStrategy", "onFloatBallDeleteButtonClick " + ballInfo, null);
        if (!(ballInfo != null && ballInfo.f87634d == 32) || (i0VarA = n53.k0.f308962d.a()) == null) {
            return;
        }
        UR_E667.UR_32EF(((n53.k0) i0VarA).getCppPointer());
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        n53.i0 i0VarA;
        m2.j("Finder.MegaVideo.MegaVideoFlutterViewStrategy", "onFloatBallInfoRemoved: ballInfo=" + ballInfo, null);
        if (!(ballInfo != null && ballInfo.f87634d == 32) || (i0VarA = n53.k0.f308962d.a()) == null) {
            return;
        }
        UR_E667.UR_32EF(((n53.k0) i0VarA).getCppPointer());
    }
}
