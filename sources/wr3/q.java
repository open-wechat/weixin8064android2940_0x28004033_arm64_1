package wr3;

import com.tencent.mm.kiss.widget.textview.PLSysTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vr3.r;

/* loaded from: classes4.dex */
public final class q extends e {

    /* renamed from: b */
    public final vr3.n f416834b;

    /* renamed from: c */
    public final r f416835c;

    public q(vr3.n mViewHolder, r mDataProvider) {
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        this.f416834b = mViewHolder;
        this.f416835c = mDataProvider;
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
        return "TimeElement";
    }

    @Override // wr3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
    }

    @Override // wr3.e
    public void d() {
        SnsMethodCalculate.markStartTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
        vr3.n nVar = this.f416834b;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getPublishTimeText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        PLSysTextView pLSysTextView = nVar.f385674l;
        SnsMethodCalculate.markEndTimeMs("getPublishTimeText", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (pLSysTextView != null) {
            ur3.b bVar = (ur3.b) this.f416835c;
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getTimeString", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            vs vsVar = bVar.f375256b;
            String str = vsVar != null ? vsVar.f160862p : null;
            if (str == null) {
                str = "";
            }
            SnsMethodCalculate.markEndTimeMs("getTimeString", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            pLSysTextView.setText(str);
        }
        SnsMethodCalculate.markEndTimeMs("updateAlways", "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
    }

    @Override // wr3.e
    public void e() {
        SnsMethodCalculate.markStartTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
        SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.TimeElement");
    }
}
