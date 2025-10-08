package uz3;

import com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew;
import com.tencent.mm.plugin.sns.ui.item.a0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.n f377149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FullCardAdTimeLineItemNew f377150e;

    public p(FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew, com.tencent.mm.plugin.sns.storage.n nVar) {
        this.f377150e = fullCardAdTimeLineItemNew;
        this.f377149d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$7");
        FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew = this.f377150e;
        com.tencent.mm.plugin.sns.storage.n nVar = this.f377149d;
        fullCardAdTimeLineItemNew.getClass();
        SnsMethodCalculate.markStartTimeMs("checkShowEndView", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        try {
        } catch (Exception e16) {
            m2.e("MicroMsg.FullCardAdTimeLineItemNew", "handleVideoCompletion, exp" + e16.toString(), null);
        }
        if (fullCardAdTimeLineItemNew.f159407u.H0.f386225p == null) {
            m2.j("MicroMsg.FullCardAdTimeLineItemNew", "checkShowEndView, videoEndView==null", null);
            SnsMethodCalculate.markEndTimeMs("checkShowEndView", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$7");
        }
        if (nVar == null || nVar.endCoverViewInfo == null || !fullCardAdTimeLineItemNew.f159408v) {
            fullCardAdTimeLineItemNew.f159407u.H0.f386225p.c(false);
        } else {
            vu3.d dVar = fullCardAdTimeLineItemNew.f159407u.H0;
            if (dVar.T.f386203c) {
                dVar.f386225p.setBlurBkg(dVar.f386232w.getInnerVideoView());
            } else {
                dVar.f386225p.setBlurBkg(dVar.f386224o.f158536g.getInnerVideoView());
            }
            fullCardAdTimeLineItemNew.f159407u.H0.f386225p.d();
            fullCardAdTimeLineItemNew.f159407u.H0.f386225p.f(true);
            fullCardAdTimeLineItemNew.f159409w = true;
            a0 a0Var = fullCardAdTimeLineItemNew.f159407u;
            vu3.d dVar2 = a0Var.H0;
            if (!dVar2.T.f386203c) {
                a0Var.f159365f0.f158536g.k(0, false);
            } else if (dVar2.f386232w.getInnerVideoView() instanceof ThumbPlayerVideoView) {
                fullCardAdTimeLineItemNew.f159407u.H0.f386232w.J(0, false);
                fullCardAdTimeLineItemNew.f159407u.H0.f386232w.C();
            }
            fullCardAdTimeLineItemNew.f159412z.h(fullCardAdTimeLineItemNew.f159407u.H0.T.f386203c, true);
            fullCardAdTimeLineItemNew.H();
            fullCardAdTimeLineItemNew.f159406t.postDelayed(new o(fullCardAdTimeLineItemNew), nVar.endCoverViewInfo.f160189d);
        }
        SnsMethodCalculate.markEndTimeMs("checkShowEndView", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$7");
    }
}
