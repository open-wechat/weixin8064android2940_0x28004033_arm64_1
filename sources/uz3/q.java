package uz3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import iv3.f4;
import mt3.a1;
import org.json.JSONException;
import qu3.j1;

/* loaded from: classes4.dex */
public class q implements vu3.e {

    /* renamed from: a */
    public final /* synthetic */ FullCardAdTimeLineItemNew f377151a;

    public q(FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew) {
        this.f377151a = fullCardAdTimeLineItemNew;
    }

    @Override // vu3.e
    public void a(int i16, boolean z16) throws JSONException {
        String str;
        String str2;
        l1 l1Var;
        SnsAdCardVideoEndView snsAdCardVideoEndView;
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8");
        FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew = this.f377151a;
        int duration = z16 ? fullCardAdTimeLineItemNew.f159407u.H0.f386232w.getDuration() / 1000 : fullCardAdTimeLineItemNew.f159407u.H0.f386224o.f158536g.getDurationMs() / 1000;
        long j16 = fullCardAdTimeLineItemNew.f159410x.field_snsId;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        com.tencent.mm.plugin.sns.storage.n nVar = fullCardAdTimeLineItemNew.A;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsInfo snsInfo = fullCardAdTimeLineItemNew.f159410x;
        long j17 = i16;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markStartTimeMs("doOnVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        pp ppVar = fullCardAdTimeLineItemNew.f159344h;
        if (ppVar == null || (l1Var = ppVar.f160244b) == null || l1Var.f159688c == null || snsInfo == null) {
            str = d4.COL_UPDATETIME;
            str2 = "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8";
            SnsMethodCalculate.markEndTimeMs("doOnVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        } else {
            if ((nVar == null || nVar.endCoverViewInfo == null) && (snsAdCardVideoEndView = fullCardAdTimeLineItemNew.f159407u.H0.f386225p) != null && snsAdCardVideoEndView.getVisibility() == 0) {
                fullCardAdTimeLineItemNew.f159407u.H0.f386225p.c(false);
            }
            a1 a1Var = fullCardAdTimeLineItemNew.f159344h.f160244b.f159688c;
            str = d4.COL_UPDATETIME;
            str2 = "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8";
            a1Var.v(snsInfo.field_snsId);
            fullCardAdTimeLineItemNew.f159344h.f160244b.f159688c.y(snsInfo.field_snsId, j17);
            if (!fullCardAdTimeLineItemNew.f159344h.f160244b.f159688c.o(j16)) {
                a1 a1Var2 = fullCardAdTimeLineItemNew.f159344h.f160244b.f159688c;
                boolean z17 = x8.f182599a;
                a1Var2.A(j16, SystemClock.elapsedRealtime());
                fullCardAdTimeLineItemNew.f159344h.f160244b.f159688c.B(j16, duration, true);
                fullCardAdTimeLineItemNew.f159344h.f160244b.f159688c.d(j16, j16);
            }
            int i17 = (int) j17;
            vu3.d dVar = fullCardAdTimeLineItemNew.f159407u.H0;
            j1.c(nVar, i17, dVar.f386222m, dVar.f386223n);
            f4.c(i17, fullCardAdTimeLineItemNew.f159407u.H0, snsInfo);
            mv3.e eVar = fullCardAdTimeLineItemNew.f159412z.f386243h;
            if (eVar != null) {
                eVar.c(j17);
            }
            SnsMethodCalculate.markStartTimeMs("dispatchVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            vz3.l lVar = fullCardAdTimeLineItemNew.H;
            if (lVar != null) {
                lVar.h(j17, duration);
            }
            SnsMethodCalculate.markEndTimeMs("dispatchVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            SnsMethodCalculate.markEndTimeMs("doOnVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        }
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    @Override // vu3.e
    public void b(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "onStart, isOnlineVideoView=" + z16 + ", duration=" + i16 + ", hash=" + this.f377151a.hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8");
    }

    @Override // vu3.e
    public void c() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        this.f377151a.J();
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8");
    }

    @Override // vu3.e
    public void d(boolean z16) {
        boolean z17;
        l1 l1Var;
        a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "onCompletion, isOnlineVideoView=" + z16 + ", hash=" + this.f377151a.hashCode(), null);
        FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew = this.f377151a;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        com.tencent.mm.plugin.sns.storage.n nVar = fullCardAdTimeLineItemNew.A;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markStartTimeMs("isNeedReplayVideo", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        if (fullCardAdTimeLineItemNew.f159408v && nVar != null && nVar.endCoverViewInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isNeedReplayVideo", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            z17 = true;
        } else {
            SnsMethodCalculate.markEndTimeMs("isNeedReplayVideo", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            z17 = false;
        }
        if (z17) {
            this.f377151a.f159412z.j(z16);
        }
        FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew2 = this.f377151a;
        pp ppVar = fullCardAdTimeLineItemNew2.f159344h;
        long j16 = fullCardAdTimeLineItemNew2.f159410x.field_snsId;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        com.tencent.mm.plugin.sns.storage.n nVar2 = fullCardAdTimeLineItemNew2.A;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markStartTimeMs("doOnVideoCompletion", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "doOnVideoCompletion, ret=0", null);
        mv3.e eVar = fullCardAdTimeLineItemNew2.f159412z.f386243h;
        if (eVar != null) {
            eVar.b();
        }
        x3.h(new p(fullCardAdTimeLineItemNew2, nVar2));
        if (ppVar == null || (l1Var = ppVar.f160244b) == null || (a1Var = l1Var.f159688c) == null) {
            SnsMethodCalculate.markEndTimeMs("doOnVideoCompletion", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        } else {
            a1Var.b(j16);
            SnsMethodCalculate.markEndTimeMs("doOnVideoCompletion", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$8");
    }
}
