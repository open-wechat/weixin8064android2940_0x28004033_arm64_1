package xm2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final y64.c f425204a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderThumbPlayerProxy f425205b;

    /* renamed from: c, reason: collision with root package name */
    public dj2.h f425206c;

    /* renamed from: d, reason: collision with root package name */
    public final int f425207d;

    /* renamed from: e, reason: collision with root package name */
    public final int f425208e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f425209f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f425210g;

    /* renamed from: h, reason: collision with root package name */
    public int f425211h;

    /* renamed from: i, reason: collision with root package name */
    public String f425212i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f425213j;

    /* renamed from: k, reason: collision with root package name */
    public sf2.d3 f425214k;

    public u(y64.c player, FinderThumbPlayerProxy proxy) {
        kotlin.jvm.internal.o.g(player, "player");
        kotlin.jvm.internal.o.g(proxy, "proxy");
        this.f425204a = player;
        this.f425205b = proxy;
        this.f425207d = 10000;
        this.f425208e = 15000;
        this.f425212i = "";
        this.f425207d = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().A * 1000;
        this.f425208e = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445052y * 1000;
    }

    public final long a() {
        y64.c cVar = this.f425204a;
        return ((y64.f0) cVar).getPlayerBufferedDurationMs() - ((y64.f0) cVar).getCurrentPositionMs();
    }

    public final String b() {
        return this.f425212i + ".FinderBufferProgressConsumer";
    }

    public final boolean c(ha haVar) {
        float fA = a();
        float f16 = this.f425207d;
        a20 a20Var = a20.f118939a;
        return fA >= f16 * (((Boolean) ((o32.g) ((oh5.n) a20.Gc).getValue()).p()).booleanValue() ? this.f425205b.getPlaySpeedRatio() : 1.0f);
    }

    public final void d(ha mediaSource) {
        int i16;
        dj2.h hVar = this.f425206c;
        Object obj = null;
        dj2.g gVar = hVar != null ? hVar.f211922d : null;
        fj2.f fVar = gVar instanceof fj2.f ? (fj2.f) gVar : null;
        if (fVar != null) {
            kotlin.jvm.internal.o.g(mediaSource, "mediaSource");
            wi2.m mVar = fVar.f229719i;
            if (mVar != null && (i16 = fVar.f229717g) == mVar.a()) {
                com.tencent.mm.sdk.platformtools.m2.j("FMTPScheduler", "onPlayFeedBufferAboveWater " + i16, null);
                for (dj2.h hVar2 : mVar.b(mVar.a())) {
                    dj2.g gVar2 = hVar2.f211922d;
                    if (gVar2 != null) {
                        ((fj2.f) gVar2).x0("FMTPScheduler.onPlayFeedBufferAboveWater." + mVar.a());
                    }
                    dj2.g gVar3 = hVar2.f211922d;
                    if (gVar3 != null) {
                        ((fj2.f) gVar3).y0("FMTPScheduler.onPlayFeedBufferAboveWater." + mVar.a());
                    }
                }
            }
            if (!fVar.f229718h.D3()) {
                fVar.f229726s = true;
                com.tencent.mm.sdk.platformtools.m2.j(fVar.u0(), fVar.s0("onPlayFeedBufferAboveWater " + j42.w.f(mediaSource)), null);
                Iterator it = fVar.t0().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((sf2.j5) next).getItemId() == mediaSource.f424940f.getFeedId()) {
                        obj = next;
                        break;
                    }
                }
                sf2.j5 j5Var = (sf2.j5) obj;
                if (j5Var != null) {
                    fVar.B0(j5Var, "onPlayFeedBufferAboveWater");
                }
                fVar.y0("onPlayFeedBufferAboveWater");
            }
        }
        this.f425209f = true;
        this.f425210g = true;
    }

    public final void e(ha mediaSource, String invokeSource) {
        Object next;
        sf2.d contextInStream;
        kotlin.jvm.internal.o.g(mediaSource, "mediaSource");
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        dj2.h hVar = this.f425206c;
        sf2.e eVar = null;
        dj2.g gVar = hVar != null ? hVar.f211922d : null;
        fj2.f fVar = gVar instanceof fj2.f ? (fj2.f) gVar : null;
        if (fVar != null) {
            fVar.f229726s = false;
            com.tencent.mm.sdk.platformtools.m2.j(fVar.u0(), fVar.s0("onFeedSelectToPlay " + invokeSource + ' ' + j42.w.f(mediaSource)), null);
            fVar.f229723p = mediaSource;
            Iterator it = fVar.t0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((sf2.j5) next).getItemId() == mediaSource.f424940f.getFeedId()) {
                        break;
                    }
                }
            }
            sf2.j5 j5Var = (sf2.j5) next;
            if (j5Var != null) {
                sf2.r1 r1Var = j5Var instanceof sf2.r1 ? (sf2.r1) j5Var : null;
                if (r1Var != null && (contextInStream = r1Var.getContextInStream()) != null) {
                    eVar = contextInStream.f355301d;
                }
                if (eVar == null) {
                    return;
                }
                eVar.f355314a = false;
            }
        }
    }
}
