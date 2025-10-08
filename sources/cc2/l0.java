package cc2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.ji;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m0 f22397d;

    /* renamed from: e */
    public final /* synthetic */ p8 f22398e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22399f;

    public l0(m0 m0Var, p8 p8Var, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22397d = m0Var;
        this.f22398e = p8Var;
        this.f22399f = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ji jiVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorFastCommentOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f22397d;
        boolean zK = m0Var.k();
        p8 p8Var = this.f22398e;
        if (zK) {
            p8Var.j(aj0.b.f3832w4, null);
            this.f22399f.h();
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, yc2.q1.D, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.i4 i4Var = yc2.i4.f434005h;
            yc2.b1[] b1VarArr = yc2.b1.f433758d;
            qa.L6(qaVar, i4Var, String.valueOf(6), null, 4, null);
        } else {
            Integer num = 1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 5);
            if (num != null) {
                num.intValue();
                jSONObject.put("type", num.intValue());
            }
            jSONObject.put("sub_element", 4);
            jSONObject.put("sub_type", 5);
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa qaVar2 = (qa) mVarC3;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar2, 37L, jSONObject.toString(), null, 4, null);
            bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            qa.j5((qa) mVarC4, yc2.q1.D, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
            l8 l8Var = p8Var.f22527g;
            if ((l8Var != null ? l8Var.f22423c : null) == null && l8Var != null) {
                tb2.e eVar = p8Var.f22517b;
                l8Var.f22423c = eVar != null ? new ji(p8Var.f22521d, eVar) : null;
            }
            l8 l8Var2 = p8Var.f22527g;
            if (l8Var2 != null && (jiVar = l8Var2.f22423c) != null) {
                jiVar.d();
            }
        }
        dc2.e.e(m0Var, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorFastCommentOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
