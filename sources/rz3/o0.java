package rz3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveTranslateLayout f351208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ImproveTranslateLayout improveTranslateLayout) {
        super(0);
        this.f351208d = improveTranslateLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$resultTv$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$resultTv$2");
        TextView textView = (TextView) this.f351208d.findViewById(R.id.nc7);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$resultTv$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$resultTv$2");
        return textView;
    }
}
