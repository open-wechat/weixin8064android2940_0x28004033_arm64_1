package xz3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import au3.l;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.n;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import nr3.p5;
import pw3.p;
import uq3.k0;
import uq3.w;

/* loaded from: classes4.dex */
public final class d implements t2 {

    /* renamed from: a */
    public final /* synthetic */ g f428518a;

    /* renamed from: b */
    public final /* synthetic */ SnsInfo f428519b;

    /* renamed from: c */
    public final /* synthetic */ k0 f428520c;

    /* renamed from: d */
    public final /* synthetic */ Context f428521d;

    public d(g gVar, SnsInfo snsInfo, k0 k0Var, Context context) {
        this.f428518a = gVar;
        this.f428519b = snsInfo;
        this.f428520c = k0Var;
        this.f428521d = context;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.t2
    public void a() {
        f9 f9Var;
        View view;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$enableGestureDraw$1");
        g gVar = this.f428518a;
        m2.j(gVar.j(), "onClick", null);
        vu3.d dVarA = gVar.A();
        if (dVarA != null && (f9Var = dVarA.f386224o) != null && (view = f9Var.f158533d) != null) {
            view.performClick();
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$enableGestureDraw$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.t2
    public void b(List list) {
        View view;
        View view2;
        SnsMethodCalculate.markStartTimeMs("onGestureEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$enableGestureDraw$1");
        g gVar = this.f428518a;
        m2.j(gVar.j(), "onGestureEnd", null);
        String strJ = gVar.j();
        SnsInfo snsInfo = this.f428519b;
        k0 k0Var = this.f428520c;
        Context context = this.f428521d;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    SnsMethodCalculate.markStartTimeMs("access$getMAdGestureContainer$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                    AdGestureFrameLayout adGestureFrameLayout = gVar.f428534y;
                    SnsMethodCalculate.markEndTimeMs("access$getMAdGestureContainer$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                    if (adGestureFrameLayout != null) {
                        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                        int i16 = gVar.f428528s;
                        int i17 = i16 == 0 ? 1 : 2;
                        vu3.d dVarA = gVar.A();
                        int height = 0;
                        int width = (dVarA == null || (view2 = dVarA.f386235z) == null) ? 0 : view2.getWidth();
                        vu3.d dVarA2 = gVar.A();
                        if (dVarA2 != null && (view = dVarA2.f386235z) != null) {
                            height = view.getHeight();
                        }
                        boolean zA = p5.a(snsInfo, list, k0Var, i17, width, height);
                        m2.j(gVar.j(), "confirmOpenGestureLandingPage is " + zA + ", scene is " + i17 + ", path size is " + list.size(), null);
                        if (zA) {
                            n nVar = snsInfo.getAdXml().adFullCardInfo;
                            AdClickActionInfo adClickActionInfo = nVar != null ? nVar.gestureClickActionInfo : null;
                            if (adClickActionInfo == null) {
                                m2.e(gVar.j(), "gestureClickActionInfo is null", null);
                                SnsMethodCalculate.markEndTimeMs("onGestureEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$enableGestureDraw$1");
                                return;
                            }
                            w wVar = snsInfo.getAdXml().adEggAnimationInfo;
                            adClickActionInfo.f152819a = 31;
                            m2.j(gVar.j(), "onGestureEnd and confirmOpenGestureLandingPage", null);
                            vq3.g gVar2 = new vq3.g();
                            vq3.f fVar = gVar2.f385518a;
                            SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            gVar2.f(i16);
                            gVar2.e(snsInfo);
                            gVar2.c(adClickActionInfo);
                            SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            gVar2.d(gVar.f428526q);
                            gVar2.a(wVar);
                            SnsMethodCalculate.markStartTimeMs("access$getMCardAnimPrepareListener$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            l lVar = gVar.B;
                            SnsMethodCalculate.markEndTimeMs("access$getMCardAnimPrepareListener$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            gVar2.b(lVar);
                            vu3.d dVarA3 = gVar.A();
                            SnsMethodCalculate.markStartTimeMs("fullCardWrapViewHolder", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            fVar.f385517i = dVarA3;
                            SnsMethodCalculate.markEndTimeMs("fullCardWrapViewHolder", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            SnsMethodCalculate.markStartTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            SnsMethodCalculate.markEndTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                            com.tencent.mm.plugin.sns.ui.listener.i iVar = gVar.f428527r;
                            SnsMethodCalculate.markStartTimeMs("timelineClickListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            fVar.f385516h = iVar;
                            SnsMethodCalculate.markEndTimeMs("timelineClickListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            gVar2.g(context instanceof Activity ? (Activity) context : null);
                        }
                    }
                }
            } catch (Throwable th6) {
                p.c(strJ, th6);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onGestureEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$enableGestureDraw$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.t2
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onGestureStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$enableGestureDraw$1");
        m2.j(this.f428518a.j(), "onGestureStart", null);
        SnsMethodCalculate.markEndTimeMs("onGestureStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$enableGestureDraw$1");
    }
}
