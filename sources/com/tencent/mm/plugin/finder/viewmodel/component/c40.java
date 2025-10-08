package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class c40 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f125936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f125937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f125938f;

    public c40(t40 t40Var, boolean z16, boolean z17) {
        this.f125936d = t40Var;
        this.f125937e = z16;
        this.f125938f = z17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$finderPostBtnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.p5 p5Var = fk2.p5.f230556a;
        t40 t40Var = this.f125936d;
        AppCompatActivity context = t40Var.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        boolean z16 = this.f125938f;
        boolean z17 = this.f125937e;
        jSONObject.put("is_red_dot", (!z17 || z16) ? 0 : 1);
        fk2.p5.e(p5Var, al2VarJ3, "post_video", 1, jSONObject, false, 16, null);
        if (z17 && !z16) {
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLCamera");
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLCamera");
            if (kr2VarG0 != null && raVarI0 != null) {
                fk2.q2.f230565a.e("4", raVarI0, kr2VarG0, 2, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
            }
        }
        t40Var.J3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$normalOrAbNomalUi$finderPostBtnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
