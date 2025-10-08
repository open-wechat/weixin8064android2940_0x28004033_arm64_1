package uu3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f375918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f375919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f375920f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o0 o0Var, int i16, SnsInfo snsInfo) {
        super(0);
        this.f375918d = o0Var;
        this.f375919e = i16;
        this.f375920f = snsInfo;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayoutM;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$mainElementMeasuredWidth$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$mainElementMeasuredWidth$1");
        SnsMethodCalculate.markStartTimeMs("access$checkMeasureWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        o0 o0Var = this.f375918d;
        o0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkMeasureWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        d3 d3Var = o0Var.f375954y;
        int measuredWidth = (d3Var == null || (frameLayoutM = d3Var.m()) == null) ? 0 : frameLayoutM.getMeasuredWidth();
        int i16 = this.f375919e;
        int iB = (measuredWidth <= 0 || measuredWidth > i16 * 10) ? is4.a.b(o0Var.D(), 302) : measuredWidth;
        String strJ = o0Var.j();
        StringBuilder sb6 = new StringBuilder("checkMeasureWidth, hasMainElement=");
        d3 d3Var2 = o0Var.f375954y;
        sb6.append((d3Var2 != null ? d3Var2.m() : null) != null);
        sb6.append(", hasGridElement=");
        d3 d3Var3 = o0Var.f375954y;
        sb6.append((d3Var3 != null ? d3Var3.j() : null) != null);
        sb6.append(", snsId=");
        SnsInfo snsInfo = this.f375920f;
        sb6.append(pw3.x0.t0(snsInfo.field_snsId));
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        d3 d3Var4 = o0Var.f375954y;
        if ((d3Var4 != null ? d3Var4.m() : null) != null && (measuredWidth <= 0 || measuredWidth > i16 * 10)) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2008, 8);
            pw3.d0.b("error_in_cal_dynamic_view_width", "" + o0Var.f375944o, 1, 0, "snsId=" + snsInfo.getSnsId() + "|measuredWidth=" + measuredWidth);
        }
        SnsMethodCalculate.markEndTimeMs("checkMeasureWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("access$checkMeasureWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        Integer numValueOf = Integer.valueOf(iB);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$mainElementMeasuredWidth$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$mainElementMeasuredWidth$1");
        return numValueOf;
    }
}
