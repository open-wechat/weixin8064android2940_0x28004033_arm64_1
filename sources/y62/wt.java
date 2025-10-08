package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class wt extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final Map f432098m;

    /* renamed from: n, reason: collision with root package name */
    public final Set f432099n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f432100o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432098m = new LinkedHashMap();
        this.f432099n = new LinkedHashSet();
        this.f432100o = oh5.h.a(new rt(this));
    }

    public final boolean N3() {
        e72.d0 d0Var = (e72.d0) controller(e72.d0.class);
        return d0Var != null && d0Var.R3(20);
    }

    public final void O3(int i16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (!md2.k4.f304092a.o2()) {
            jSONObject.put("pos", 1);
        } else if (N3()) {
            jSONObject.put("pos", 3);
        } else {
            jSONObject.put("pos", 2);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434387u2, string, 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        n82.b viewScope;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = pluginLayout instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) pluginLayout : null;
        if (k0Var != null && (viewScope = k0Var.getViewScope()) != null) {
            this.f208505i = new qt(this, viewScope);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = (com.tencent.mm.plugin.finder.live.view.k0) pluginLayout;
        ((zd2.p6) business(zd2.p6.class)).f444002f.observe(k0Var2, new st(this));
        ((zd2.v0) business(zd2.v0.class)).T3.observe(k0Var2, tt.f431848d);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Map map = this.f432098m;
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.live.widget.dk) ((Map.Entry) it.next()).getValue()).dismiss();
        }
        this.f432099n.clear();
        ((LinkedHashMap) map).clear();
    }
}
