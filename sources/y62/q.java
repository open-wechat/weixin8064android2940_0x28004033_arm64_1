package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.v61;

/* loaded from: classes.dex */
public final class q extends d72.b {

    /* renamed from: m */
    public final String f431508m;

    /* renamed from: n */
    public boolean f431509n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431508m = "Finder.AnchorMiniViewController";
    }

    public final void N3() throws JSONException {
        View viewF3 = F3(R.id.ra8);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431508m, "checkShowMiniViewBtn isAnchor:" + md2.k4.f304092a.B1() + ", isLiveStarted:" + this.f431509n, null);
        if (!this.f431509n) {
            if (viewF3 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/AnchorMiniViewController", "checkShowMiniViewBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/controller/AnchorMiniViewController", "checkShowMiniViewBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.f434030x1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 1);
        jSONObject.put("type", 1);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        if (viewF3 != null) {
            viewF3.setOnClickListener(new n(this));
        }
        if (viewF3 != null) {
            d72.c0 c0Var = new d72.c0(viewF3, this);
            this.f208505i = new o(c0Var);
            c0Var.c(0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) throws JSONException {
        super.onLiveStart(v61Var);
        this.f431509n = true;
        N3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws JSONException {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        N3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
    }
}
