package s72;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.c36;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class z4 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c5 f353520a;

    public z4(c5 c5Var) {
        this.f353520a = c5Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            c5 c5Var = this.f353520a;
            c36 c36Var = c5Var.f352858n;
            if (c36Var != null && c36Var.getBoolean(0)) {
                ViewGroup viewGroup = c5Var.f352853f;
                if ((viewGroup != null ? viewGroup.getChildCount() : 0) > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiveConvertPoiController", "on poi exposed", null);
                    v42.e eVar = (v42.e) c5Var.B3(v42.e.class);
                    al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
                    com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
                    yc2.r1 r1Var = yc2.r1.f434444o2;
                    oh5.l[] lVarArr = new oh5.l[1];
                    u42.g gVar = c5Var.f369882d;
                    BaseFinderFeed baseFinderFeed = gVar.f369889h;
                    if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
                        string = "";
                    }
                    lVarArr[0] = new oh5.l("liveid", string);
                    u3Var.c(al2VarQ3, r1Var, ph5.c1.h(lVarArr));
                    BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
                    if (baseFinderFeed2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("feedActionType", 87);
                        jSONObject.put("feedActionSubType", com.tencent.mm.plugin.appbrand.jsapi.sensor.q.CTRL_INDEX);
                        String string2 = jSONObject.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        u3Var.a(al2VarQ3, baseFinderFeed2, string2);
                    }
                }
            }
        }
    }
}
