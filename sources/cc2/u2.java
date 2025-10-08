package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import pp2.qa;
import wq4.a72;

/* loaded from: classes.dex */
public final class u2 extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public kotlinx.coroutines.q2 f22672h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22673i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22673i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22673i;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return k() || this.f209954b == 3;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View viewFindViewById = bottomSheet.f125216f.findViewById(R.id.tbu);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorPoiOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorPoiOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new q2(this, p8Var));
            View viewFindViewById2 = bottomSheet.f125216f.findViewById(R.id.srq);
            if (viewFindViewById2 != null) {
                int visibility = viewFindViewById.getVisibility();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(visibility));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorPoiOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/moreaction/AnchorPoiOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        kotlinx.coroutines.q2 q2Var = this.f22672h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.x0 x0VarH = h();
        this.f22672h = x0VarH != null ? kotlinx.coroutines.l.d(x0VarH, null, null, new s2(p8Var, this, bottomSheet, null), 3, null) : null;
        bottomSheet.f125225r = new t2(this);
        t(bottomSheet, (a72) ((kotlinx.coroutines.flow.g3) ((zd2.z0) p8Var.c(zd2.z0.class)).f444367n).getValue());
        u(1);
    }

    public final void t(com.tencent.mm.plugin.finder.view.w2 w2Var, a72 a72Var) {
        View view;
        if (a72Var != null) {
            TextView textView = (w2Var == null || (view = w2Var.f125216f) == null) ? null : (TextView) view.findViewById(R.id.ssu);
            if (textView == null) {
                return;
            }
            textView.setText(a72Var.getString(3));
        }
    }

    public final void u(int i16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 6);
        jSONObject.put("sub_element", 10);
        jSONObject.put("sub_type", i16);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
    }
}
