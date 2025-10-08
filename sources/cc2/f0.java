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
public final class f0 extends dc2.c {

    /* renamed from: h */
    public final String f22231h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22231h = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22231h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        b32.s1 s1VarC;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zK = k();
        p8 p8Var = this.f209953a;
        if (zK) {
            return ((zd2.v0) p8Var.c(zd2.v0.class)).K;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        l8 l8Var = p8Var.f22527g;
        return ah0.v.y((int) ((l8Var == null || (s1VarC = l8Var.c()) == null) ? 0L : s1VarC.field_liveSwitchFlag), 65536);
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        View view = bottomSheet.f125216f;
        View viewFindViewById = view.findViewById(R.id.ra4);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorDataPanelOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/moreaction/AnchorDataPanelOption", "addItem", "(Lcom/tencent/mm/plugin/finder/live/moreaction/MoreActionHelper;Lcom/tencent/mm/plugin/finder/view/FinderBottomSheet;Ljava/lang/Integer;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LoadingSwitchBtn loadingSwitchBtnG = p8Var.g(view, R.id.rba, md2.k4.f304092a.I1(p8Var.f22517b));
        if (k()) {
            Integer num2 = 1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            if (num2 != null) {
                num2.intValue();
                jSONObject.put("type", num2.intValue());
            }
            jSONObject.put("sub_element", 8);
            jSONObject.put("sub_type", 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            Integer num3 = 1;
            int i16 = loadingSwitchBtnG.f197967x ? 10 : 11;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 6);
            if (num3 != null) {
                num3.intValue();
                jSONObject2.put("type", num3.intValue());
            }
            jSONObject2.put("sub_element", 7);
            jSONObject2.put("sub_type", i16);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
        }
        kotlinx.coroutines.x0 x0VarH = h();
        if (x0VarH != null) {
            loadingSwitchBtnG.g(x0VarH, new c0(p8Var), new e0(this, view, loadingSwitchBtnG, p8Var, null));
        }
        String string = ((TextView) view.findViewById(R.id.rbp)).getText().toString();
        View viewFindViewById2 = view.findViewById(R.id.ra4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        s(string, viewFindViewById2, loadingSwitchBtnG);
    }
}
