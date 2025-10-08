package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import wq4.ec1;
import wq4.gp1;
import wq4.v61;

/* loaded from: classes9.dex */
public final class b8 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f430276m;

    /* renamed from: n, reason: collision with root package name */
    public final String f430277n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f430278o;

    /* renamed from: p, reason: collision with root package name */
    public final ConcurrentLinkedQueue f430279p;

    /* renamed from: q, reason: collision with root package name */
    public kotlinx.coroutines.q2 f430280q;

    /* renamed from: r, reason: collision with root package name */
    public d72.c0 f430281r;

    /* renamed from: s, reason: collision with root package name */
    public MMPAGView f430282s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430276m = "Finder.HotCommentAnimationController";
        this.f430277n = "hotcommentanimation";
        this.f430278o = new ArrayList();
        this.f430279p = new ConcurrentLinkedQueue();
    }

    public final void N3(ec1 animationInfo) {
        kotlin.jvm.internal.o.g(animationInfo, "animationInfo");
        StringBuilder sb6 = new StringBuilder("addAnimation ");
        boolean z16 = false;
        sb6.append(animationInfo.getString(0));
        String string = sb6.toString();
        String str = this.f430276m;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f430279p;
        concurrentLinkedQueue.add(animationInfo);
        kotlinx.coroutines.q2 q2Var = this.f430280q;
        if ((q2Var == null || ((kotlinx.coroutines.b3) q2Var).P()) ? false : true) {
            kotlinx.coroutines.q2 q2Var2 = this.f430280q;
            if (q2Var2 != null && !((kotlinx.coroutines.b3) q2Var2).Q()) {
                z16 = true;
            }
            if (z16) {
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "checkStartJob launch, animationPlayQueue size:" + concurrentLinkedQueue.size(), null);
        this.f430280q = ld2.u.p(this, kotlinx.coroutines.p1.f293216c, null, new y7(this, null), 2, null);
    }

    public final void O3() {
        String str = this.f430276m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "checkInitView", null);
        if (!(!this.f430278o.isEmpty())) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkInitView but animationResourceList is empty, ignore", null);
            return;
        }
        View viewG3 = G3(R.id.f4u, R.id.f4t);
        if (viewG3 != null) {
            this.f430281r = new d72.c0(viewG3, this);
            MMPAGView mMPAGView = (MMPAGView) viewG3.findViewById(R.id.h1a);
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(x52.nl.f420402a.a(s65.x5.J1));
            this.f430282s = mMPAGView;
            StringBuilder sb6 = new StringBuilder("checkInitView pagView:");
            MMPAGView mMPAGView2 = this.f430282s;
            sb6.append(mMPAGView2 != null ? mMPAGView2.hashCode() : 0);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        gp1 gp1Var;
        LinkedList list;
        super.onLiveStart(v61Var);
        ArrayList arrayList = this.f430278o;
        arrayList.clear();
        if (v61Var != null && (gp1Var = (gp1) v61Var.getCustom(62)) != null && (list = gp1Var.getList(0)) != null) {
            arrayList.addAll(list);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f430276m, "onLiveStart animationList:".concat(ph5.n0.e0(arrayList, null, null, null, 0, null, z7.f432309d, 31, null)), null);
        O3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        this.f430279p.clear();
        this.f208505i = new a8(this);
        O3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430279p.clear();
        this.f430282s = null;
    }
}
