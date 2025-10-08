package vz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import nr3.p5;
import pw3.x0;
import uq3.w;

/* loaded from: classes4.dex */
public class h implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f387563a;

    public h(i iVar) {
        this.f387563a = iVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.t2
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1$1");
        x0.q(true);
        i iVar = this.f387563a;
        k.s(iVar.f387567g).setBackgroundColor(0);
        iVar.f387566f.f386224o.f158533d.performClick();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.t2
    public void b(List list) {
        SnsMethodCalculate.markStartTimeMs("onGestureEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1$1");
        boolean z16 = true;
        x0.q(true);
        i iVar = this.f387563a;
        k kVar = iVar.f387567g;
        k kVar2 = iVar.f387567g;
        k.s(kVar).setBackgroundColor(0);
        if (list.size() > 0) {
            try {
                try {
                    int i16 = kVar2.f387548n == 0 ? 1 : 2;
                    boolean zA = p5.a(iVar.f387564d, list, iVar.f387565e, i16, k.s(kVar2).getWidth(), k.s(kVar2).getHeight());
                    m2.j("GestureAdBusiness", "confirmOpenGestureLandingPage=" + zA + ", scene=" + i16, null);
                    if (zA) {
                        com.tencent.mm.plugin.sns.storage.n nVar = kVar2.f387547m;
                        if (nVar == null || nVar.gestureClickActionInfo == null) {
                            m2.j("GestureAdBusiness", "no gestureClickActionInfo", null);
                            kVar2.r(null);
                            kVar2.l();
                            kVar2.k(25);
                        } else {
                            w wVar = kVar2.f387546i.getAdXml().adEggAnimationInfo;
                            StringBuilder sb6 = new StringBuilder("has gestureClickActionInfo, has animInfo=");
                            if (wVar == null) {
                                z16 = false;
                            }
                            sb6.append(z16);
                            m2.j("GestureAdBusiness", sb6.toString(), null);
                            kVar2.f387547m.gestureClickActionInfo.f152819a = 16;
                            vq3.g gVar = new vq3.g();
                            vq3.f fVar = gVar.f385518a;
                            gVar.f(kVar2.f387548n);
                            gVar.e(kVar2.f387546i);
                            gVar.c(kVar2.f387547m.gestureClickActionInfo);
                            gVar.d(kVar2.f387542e);
                            gVar.a(wVar);
                            gVar.b(kVar2.f387550p);
                            vu3.d dVar = iVar.f387566f;
                            SnsMethodCalculate.markStartTimeMs("fullCardWrapViewHolder", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            fVar.f385517i = dVar;
                            SnsMethodCalculate.markEndTimeMs("fullCardWrapViewHolder", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            com.tencent.mm.plugin.sns.ui.listener.i iVar2 = kVar2.f387545h;
                            SnsMethodCalculate.markStartTimeMs("timelineClickListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            fVar.f385516h = iVar2;
                            SnsMethodCalculate.markEndTimeMs("timelineClickListener", "com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI$Builder");
                            gVar.g(kVar2.f387541d);
                        }
                        x0.H0(new long[]{20, 100});
                    }
                } catch (Exception e16) {
                    m2.n("GestureAdBusiness", e16, "recog gesture error!", new Object[0]);
                }
                k.s(kVar2).a();
            } catch (Throwable th6) {
                k.s(kVar2).a();
                SnsMethodCalculate.markEndTimeMs("onGestureEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1$1");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onGestureEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.t2
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onGestureStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1$1");
        x0.q(false);
        i iVar = this.f387563a;
        k.s(iVar.f387567g).setBackgroundColor(iVar.f387567g.f387541d.getResources().getColor(R.color.f36332a52));
        SnsMethodCalculate.markEndTimeMs("onGestureStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1$1");
    }
}
