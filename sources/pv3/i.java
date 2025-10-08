package pv3;

import com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class i implements j {
    public i(AdDragViewContainer adDragViewContainer) {
    }

    @Override // pv3.j
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onDragHit", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
        m2.j("AdDragViewContainer", "onDragHit", null);
        SnsMethodCalculate.markEndTimeMs("onDragHit", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
    }

    @Override // pv3.j
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onDragStart", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
        m2.j("AdDragViewContainer", "onDragStart", null);
        SnsMethodCalculate.markEndTimeMs("onDragStart", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
    }

    @Override // pv3.j
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onDragSucc", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
        m2.j("AdDragViewContainer", "onDragSucc", null);
        SnsMethodCalculate.markEndTimeMs("onDragSucc", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
    }

    @Override // pv3.j
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDragCancel", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
        m2.j("AdDragViewContainer", "onDragCancel", null);
        SnsMethodCalculate.markEndTimeMs("onDragCancel", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer$7");
    }
}
