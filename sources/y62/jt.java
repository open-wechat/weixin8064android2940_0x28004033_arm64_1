package y62;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import wq4.v61;

/* loaded from: classes.dex */
public final class jt extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f431035m;

    /* renamed from: n, reason: collision with root package name */
    public View f431036n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431035m = "LiveVipTagController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        View viewG3 = G3(R.id.fod, R.id.fob);
        this.f431036n = viewG3;
        if (viewG3 != null) {
            boolean z16 = ((h62.a0) business(h62.a0.class)).f259235i;
            boolean z17 = ((h62.a0) business(h62.a0.class)).f259233g;
            com.tencent.mm.sdk.platformtools.m2.j(this.f431035m, "[onLiveActivate] isVipLive:" + z16 + ", isVisitorVip:" + z17, null);
            View viewFindViewById = viewG3.findViewById(R.id.foc);
            x52.nl nlVar = x52.nl.f420402a;
            if (!((Boolean) ((q32.a) ((oh5.n) x52.nl.f420448f5).getValue()).p()).booleanValue() && (!z16 || !z17)) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewG3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveVipTagController", "onLiveStart", "(Lcom/tencent/mm/protocal/protobuf/FinderJoinLiveResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewG3, "com/tencent/mm/plugin/finder/live/controller/LiveVipTagController", "onLiveStart", "(Lcom/tencent/mm/protocal/protobuf/FinderJoinLiveResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewG3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveVipTagController", "onLiveStart", "(Lcom/tencent/mm/protocal/protobuf/FinderJoinLiveResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewG3, "com/tencent/mm/plugin/finder/live/controller/LiveVipTagController", "onLiveStart", "(Lcom/tencent/mm/protocal/protobuf/FinderJoinLiveResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + com.tencent.mm.ui.nk.c(viewG3.getContext()));
            }
            viewG3.setOnTouchListener(new gt(viewG3));
            ld2.u.p(this, null, null, new ht(viewG3, null), 3, null);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f431036n = null;
    }
}
