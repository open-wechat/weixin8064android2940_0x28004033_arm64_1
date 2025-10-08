package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes.dex */
public final class r10 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t40 f127597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f127598b;

    public r10(t40 t40Var, boolean z16) {
        this.f127597a = t40Var;
        this.f127598b = z16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            fk2.p5 p5Var = fk2.p5.f230556a;
            AppCompatActivity context = this.f127597a.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_red_dot", this.f127598b ? 1 : 0);
            fk2.p5.e(p5Var, al2VarJ3, "post_video", 0, jSONObject, false, 16, null);
        }
    }
}
