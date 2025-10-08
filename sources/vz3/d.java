package vz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.x0;

/* loaded from: classes4.dex */
public class d implements pv3.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f387551a;

    public d(f fVar) {
        this.f387551a = fVar;
    }

    @Override // pv3.j
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onDragHit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
        m2.j("DragAdBusiness", "onDragHit", null);
        SnsMethodCalculate.markEndTimeMs("onDragHit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
    }

    @Override // pv3.j
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onDragStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
        f fVar = this.f387551a;
        f.s(fVar).f331134b++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        fVar.D = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        m2.j("DragAdBusiness", "onDragStart, dragCount=" + f.s(fVar).f331134b, null);
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        boolean z16 = fVar.f387562z;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
            fVar.f387562z = false;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
            long j16 = fVar.B;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
            if (j16 > 0) {
                pv3.a aVarS = f.s(fVar);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
                long j17 = fVar.B;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
                aVarS.f331136d = ((int) (jCurrentTimeMillis2 - j17)) + 500;
            } else {
                m2.e("DragAdBusiness", "mVideoStartPlayTime==0", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDragStart", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
    }

    @Override // pv3.j
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onDragSucc", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
        f fVar = this.f387551a;
        fVar.r(null);
        x0.H0(new long[]{20, 100});
        fVar.l();
        fVar.k(42);
        f.s(fVar).f331135c++;
        m2.j("DragAdBusiness", "onDragSucc=" + f.s(fVar).f331135c + ", duration=" + f.t(fVar) + ", totalDuration=" + f.s(fVar).f331133a + ", firstJumplayTime=" + f.s(fVar).f331136d, null);
        SnsMethodCalculate.markEndTimeMs("onDragSucc", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
    }

    @Override // pv3.j
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDragCancel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
        f fVar = this.f387551a;
        m2.j("DragAdBusiness", "onDragCancel, duration=" + f.t(fVar) + ", totalDuration=" + f.s(fVar).f331133a, null);
        SnsMethodCalculate.markEndTimeMs("onDragCancel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness$1");
    }
}
