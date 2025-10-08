package s72;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class a5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f352784d;

    public a5(c5 c5Var) {
        this.f352784d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveIndependentExpController$onBind$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("LiveConvertPoiController", "poi clicked", null);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            c5 c5Var = this.f352784d;
            v42.e eVar = (v42.e) c5Var.B3(v42.e.class);
            al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
            com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
            yc2.q1 q1Var = yc2.q1.f434327v2;
            oh5.l[] lVarArr = new oh5.l[1];
            u42.g gVar = c5Var.f369882d;
            BaseFinderFeed baseFinderFeed = gVar.f369889h;
            if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
                string = "";
            }
            lVarArr[0] = new oh5.l("liveid", string);
            u3Var.d(al2VarQ3, q1Var, ph5.c1.h(lVarArr));
            BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
            if (baseFinderFeed2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 88);
                jSONObject.put("feedActionSubType", com.tencent.mm.plugin.appbrand.jsapi.sensor.q.CTRL_INDEX);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed2, string2);
            }
            View childAt = viewGroup.getChildAt(0);
            if (childAt != null) {
                childAt.performClick();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveIndependentExpController$onBind$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
