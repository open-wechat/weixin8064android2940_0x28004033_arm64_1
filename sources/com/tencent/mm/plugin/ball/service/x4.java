package com.tencent.mm.plugin.ball.service;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.ball.view.FloatBallMaskAnimationView;

/* loaded from: classes12.dex */
final class x4 implements com.tencent.mm.ipcinvoker.j {
    private x4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, final com.tencent.mm.ipcinvoker.r rVar) {
        final PageFloatBallHelper$ExitPageAnimationInfo pageFloatBallHelper$ExitPageAnimationInfo = (PageFloatBallHelper$ExitPageAnimationInfo) obj;
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.ball.service.x4$$a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                x4 x4Var = this.f87839d;
                x4Var.getClass();
                wt.y yVar = new wt.y();
                wt.e0 e0Var = (wt.e0) bv4.n0.c(wt.e0.class);
                PageFloatBallHelper$ExitPageAnimationInfo pageFloatBallHelper$ExitPageAnimationInfo2 = pageFloatBallHelper$ExitPageAnimationInfo;
                Bitmap bitmap = pageFloatBallHelper$ExitPageAnimationInfo2.f87706f;
                vt.i0 i0Var = (vt.i0) e0Var;
                i0Var.getClass();
                com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
                FloatBallMaskAnimationView floatBallMaskAnimationView = nVar != null ? nVar.f87904f : null;
                i0Var.f385934d = floatBallMaskAnimationView;
                if (floatBallMaskAnimationView != null) {
                    floatBallMaskAnimationView.setMaskBitmap(bitmap);
                }
                Object obj2 = i0Var.f385934d;
                if (obj2 instanceof View) {
                    yVar.f416981d = (View) obj2;
                }
                Point point = new Point(ji1.c0.f280154f, ji1.c0.f280155g);
                Point pointB = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().B(1, pageFloatBallHelper$ExitPageAnimationInfo2.f87704d, pageFloatBallHelper$ExitPageAnimationInfo2.f87705e, point);
                yVar.f416986i = true;
                yVar.f416983f = pointB;
                yVar.f416982e = point;
                yVar.f416987j = 200L;
                View view = yVar.f416981d;
                com.tencent.mm.ipcinvoker.r rVar2 = rVar;
                if (view == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PageFloatBallHelper", "ExitPageAnimationTask invoke, contentView is null", null);
                    if (rVar2 != null) {
                        rVar2.a(new IPCBoolean(false));
                        return;
                    }
                    return;
                }
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).getClass();
                xh1.k kVar = new xh1.k();
                View view2 = yVar.f416981d;
                boolean zF = kVar.f(yVar, null, new y4(x4Var, view2));
                if (zF && (view2 instanceof wt.g0)) {
                    ((FloatBallMaskAnimationView) ((wt.g0) view2)).b();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "ExitPageAnimationTask.doExitPageAnimation ret %s", Boolean.valueOf(zF));
                if (rVar2 != null) {
                    rVar2.a(new IPCBoolean(zF));
                }
            }
        });
    }
}
