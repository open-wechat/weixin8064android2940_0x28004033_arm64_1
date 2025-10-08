package pq3;

import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.SnsStarListUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsStarListUIC f329970d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(SnsStarListUIC snsStarListUIC) {
        super(0);
        this.f329970d = snsStarListUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$snsSlotLv$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$snsSlotLv$2");
        ListView listView = (ListView) this.f329970d.findViewById(R.id.nb1);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$snsSlotLv$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsStarListUIC$snsSlotLv$2");
        return listView;
    }
}
