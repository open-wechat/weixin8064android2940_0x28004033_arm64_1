package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f350711d;

    public h0(l0 l0Var) {
        this.f350711d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        vu3.d dVar;
        SnsAdCardVideoEndView snsAdCardVideoEndView;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$4");
        l0 l0Var = this.f350711d;
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkShowEndView", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        try {
            dVar = l0Var.f350733t;
            snsAdCardVideoEndView = dVar.f386225p;
        } catch (Exception e16) {
            m2.e("MicroMsg.FullCardAdDetailItemNew", "handleVideoCompletion, exp" + e16.toString(), null);
        }
        if (snsAdCardVideoEndView == null) {
            m2.j("MicroMsg.FullCardAdDetailItemNew", "checkShowEndView, viewHolder.videoEndView==null", null);
            SnsMethodCalculate.markEndTimeMs("checkShowEndView", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$4");
        }
        com.tencent.mm.plugin.sns.storage.n nVar = l0Var.f350730q;
        if (nVar == null || nVar.endCoverViewInfo == null) {
            snsAdCardVideoEndView.c(false);
        } else {
            if (dVar.T.f386203c) {
                snsAdCardVideoEndView.setBlurBkg(dVar.f386232w.getInnerVideoView());
            } else {
                snsAdCardVideoEndView.setBlurBkg(dVar.f386224o.f158536g.getInnerVideoView());
            }
            l0Var.f350733t.f386225p.d();
            l0Var.f350733t.f386225p.f(true);
            l0Var.f350732s = true;
            vu3.d dVar2 = l0Var.f350733t;
            if (!dVar2.T.f386203c) {
                dVar2.f386224o.f158536g.k(0, false);
            } else if (dVar2.f386232w.getInnerVideoView() instanceof ThumbPlayerVideoView) {
                l0Var.f350733t.f386232w.J(0, false);
                l0Var.f350733t.f386232w.C();
            }
            l0Var.f350734u.h(l0Var.f350733t.T.f386203c, true);
            SnsMethodCalculate.markStartTimeMs("onEndViewShow", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            vz3.l lVar = l0Var.f350735v;
            if (lVar instanceof vz3.k) {
                ((vz3.k) lVar).t(l0Var.f350733t, false);
            }
            SnsMethodCalculate.markEndTimeMs("onEndViewShow", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            x3.i(new j0(l0Var), l0Var.f350730q.endCoverViewInfo.f160189d);
        }
        SnsMethodCalculate.markEndTimeMs("checkShowEndView", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$4");
    }
}
