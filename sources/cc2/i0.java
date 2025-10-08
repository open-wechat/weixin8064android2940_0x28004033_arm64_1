package cc2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p8 f22303d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22304e;

    /* renamed from: f */
    public final /* synthetic */ j0 f22305f;

    public i0(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 w2Var, j0 j0Var) {
        this.f22303d = p8Var;
        this.f22304e = w2Var;
        this.f22305f = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorEditTitleOption$addItem$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f22303d.j(aj0.b.f3827v4, null);
        this.f22304e.h();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.i4 i4Var = yc2.i4.T;
        JSONObject jSONObject = new JSONObject();
        yc2.c1[] c1VarArr = yc2.c1.f433768d;
        yc2.d1[] d1VarArr = yc2.d1.f433828d;
        jSONObject.put("type", 2);
        qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa.j5((qa) mVarC2, yc2.q1.L, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        j0 j0Var = this.f22305f;
        dc2.e.e(j0Var, false, 1, null);
        if (j0Var.k()) {
            Integer num = 1;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 6);
            if (num != null) {
                num.intValue();
                jSONObject2.put("type", num.intValue());
            }
            jSONObject2.put("sub_element", 2);
            jSONObject2.put("sub_type", 4);
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa.L6((qa) mVarC3, yc2.i4.f434030x1, jSONObject2.toString(), null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorEditTitleOption$addItem$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
