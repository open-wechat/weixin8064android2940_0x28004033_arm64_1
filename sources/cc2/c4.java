package cc2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class c4 extends dc2.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
    }

    @Override // dc2.e
    public String g() {
        return "";
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        if (((zd2.x0) p8Var.c(zd2.x0.class)).O3() && md2.k4.f304092a.B1()) {
            return !k() ? ((zd2.v0) p8Var.c(zd2.v0.class)).f444187n3 : ((zd2.v0) p8Var.c(zd2.v0.class)).f444182m3;
        }
        return false;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        if (!l()) {
            View viewFindViewById = view.findViewById(R.id.rtc);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorShowLocationOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorShowLocationOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        boolean zY = ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 134217728);
        int i16 = zY ? 11 : 10;
        if (k()) {
            Integer num2 = 1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            if (num2 != null) {
                num2.intValue();
                jSONObject.put("type", num2.intValue());
            }
            jSONObject.put("sub_element", 10);
            jSONObject.put("sub_type", i16);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            Integer num3 = 1;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 6);
            if (num3 != null) {
                num3.intValue();
                jSONObject2.put("type", num3.intValue());
            }
            jSONObject2.put("sub_element", 10);
            jSONObject2.put("sub_type", i16);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "canShowLocation:$, showLocationEnable:" + zY + ", isSecondDevice:" + m(), null);
        View viewFindViewById2 = view.findViewById(R.id.rtc);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorShowLocationOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/AnchorShowLocationOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.s7l, zY);
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new y3(p8Var), new b4(p8Var, this, view, loadingSwitchBtnG, null));
        }
        String string = ((TextView) view.findViewById(R.id.rvw)).getText().toString();
        View viewFindViewById3 = view.findViewById(R.id.rtc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        s(string, viewFindViewById3, loadingSwitchBtnG);
    }
}
