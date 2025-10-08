package rz3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveTranslateLayout f351202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ImproveTranslateLayout improveTranslateLayout) {
        super(0);
        this.f351202d = improveTranslateLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$brandWordingTv$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$brandWordingTv$2");
        TextView textView = (TextView) this.f351202d.findViewById(R.id.nc6);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$brandWordingTv$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTranslateLayout$brandWordingTv$2");
        return textView;
    }
}
