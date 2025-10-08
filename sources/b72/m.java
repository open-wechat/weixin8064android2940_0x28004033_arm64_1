package b72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import java.util.HashMap;
import s65.n0;
import yc2.p0;
import yc2.r1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes9.dex */
public final class m extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12895a;

    public m(AnchorMilestoneShareView anchorMilestoneShareView) {
        this.f12895a = anchorMilestoneShareView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String str;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            AnchorMilestoneShareView anchorMilestoneShareView = this.f12895a;
            z currentPostExtraInfo = anchorMilestoneShareView.getCurrentPostExtraInfo();
            if (currentPostExtraInfo == null || (str = currentPostExtraInfo.f12930a) == null) {
                str = "";
            }
            p0 p0Var = (p0) bv4.n0.c(p0.class);
            r1 r1Var = r1.f434419c2;
            LiveRoomController liveRoomController = anchorMilestoneShareView.f105708d;
            if (liveRoomController == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            String str2 = ((v0) liveRoomController.business(v0.class)).f444185n;
            LiveRoomController liveRoomController2 = anchorMilestoneShareView.f105708d;
            if (liveRoomController2 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            long j18 = ((x0) liveRoomController2.business(x0.class)).f444317q.getLong(0);
            HashMap map = new HashMap();
            map.put("milestone", str);
            p0Var.je(r1Var, str2, j18, map);
        }
    }
}
