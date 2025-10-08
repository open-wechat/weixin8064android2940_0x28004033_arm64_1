package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t9 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final Set f431767m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f431768n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431767m = new LinkedHashSet();
        this.f431768n = new LinkedHashMap();
    }

    public static void N3(t9 t9Var, int i16, String str, String str2, String str3, int i17, Object obj) throws JSONException {
        if ((i17 & 2) != 0) {
            str = null;
        }
        if ((i17 & 4) != 0) {
            str2 = null;
        }
        if ((i17 & 8) != 0) {
            str3 = null;
        }
        t9Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (str != null) {
            jSONObject.put("msg_id", str);
        }
        if (str2 != null) {
            jSONObject.put("title_length", str2);
        }
        if (str3 != null) {
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str3);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 50L, strR, null, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        n82.b viewScope;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = pluginLayout instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) pluginLayout : null;
        if (k0Var == null || (viewScope = k0Var.getViewScope()) == null) {
            return;
        }
        this.f208505i = new m9(this, viewScope);
        kotlinx.coroutines.l.d(viewScope, null, null, new o9(this, pluginLayout, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Map map = this.f431768n;
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.live.widget.dk) ((Map.Entry) it.next()).getValue()).dismiss();
        }
        this.f431767m.clear();
        ((LinkedHashMap) map).clear();
    }
}
