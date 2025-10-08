package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class t implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f217624d;

    public t(d0 d0Var) {
        this.f217624d = d0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$1");
        g4Var.clear();
        for (Map.Entry entry : d0.C3(this.f217624d).entrySet()) {
            if (((c) entry.getValue()).show()) {
                g4Var.v(((c) entry.getValue()).a());
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$1");
    }
}
