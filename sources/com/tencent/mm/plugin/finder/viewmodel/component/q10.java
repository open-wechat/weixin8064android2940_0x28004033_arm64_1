package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.ic2;
import wq4.kr2;
import wq4.uz4;

/* loaded from: classes2.dex */
public final class q10 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f127463e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f127464f;

    public q10(t40 t40Var, boolean z16, boolean z17) {
        this.f127462d = t40Var;
        this.f127463e = z16;
        this.f127464f = z17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        uz4 uz4Var;
        uz4 uz4Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f127462d;
        ic2 ic2Var = t40Var.f127840e;
        boolean z16 = true;
        if (((ic2Var == null || (uz4Var2 = (uz4) ic2Var.getCustom(38)) == null || uz4Var2.getInteger(0) != 1) ? false : true) != false) {
            ic2 ic2Var2 = t40Var.f127840e;
            String string = (ic2Var2 == null || (uz4Var = (uz4) ic2Var2.getCustom(38)) == null) ? null : uz4Var.getString(1);
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                Activity context = t40Var.getContext();
                p10 p10Var = new p10(string, t40Var);
                t40Var.getClass();
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
                w2Var.a();
                w2Var.f(R.layout.du6);
                TextView textView = (TextView) w2Var.f125216f.findViewById(R.id.azj);
                TextView textView2 = (TextView) w2Var.f125216f.findViewById(R.id.re9);
                TextView textView3 = (TextView) w2Var.f125216f.findViewById(R.id.obc);
                kotlin.jvm.internal.o.d(textView);
                com.tencent.mm.ui.sj.a(textView);
                textView.setOnClickListener(new g20(p10Var));
                kotlin.jvm.internal.o.d(textView2);
                com.tencent.mm.ui.sj.a(textView2);
                textView2.setOnClickListener(new h20(w2Var));
                kotlin.jvm.internal.o.d(textView3);
                com.tencent.mm.ui.sj.a(textView3);
                w2Var.i();
                ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        int iK3 = t40Var.K3();
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.C(t40Var.getContext(), false, iK3);
        k2Var.V(k2Var.i(t40Var.getContext(), iK3, false));
        k2Var.Q(rg0.j1.b().j() + '_' + System.currentTimeMillis());
        fk2.p5 p5Var = fk2.p5.f230556a;
        AppCompatActivity context2 = t40Var.getActivity();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        boolean z17 = this.f127463e;
        jSONObject.put("is_red_dot", z17 ? 1 : 0);
        fk2.p5.e(p5Var, al2VarJ3, "post_video", 1, jSONObject, false, 16, null);
        if (z17) {
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLCamera");
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLCamera");
            if (kr2VarG0 != null && raVarI0 != null) {
                fk2.q2.f230565a.e("4", raVarI0, kr2VarG0, 2, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
            }
        }
        Intent intent = new Intent();
        if (this.f127464f) {
            intent.putExtra("key_create_scene", 4);
        } else {
            intent.putExtra("key_create_scene", 2);
        }
        ic2 ic2Var3 = t40Var.f127840e;
        if (ic2Var3 != null) {
            intent.putExtra("key_prepare_resp", ic2Var3.toByteArray());
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ob(t40Var.getActivity(), intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$canPostButNoAccountUi$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
