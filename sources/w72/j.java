package w72;

import android.content.Intent;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.assist.u3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import wq4.al2;
import wq4.cu2;
import wq4.jp1;
import yc2.q1;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f389550d;

    /* renamed from: e */
    public final /* synthetic */ cu2 f389551e;

    /* renamed from: f */
    public final /* synthetic */ int f389552f;

    public j(m mVar, cu2 cu2Var, int i16) {
        this.f389550d = mVar;
        this.f389551e = cu2Var;
        this.f389552f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        View view2;
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/exp/LiveExpOneItem$renderExp1Layout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        m mVar = this.f389550d;
        s0 s0Var = mVar.f389527a.f369890i;
        if (s0Var == null || (view2 = s0Var.itemView) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpOneItem$renderExp1Layout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        intent.putExtra("KEY_PARAMS_DO_ACTION", 9);
        intent.putExtra("KEY_PARAMS_AUTO_OPEN_PRODUCT_INFO", this.f389551e.toByteArray());
        v42.g gVar = (v42.g) mVar.f389527a.b(v42.g.class);
        if (gVar != null) {
            ((v32.o) gVar).M3(view2, intent);
        }
        v42.e eVar = (v42.e) mVar.f389527a.b(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        u3 u3Var = u3.f97096a;
        q1 q1Var = q1.f434324u2;
        oh5.l[] lVarArr = new oh5.l[3];
        BaseFinderFeed baseFinderFeed = mVar.f389527a.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        String str = mVar.f389559d;
        lVarArr[1] = new oh5.l("productid", str != null ? str : "");
        lVarArr[2] = new oh5.l("com_label_type", String.valueOf(this.f389552f));
        u3Var.d(al2VarQ3, q1Var, c1.h(lVarArr));
        BaseFinderFeed baseFinderFeed2 = mVar.f389527a.f369889h;
        if (baseFinderFeed2 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedActionType", 88);
            jSONObject.put("feedActionSubType", 1);
            jSONObject.put("value", 1);
            jSONObject.put("strValue", mVar.f389559d);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            u3Var.a(al2VarQ3, baseFinderFeed2, string2);
        }
        mVar.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpOneItem$renderExp1Layout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
