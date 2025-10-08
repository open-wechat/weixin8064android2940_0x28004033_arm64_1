package hv3;

import com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SeekBarView f265339d;

    /* renamed from: e */
    public final /* synthetic */ int f265340e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(SeekBarView seekBarView, int i16) {
        super(0);
        this.f265339d = seekBarView;
        this.f265340e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$convertToXmlPxInt$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$convertToXmlPxInt$1");
        int i16 = SeekBarView.f153533w;
        SnsMethodCalculate.markStartTimeMs("access$get_convertToXmlPx$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
        l lVar = this.f265339d.f153543p;
        SnsMethodCalculate.markEndTimeMs("access$get_convertToXmlPx$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
        Integer numValueOf = Integer.valueOf((int) (lVar != null ? ((Number) lVar.invoke(Integer.valueOf(this.f265340e))).floatValue() : 0.0f));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$convertToXmlPxInt$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$convertToXmlPxInt$1");
        return numValueOf;
    }
}
