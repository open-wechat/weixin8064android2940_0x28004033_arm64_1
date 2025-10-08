package rz3;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveRecyclerView f351182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f351184f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f351185g;

    public g0(ImproveRecyclerView improveRecyclerView, int i16, int i17, int i18) {
        this.f351182d = improveRecyclerView;
        this.f351183e = i16;
        this.f351184f = i17;
        this.f351185g = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView$safeForceScrollToPosition$2$onGlobalLayout$1");
        ImproveRecyclerView improveRecyclerView = this.f351182d;
        int i16 = this.f351183e;
        h3 h3VarO0 = improveRecyclerView.o0(i16);
        int top = (h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : view.getTop();
        StringBuilder sb6 = new StringBuilder("forceScrollToPosition view:");
        sb6.append(h3VarO0 != null ? h3VarO0.itemView : null);
        sb6.append(" offset:");
        sb6.append(top);
        m2.j("MicroMsg.Improve.RecyclerView", sb6.toString(), null);
        int i17 = this.f351184f;
        if (top == i17) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView$safeForceScrollToPosition$2$onGlobalLayout$1");
            return;
        }
        int i18 = this.f351185g + 1;
        SnsMethodCalculate.markStartTimeMs("access$safeForceScrollToPosition", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView");
        improveRecyclerView.f1(i16, i17, i18);
        SnsMethodCalculate.markEndTimeMs("access$safeForceScrollToPosition", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView$safeForceScrollToPosition$2$onGlobalLayout$1");
    }
}
