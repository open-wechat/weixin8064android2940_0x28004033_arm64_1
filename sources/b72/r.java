package b72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12902d;

    public r(AnchorMilestoneShareView anchorMilestoneShareView) {
        this.f12902d = anchorMilestoneShareView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12902d;
        LiveRoomController liveRoomController = anchorMilestoneShareView.f105708d;
        if (liveRoomController == null) {
            kotlin.jvm.internal.o.o("controller");
            throw null;
        }
        ld2.u.d(liveRoomController, null, null, new q(anchorMilestoneShareView, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
