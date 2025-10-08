package p04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSelectVisibleRangeUI f323564d;

    public a(BaseSelectVisibleRangeUI baseSelectVisibleRangeUI) {
        this.f323564d = baseSelectVisibleRangeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$10");
        ((kz2.b) lz2.a.a()).getClass();
        kz2.r.aa().G0();
        ArrayList arrayList = (ArrayList) ((kz2.b) lz2.a.a()).d();
        int i16 = BaseSelectVisibleRangeUI.E;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        BaseSelectVisibleRangeUI baseSelectVisibleRangeUI = this.f323564d;
        baseSelectVisibleRangeUI.f160810g = arrayList;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        baseSelectVisibleRangeUI.f160818r.l(BaseSelectVisibleRangeUI.N6(baseSelectVisibleRangeUI));
        baseSelectVisibleRangeUI.f160818r.notifyDataSetChanged();
        SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        baseSelectVisibleRangeUI.f160825y = null;
        SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$10");
    }
}
