package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class x30 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t40 f128248a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f128249b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f128250c;

    public x30(t40 t40Var, boolean z16, boolean z17) {
        this.f128248a = t40Var;
        this.f128249b = z16;
        this.f128250c = z17;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            fk2.p5 p5Var = fk2.p5.f230556a;
            t40 t40Var = this.f128248a;
            AppCompatActivity context = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_red_dot", (!this.f128249b || this.f128250c) ? 0 : 1);
            fk2.p5.e(p5Var, al2VarJ3, "post_video", 0, jSONObject, false, 16, null);
            fk2.k2.M(fk2.k2.f230402a, t40Var.getContext(), 94, null, 0L, 0, 28, null);
        }
    }
}
