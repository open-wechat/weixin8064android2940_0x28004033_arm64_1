package vk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import sf2.j5;
import wk2.b4;
import wq4.cu2;
import wq4.yj3;
import yc2.i4;
import yc2.p2;

/* loaded from: classes3.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f383713e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f383714f;

    public a1(l1 l1Var, b4 b4Var, int i16) {
        this.f383712d = l1Var;
        this.f383713e = b4Var;
        this.f383714f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        cu2 cu2Var;
        yj3 yj3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = this.f383712d;
        l1Var.getClass();
        Context context = l1Var.f383824h;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        i1Var.s(false);
        int i16 = this.f383714f;
        j5 j5VarM = l1Var.M(i16);
        qd2.m0 m0Var = j5VarM instanceof qd2.m0 ? (qd2.m0) j5VarM : null;
        i1Var.f198461i = new c1(l1Var, (m0Var == null || (cu2Var = m0Var.f335606v) == null || (yj3Var = (yj3) cu2Var.getCustom(70)) == null || !yj3Var.getBoolean(0)) ? false : true, m0Var);
        i1Var.f198469q = new d1(l1Var, this.f383713e, i16, m0Var);
        i1Var.q(context.getString(R.string.nmu), 17, 0);
        i1Var.u();
        JSONObject jSONObject = new JSONObject();
        p2[] p2VarArr = p2.f434243d;
        jSONObject.put("type", 35);
        jSONObject.put("productid", m0Var != null ? Long.valueOf(m0Var.f335607w) : "");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, i4.f434010o, jSONObject.toString(), null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
