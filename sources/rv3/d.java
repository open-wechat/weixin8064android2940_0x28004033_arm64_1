package rv3;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f350059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(0);
        this.f350059d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$mHighLightTitle$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$mHighLightTitle$2");
        SnsMethodCalculate.markStartTimeMs("access$getMHighlightTagView$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        FrameLayout frameLayout = this.f350059d.f350113s;
        SnsMethodCalculate.markEndTimeMs("access$getMHighlightTagView$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent");
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.s6i) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$mHighLightTitle$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagComponent$mHighLightTitle$2");
        return textView;
    }
}
