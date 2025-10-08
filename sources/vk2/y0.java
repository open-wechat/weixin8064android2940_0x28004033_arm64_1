package vk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import sf2.j5;
import wk2.b4;
import wq4.b15;
import wq4.cu2;
import yc2.u3;

/* loaded from: classes3.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f383924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f383925f;

    public y0(l1 l1Var, int i16, b4 b4Var) {
        this.f383923d = l1Var;
        this.f383924e = i16;
        this.f383925f = b4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        cu2 cu2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = this.f383923d;
        int i16 = this.f383924e;
        j5 j5VarM = l1Var.M(i16);
        qd2.m0 m0Var = j5VarM instanceof qd2.m0 ? (qd2.m0) j5VarM : null;
        l1.G(l1Var, this.f383925f, i16, (m0Var == null || (cu2Var = m0Var.f335606v) == null) ? null : (b15) cu2Var.getCustom(72));
        j5 j5VarM2 = l1Var.M(i16);
        qd2.m0 m0Var2 = j5VarM2 instanceof qd2.m0 ? (qd2.m0) j5VarM2 : null;
        if (m0Var2 != null) {
            this.f383923d.R(u3.f434618p1, m0Var2, 1, null, this.f383925f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
