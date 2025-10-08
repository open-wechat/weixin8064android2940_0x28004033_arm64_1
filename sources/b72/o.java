package b72;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import java.util.ArrayList;
import java.util.HashMap;
import yc2.p0;
import yc2.q1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes9.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12898d;

    public o(AnchorMilestoneShareView anchorMilestoneShareView) {
        this.f12898d = anchorMilestoneShareView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12898d;
        LiveRoomController liveRoomController = anchorMilestoneShareView.f105708d;
        if (liveRoomController == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ld2.u.d(liveRoomController, null, null, new n(anchorMilestoneShareView, null), 3, null);
        z currentPostExtraInfo = anchorMilestoneShareView.getCurrentPostExtraInfo();
        if (currentPostExtraInfo == null || (str = currentPostExtraInfo.f12930a) == null) {
            str = "";
        }
        p0 p0Var = (p0) n0.c(p0.class);
        q1 q1Var = q1.f434296j2;
        LiveRoomController liveRoomController2 = anchorMilestoneShareView.f105708d;
        if (liveRoomController2 == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        String str2 = ((v0) liveRoomController2.business(v0.class)).f444185n;
        LiveRoomController liveRoomController3 = anchorMilestoneShareView.f105708d;
        if (liveRoomController3 == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        long j16 = ((x0) liveRoomController3.business(x0.class)).f444317q.getLong(0);
        HashMap map = new HashMap();
        map.put("milestone", str);
        p0Var.ge(q1Var, str2, j16, map);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
