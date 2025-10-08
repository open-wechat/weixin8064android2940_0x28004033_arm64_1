package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class t10 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t40 f127826a;

    public t10(t40 t40Var) {
        this.f127826a = t40Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ke(5, 1, "");
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("CreateFinderEntrance");
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("CreateFinderEntrance");
            if (raVarI0 != null && kr2VarG0 != null) {
                fk2.q2 q2Var = fk2.q2.f230565a;
                AppCompatActivity context = this.f127826a.getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
            }
        }
    }
}
