package cc2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22256d;

    /* renamed from: e */
    public final /* synthetic */ h0 f22257e;

    public g0(com.tencent.mm.plugin.finder.view.w2 w2Var, h0 h0Var) {
        this.f22256d = w2Var;
        this.f22257e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        d7 d7Var;
        y62.e1 e1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption$addItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f22256d.h();
        e8 e8Var = this.f22257e.f209953a.f22525f;
        if (e8Var != null && (d7Var = e8Var.f22200a) != null && (e1Var = (y62.e1) ((m8) d7Var).f22446a.controller(y62.e1.class)) != null) {
            e1Var.R3();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 6);
        jSONObject.put("type", 1);
        jSONObject.put("sub_element", 7);
        jSONObject.put("sub_type", 2);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditCoverOption$addItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
