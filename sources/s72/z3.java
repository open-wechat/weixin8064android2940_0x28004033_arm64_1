package s72;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class z3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c4 f353519d;

    public z3(c4 c4Var) {
        this.f353519d = c4Var;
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
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertTemplateInfoController$onBind$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_PARAMS_DO_ACTION", 12);
        c4 c4Var = this.f353519d;
        v42.g gVar = (v42.g) c4Var.B3(v42.g.class);
        if (gVar != null) {
            kotlin.jvm.internal.o.d(view);
            ((v32.o) gVar).M3(view, intent);
        }
        v42.e eVar = (v42.e) c4Var.B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        yc2.q1 q1Var = yc2.q1.A2;
        oh5.l[] lVarArr = new oh5.l[2];
        BaseFinderFeed baseFinderFeed = c4Var.f369882d.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        lVarArr[1] = new oh5.l("lottery_id", String.valueOf(c4Var.f352847n));
        u3Var.d(al2VarQ3, q1Var, ph5.c1.h(lVarArr));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertTemplateInfoController$onBind$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
