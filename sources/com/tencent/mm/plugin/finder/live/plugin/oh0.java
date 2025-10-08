package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.tavkit.component.TAVExporter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class oh0 extends i implements ti0.a {

    /* renamed from: p, reason: collision with root package name */
    public final Context f107730p;

    /* renamed from: q, reason: collision with root package name */
    public final LivePreviewView f107731q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107730p = root.getContext();
        View viewFindViewById = root.findViewById(R.id.icy);
        ((LivePreviewView) viewFindViewById).setPluginCallback(this);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        this.f107731q = (LivePreviewView) viewFindViewById;
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        l92.c cVar = (l92.c) ((zd2.d4) P0(zd2.d4.class)).B.getValue();
        int i16 = cVar != null ? cVar.f296819c : 0;
        if (i16 == 2 || i16 == 3) {
            this.f107731q.getRenderRatioLayout().setBackgroundColor(this.f3734d.getContext().getResources().getColor(R.color.f35910pf));
        } else {
            this.f107731q.getRenderRatioLayout().setBackground(null);
        }
        List list = ((zd2.d4) P0(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext() && !com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) it.next()).f422719a, ((zd2.v0) P0(zd2.v0.class)).k5())) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public void I0() {
    }

    @Override // aj0.a
    public void J0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderLiveVisitorPreviewPlugin", "setVisible " + i16, new Object[0]);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            zd2.k4 k4Var = (zd2.k4) P0(zd2.k4.class);
            k4Var.f443879m.observe(this, new kh0(this));
            ((zd2.d4) P0(zd2.d4.class)).B.observe(this, new mh0(this));
            return;
        }
        if (iOrdinal != 8) {
            if (iOrdinal == 10) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorPreviewPlugin", "switchCamera", null);
                ni0.s sVarT1 = t1();
                if (sVarT1 != null) {
                    sh0.h.i(sVarT1, 0, null, 3, null);
                    return;
                }
                return;
            }
            if (iOrdinal == 16) {
                if (bundle != null) {
                    bundle.getBoolean("PARAM_HANGUP_SELF", false);
                }
                ni0.s sVarT12 = t1();
                if (sVarT12 != null) {
                    sVarT12.e1();
                }
                qb2.nc.f334681a.T();
                return;
            }
            if (iOrdinal != 27 && iOrdinal != 28) {
                if (iOrdinal == 46) {
                    ni0.s sVarT13 = t1();
                    if (sVarT13 != null) {
                        sVarT13.e1();
                        return;
                    }
                    return;
                }
                if (iOrdinal != 47) {
                    return;
                }
                K0(0);
                u1();
                TRTCVideoRatioLayout tRTCVideoRatioLayout = this.f107731q.renderRatioLayout;
                tRTCVideoRatioLayout.getClass();
                tRTCVideoRatioLayout.f64578m.d(false);
                ni0.s sVarT14 = t1();
                if (sVarT14 != null) {
                    vh0.p pVar = sVarT14.D;
                    pVar.getClass();
                    pVar.f381729c = vh0.j.f381710f;
                    Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.raw.mic_user_leave);
                    kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
                    sh0.h.b(sVarT14, ah0.v.o(drawable, TAVExporter.VIDEO_EXPORT_WIDTH, 1280, Bitmap.Config.ARGB_8888), 0, 2, null);
                    gi0.e eVar = sVarT14.f221491m;
                    if (eVar != null) {
                        eVar.g(false);
                    }
                    sVarT14.a0(false);
                    sVarT14.Z(false);
                    sVarT14.l();
                    return;
                }
                return;
            }
        }
        s1();
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
    }

    @Override // ti0.a
    public String S() {
        String strK5 = ((zd2.v0) P0(zd2.v0.class)).k5();
        return strK5 == null ? "" : strK5;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        ni0.s sVarT1 = t1();
        if (sVarT1 != null) {
            sVarT1.D(new jh0());
        }
    }

    public final ni0.s t1() {
        return ni0.b.T1.c(U0().f422690d.f64540e);
    }

    public final void u1() {
        sh0.f fVar;
        sh0.f fVar2;
        String str;
        sh0.f fVar3;
        sh0.f fVar4;
        sh0.f fVar5;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorPreviewPlugin", "visitor startPreview", null);
        Iterator it = ((ArrayList) vi0.i1.f382034f).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            vi0.w0 w0Var = (vi0.w0) it.next();
            if (kotlin.jvm.internal.o.b(w0Var.f382101a, qb2.ae.f334170a.d())) {
                ni0.s sVarT1 = t1();
                if (sVarT1 != null && (fVar5 = sVarT1.f221503t) != null) {
                    ((sh0.t) fVar5).g(w0Var.f382106f, w0Var.f382107g);
                }
                Iterator it5 = w0Var.f382110j.iterator();
                while (true) {
                    boolean zHasNext = it5.hasNext();
                    str = w0Var.f382101a;
                    if (!zHasNext) {
                        break;
                    }
                    vi0.x0 x0Var = (vi0.x0) it5.next();
                    ni0.s sVarT12 = t1();
                    if (sVarT12 != null && (fVar4 = sVarT12.f221503t) != null) {
                        int i16 = x0Var.f382117f;
                        ((sh0.t) fVar4).f(i16, qb2.ae.f334170a.h(str, i16));
                    }
                }
                ni0.s sVarT13 = t1();
                if (sVarT13 != null && (fVar3 = sVarT13.f221503t) != null) {
                    sh0.f.a(fVar3, qb2.ae.f334170a.i(str, 2), false, false, 4, null);
                }
            }
        }
        ni0.s sVarT14 = t1();
        if (sVarT14 != null && (fVar2 = sVarT14.f221503t) != null) {
            ((sh0.t) fVar2).i(qb2.nc.f334681a.F());
        }
        ni0.s sVarT15 = t1();
        if (sVarT15 != null && (fVar = sVarT15.f221503t) != null) {
            ((sh0.t) fVar).j(qb2.nc.f334681a.G());
        }
        ni0.s sVarT16 = t1();
        if (sVarT16 != null) {
            LivePreviewView livePreviewView = this.f107731q;
            qb2.nc ncVar = qb2.nc.f334681a;
            sh0.h.d(sVarT16, livePreviewView, qb2.nc.f334711w, 0, 4, null);
        }
    }

    public final void v1() {
        vh0.p pVar;
        ni0.s sVarT1 = t1();
        if (sVarT1 != null) {
            sVarT1.f221505u = this.f107731q;
        }
        ni0.s sVarT12 = t1();
        if (sVarT12 != null) {
            ni0.s sVarT13 = t1();
            sVarT12.K0((sVarT13 == null || (pVar = sVarT13.D) == null) ? null : pVar.f381732f);
        }
    }
}
