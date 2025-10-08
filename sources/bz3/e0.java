package bz3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ImproveHeaderUIC improveHeaderUIC) {
        super(0);
        this.f18768d = improveHeaderUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$nickNameTxt$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$nickNameTxt$2");
        TextView textView = (TextView) ImproveHeaderUIC.access$getHeadLayout(this.f18768d).findViewById(R.id.f43091ml3);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$nickNameTxt$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$nickNameTxt$2");
        return textView;
    }
}
