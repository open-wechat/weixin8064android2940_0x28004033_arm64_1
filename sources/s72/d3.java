package s72;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.cu2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ cu2 f352884d;

    /* renamed from: e */
    public final /* synthetic */ n3 f352885e;

    /* renamed from: f */
    public final /* synthetic */ View f352886f;

    public d3(cu2 cu2Var, n3 n3Var, View view) {
        this.f352884d = cu2Var;
        this.f352885e = n3Var;
        this.f352886f = view;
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController$renderExp2Layout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_PARAMS_DO_ACTION", 10);
        intent.putExtra("KEY_PARAMS_AUTO_OPEN_PRODUCT_INFO", this.f352884d.toByteArray());
        n3 n3Var = this.f352885e;
        v42.g gVar = (v42.g) n3Var.B3(v42.g.class);
        if (gVar != null) {
            ((v32.o) gVar).M3(this.f352886f, intent);
        }
        v42.e eVar = (v42.e) n3Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        yc2.q1 q1Var = yc2.q1.f434338y2;
        oh5.l[] lVarArr = new oh5.l[3];
        BaseFinderFeed baseFinderFeed = n3Var.f369882d.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        String str = n3Var.f353161s;
        lVarArr[1] = new oh5.l("productid", str != null ? str : "");
        lVarArr[2] = new oh5.l("click_type", "1");
        u3Var.d(al2VarQ3, q1Var, ph5.c1.h(lVarArr));
        BaseFinderFeed baseFinderFeed2 = n3Var.f369882d.f369889h;
        if (baseFinderFeed2 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedActionType", 88);
            jSONObject.put("feedActionSubType", 3);
            jSONObject.put("value", 1);
            jSONObject.put("strValue", n3Var.f353161s);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed2, string2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController$renderExp2Layout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
