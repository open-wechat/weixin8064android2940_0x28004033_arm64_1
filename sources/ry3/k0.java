package ry3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import iv3.f4;
import mt3.a1;
import qu3.j1;

/* loaded from: classes4.dex */
public class k0 implements vu3.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f350727a;

    public k0(l0 l0Var) {
        this.f350727a = l0Var;
    }

    @Override // vu3.e
    public void a(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
        l0 l0Var = this.f350727a;
        int duration = z16 ? l0.l(l0Var).f386232w.getDuration() / 1000 : l0.l(l0Var).f386224o.f158536g.getDurationMs() / 1000;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doOnVideoPlaying", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        long j16 = l0Var.f350792e.field_snsId;
        a1 a1Var = l0Var.f350731r;
        if (a1Var != null) {
            a1Var.v(j16);
            a1Var.y(j16, i16);
            if (!a1Var.o(j16)) {
                boolean z17 = x8.f182599a;
                a1Var.A(j16, SystemClock.elapsedRealtime());
                a1Var.B(j16, duration, true);
                a1Var.d(j16, j16);
            }
        }
        com.tencent.mm.plugin.sns.storage.n nVar = l0Var.f350730q;
        vu3.d dVar = l0Var.f350733t;
        j1.c(nVar, i16, dVar.f386222m, dVar.f386223n);
        f4.c(i16, l0Var.f350733t, l0Var.f350792e);
        mv3.e eVar = l0Var.f350734u.f386243h;
        if (eVar != null) {
            eVar.c(i16);
        }
        long j17 = i16;
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        vz3.l lVar = l0Var.f350735v;
        if (lVar != null) {
            lVar.h(j17, duration);
        }
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        SnsMethodCalculate.markEndTimeMs("doOnVideoPlaying", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
    }

    @Override // vu3.e
    public void b(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
        m2.j("MicroMsg.FullCardAdDetailItemNew", "onStart, isOnlineVideoView=" + z16 + ", duration=" + i16 + ", hash=" + this.f350727a.hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
    }

    @Override // vu3.e
    public void c() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
    }

    @Override // vu3.e
    public void d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
        StringBuilder sb6 = new StringBuilder("onCompletion, isOnlineVideoView=");
        sb6.append(z16);
        sb6.append(", hash=");
        l0 l0Var = this.f350727a;
        sb6.append(l0Var.hashCode());
        m2.j("MicroMsg.FullCardAdDetailItemNew", sb6.toString(), null);
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doOnVideoCompletion", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        vu3.f fVar = l0Var.f350734u;
        mv3.e eVar = fVar.f386243h;
        if (eVar != null) {
            eVar.b();
        }
        if (l0Var.f350730q.endCoverViewInfo == null) {
            fVar.j(l0Var.f350733t.T.f386203c);
        }
        l0Var.f350731r.b(l0Var.f350792e.field_snsId);
        x3.h(new h0(l0Var));
        SnsMethodCalculate.markEndTimeMs("doOnVideoCompletion", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$7");
    }
}
