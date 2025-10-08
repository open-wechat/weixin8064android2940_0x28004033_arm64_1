package p04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f323565d;

    /* renamed from: e */
    public final /* synthetic */ BaseSelectVisibleRangeUI f323566e;

    public c(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI, int i16) {
        this.f323566e = baseSelectVisibleRangeUI;
        this.f323565d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$12");
        this.f323566e.f160809f.d(this.f323565d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$12");
    }
}
