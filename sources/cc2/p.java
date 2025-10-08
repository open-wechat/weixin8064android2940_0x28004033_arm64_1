package cc2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f22499f;

    public p(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 w2Var, q qVar) {
        this.f22497d = p8Var;
        this.f22498e = w2Var;
        this.f22499f = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorCommentManagerOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        md2.k4 k4Var = md2.k4.f304092a;
        p8 p8Var = this.f22497d;
        k4Var.n1(p8Var.f22521d, p8Var.f22517b);
        this.f22498e.h();
        q qVar = this.f22499f;
        dc2.e.e(qVar, false, 1, null);
        if (qVar.k()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434005h;
            yc2.b1[] b1VarArr = yc2.b1.f433758d;
            qa.L6(qaVar, i4Var, String.valueOf(5), null, 4, null);
        } else {
            Integer num = 1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 5);
            if (num != null) {
                num.intValue();
                jSONObject.put("type", num.intValue());
            }
            jSONObject.put("sub_element", 3);
            jSONObject.put("sub_type", 4);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar2 = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar2, 37L, jSONObject.toString(), null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorCommentManagerOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
