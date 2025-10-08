package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;

/* loaded from: classes9.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xl3.e f149099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f149100e;

    public j0(xl3.e eVar, v0 v0Var) {
        this.f149099d = eVar;
        this.f149100e = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<vl3.a> data;
        List<vl3.a> data2;
        WxRecyclerAdapter wxRecyclerAdapter;
        List<vl3.a> data3;
        xl3.e eVar = this.f149099d;
        long j16 = eVar.f424708a;
        int i16 = eVar.f424709b;
        v0 v0Var = this.f149100e;
        if (i16 == 1) {
            WxRecyclerAdapter wxRecyclerAdapter2 = v0Var.f149185m;
            if (wxRecyclerAdapter2 == null || (data = wxRecyclerAdapter2.getData()) == null) {
                return;
            }
            for (vl3.a aVar : data) {
                if (aVar.f384298e && aVar.getItemId() != j16) {
                    aVar.f384298e = false;
                    WxRecyclerAdapter wxRecyclerAdapter3 = v0Var.f149185m;
                    if (wxRecyclerAdapter3 != null) {
                        wxRecyclerAdapter3.a0(aVar.getItemId(), Boolean.FALSE);
                    }
                }
            }
            return;
        }
        if (i16 == 2) {
            WxRecyclerAdapter wxRecyclerAdapter4 = v0Var.f149185m;
            if (wxRecyclerAdapter4 == null || (data2 = wxRecyclerAdapter4.getData()) == null) {
                return;
            }
            for (vl3.a aVar2 : data2) {
                if (aVar2.getItemId() == j16) {
                    aVar2.f384298e = true;
                    WxRecyclerAdapter wxRecyclerAdapter5 = v0Var.f149185m;
                    if (wxRecyclerAdapter5 != null) {
                        wxRecyclerAdapter5.a0(aVar2.getItemId(), Boolean.TRUE);
                    }
                } else if (aVar2.f384298e) {
                    aVar2.f384298e = false;
                    WxRecyclerAdapter wxRecyclerAdapter6 = v0Var.f149185m;
                    if (wxRecyclerAdapter6 != null) {
                        wxRecyclerAdapter6.a0(aVar2.getItemId(), Boolean.FALSE);
                    }
                }
            }
            return;
        }
        if (i16 != 3 || (wxRecyclerAdapter = v0Var.f149185m) == null || (data3 = wxRecyclerAdapter.getData()) == null) {
            return;
        }
        for (vl3.a aVar3 : data3) {
            if (aVar3.f384298e && aVar3.getItemId() == j16) {
                aVar3.f384298e = false;
                WxRecyclerAdapter wxRecyclerAdapter7 = v0Var.f149185m;
                if (wxRecyclerAdapter7 != null) {
                    wxRecyclerAdapter7.a0(aVar3.getItemId(), Boolean.FALSE);
                }
            }
            if (im3.a.f271064b) {
                iv0.m.g();
                ((da3.j1) ((jv0.i) bv4.n0.c(jv0.i.class))).getClass();
                iv0.r rVarB = iv0.m.b();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicFloatBallService", "resumeMusicFloatBall %s", rVarB);
                if ((rVarB == null || rVarB.N) ? false : true) {
                    rVarB.N = true;
                    iv0.m.k(rVarB);
                }
                da3.q0.d(rVarB);
            }
            im3.a.f271064b = false;
        }
    }
}
