package y62;

import android.graphics.RectF;
import com.tencent.mm.live.core.view.DebugCanvasView;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f431955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f431956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f431957g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(Object obj, y2 y2Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f431955e = obj;
        this.f431956f = y2Var;
        this.f431957g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v2(this.f431955e, this.f431956f, this.f431957g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431954d;
        y2 y2Var = this.f431956f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", "viewScopeLaunch start panelClass: " + this.f431955e, null);
            this.f431954d = 1;
            y2Var.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            h90 h90Var = (h90) y2Var.E3(h90.class);
            if (h90Var != null) {
                xh0.w wVarY1 = h90Var.y1();
                DebugCanvasView debugCanvasView = ((LiveVideoView) h90Var.z1()).getDebugCanvasView();
                if (wVarY1 != null && debugCanvasView != null) {
                    yh0.c cVar = wVarY1 instanceof yh0.c ? (yh0.c) wVarY1 : null;
                    yh0.i iVar = cVar != null ? (yh0.i) cVar.m() : null;
                    if (!(iVar instanceof yh0.i)) {
                        iVar = null;
                    }
                    yh0.o oVar = iVar != null ? iVar.f436889b : null;
                    yh0.s sVar = oVar instanceof yh0.s ? (yh0.s) oVar : null;
                    if (sVar != null) {
                        x2 x2Var = new x2(System.currentTimeMillis(), nVar, sVar, y2Var, debugCanvasView);
                        yh0.q qVar = sVar.f436915h;
                        if (qVar == null) {
                            com.tencent.mm.sdk.platformtools.m2.e(sVar.f436911d, "fastQueue: gl handler is null", null);
                        } else {
                            qVar.removeMessages(2);
                            sVar.f436915h.post(x2Var);
                        }
                    }
                }
            }
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        RectF rectF = (RectF) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", "startCaptureVideoFrameRect cost: " + (System.currentTimeMillis() - this.f431957g), null);
        if (rectF != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            u2 u2Var = new u2(rectF, y2Var, null);
            this.f431954d = 2;
            if (kotlinx.coroutines.l.g(f3Var, u2Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
