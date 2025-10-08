package sd2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import md2.k4;
import oh5.f0;
import qb2.nc;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f354894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f354895e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(tb2.e eVar, r rVar) {
        super(0);
        this.f354894d = eVar;
        this.f354895e = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = nc.f334685c;
        ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
        tb2.e eVar = this.f354894d;
        if (sVar != null) {
            sVar.d1(((zd2.v0) eVar.a(zd2.v0.class)).A4, SystemClock.elapsedRealtime(), false, null);
        }
        k4 k4Var = k4.f304092a;
        int iU0 = k4Var.U0(eVar, false, false);
        v0 v0Var2 = nc.f334685c;
        ni0.s sVar2 = v0Var2 instanceof ni0.s ? (ni0.s) v0Var2 : null;
        if (sVar2 != null) {
            r.a(this.f354895e);
            k4Var.g0("Finder.FinderLiveMiniWindowManager");
            o oVar = o.f354893d;
            int i16 = sVar2.T;
            sh0.u uVar = sVar2.G1;
            if (i16 == 0) {
                xh0.w wVar = uVar.f356126a;
                if (wVar != null) {
                    ((xh0.t) wVar).K(1);
                }
            } else {
                xh0.w wVar2 = uVar.f356126a;
                if (wVar2 != null) {
                    ((xh0.t) wVar2).K(iU0);
                }
            }
            sVar2.a1(sVar2.N1);
            boolean zF = uVar.f();
            m2.j("MicroMsg.LiveCoreVisitor", "switchToCdnMode renderMode:" + iU0 + ", getScene():" + sVar2.T + ", cacheMute:" + sVar2.N1 + ", playerView:null, isPlaying:" + zF, null);
            if (!zF) {
                uVar.f356126a = uVar.f356126a;
                m2.j("MicroMsg.LiveCdnPlayerManager", "setTXLivePlayer: " + uVar.f356126a, null);
            }
            sVar2.N0(sVar2.I1, null, new ni0.r(oVar));
        }
        return f0.f319900a;
    }
}
