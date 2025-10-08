package b72;

import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import java.util.ArrayList;
import java.util.HashMap;
import oh5.f0;
import ph5.n0;
import yc2.p0;
import yc2.q1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12929e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AnchorMilestoneShareView anchorMilestoneShareView, String str) {
        super(2);
        this.f12928d = anchorMilestoneShareView;
        this.f12929e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ArrayList toUserList = (ArrayList) obj2;
        kotlin.jvm.internal.o.g(toUserList, "toUserList");
        String strE0 = n0.e0(toUserList, "#", null, null, 0, null, null, 62, null);
        int i16 = AnchorMilestoneShareView.f105707t;
        HashMap map = new HashMap();
        map.put("milestone", this.f12929e);
        if (iIntValue == 0) {
            map.put("share_type", "1");
            map.put("share_username", strE0);
        } else if (iIntValue == 1) {
            map.put("share_type", "2");
        }
        p0 p0Var = (p0) bv4.n0.c(p0.class);
        q1 q1Var = q1.f434297k2;
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12928d;
        LiveRoomController liveRoomController = anchorMilestoneShareView.f105708d;
        if (liveRoomController == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        String str = ((v0) liveRoomController.business(v0.class)).f444185n;
        LiveRoomController liveRoomController2 = anchorMilestoneShareView.f105708d;
        if (liveRoomController2 != null) {
            p0Var.ge(q1Var, str, ((x0) liveRoomController2.business(x0.class)).f444317q.getLong(0), map);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("controller");
        throw null;
    }
}
