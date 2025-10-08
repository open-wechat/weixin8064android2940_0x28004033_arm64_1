package nw3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsCoverDefaultView f314878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(SnsCoverDefaultView snsCoverDefaultView) {
        super(0);
        this.f314878d = snsCoverDefaultView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$changeCoverTxt$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$changeCoverTxt$2");
        TextView textView = (TextView) this.f314878d.findViewById(R.id.n7j);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$changeCoverTxt$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$changeCoverTxt$2");
        return textView;
    }
}
