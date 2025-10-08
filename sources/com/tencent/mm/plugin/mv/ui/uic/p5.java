package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.plugin.mv.ui.view.FrameListView2;

/* loaded from: classes10.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f142542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa3.q f142543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(z5 z5Var, xa3.q qVar) {
        super(0);
        this.f142542d = z5Var;
        this.f142543e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        y64.b player;
        y64.c cVar;
        z5 z5Var = this.f142542d;
        y64.d dVar = z5Var.f142764r;
        long durationMs = (dVar == null || (player = dVar.getPlayer()) == null || (cVar = ((y64.v) player).f432460c) == null) ? 0L : ((y64.f0) cVar).getDurationMs();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerItemEditUIC", "setVideoDuration: origin:" + z5Var.f142766t + ", player:" + durationMs, null);
        if (durationMs > 0 && z5Var.f142766t != durationMs) {
            xa3.o oVar = this.f142543e.f421956n;
            if (oVar != null) {
                oVar.c(durationMs);
            }
            z5Var.f142766t = durationMs;
            int childCount = z5Var.D3().getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                FrameListView2 frameListView2 = (FrameListView2) z5Var.D3().getChildAt(i16);
                if (frameListView2 != null) {
                    Object obj = z5Var.C3().f142711d.get(z5Var.D3().t0(frameListView2));
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    cc4.a aVar = (cc4.a) obj;
                    aVar.f22832f = (z5Var.f142768v * z5Var.f142766t) / (((z5Var.C * 1.0f) / aVar.f22828b) * aVar.f22827a);
                    aVar.f();
                    frameListView2.setTrackInfo(aVar);
                    frameListView2.requestLayout();
                }
            }
        }
        z5Var.G3().setVisibility(4);
        y64.d dVar2 = z5Var.f142764r;
        if (dVar2 != null) {
            dVar2.setOnFrameAvailable(null);
        }
        return oh5.f0.f319900a;
    }
}
