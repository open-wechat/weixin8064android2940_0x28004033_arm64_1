package p04;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;

/* loaded from: classes4.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseSelectVisibleRangeUI f323575d;

    public k(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        this.f323575d = baseSelectVisibleRangeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$8");
        this.f323575d.c7();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$8");
    }
}
