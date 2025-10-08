package qu3;

import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FollowUserEvent f340256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f340257e;

    public c(ActionBtnFollowFinderHelper$FollowUserEventListener actionBtnFollowFinderHelper$FollowUserEventListener, FollowUserEvent followUserEvent, d dVar) {
        this.f340256d = followUserEvent;
        this.f340257e = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener$1");
        boolean z16 = this.f340256d.f51691g.f214637c;
        d dVar = this.f340257e;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsInfo snsInfo = dVar.f340268d;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            s.a(snsInfo, dVar.b(), 0, 1);
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markStartTimeMs("refreshActionBtn", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            au3.k kVar = dVar.f340280p;
            if (kVar != null) {
                kVar.a(dVar.f340269e);
            }
            SnsMethodCalculate.markEndTimeMs("refreshActionBtn", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            SnsInfo snsInfo2 = dVar.f340268d;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            s.a(snsInfo2, dVar.b(), 1, 1);
        }
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = dVar.f340266b;
        if (i1Var != null && i1Var.i()) {
            dVar.f340266b.t();
        }
        SnsMethodCalculate.markEndTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        dVar.c();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener$1");
    }
}
