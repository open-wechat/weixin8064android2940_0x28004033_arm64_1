package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import dz0.w6;
import org.json.JSONException;
import pp2.c9;
import pp2.z8;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class l2 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f117760a;

    public l2(o2 o2Var) {
        this.f117760a = o2Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ke(5, 1, "");
            z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
            o2 o2Var = this.f117760a;
            kr2 kr2VarB0 = z8VarKe.b0("FinderProfileBanner", np2.c.e(o2Var.f117788a));
            ra raVarR = c9.r(((w6) bv4.n0.c(w6.class)).ke(), "FinderProfileBanner", np2.c.e(o2Var.f117788a), false, false, 12, null);
            if (raVarR != null && kr2VarB0 != null) {
                fk2.q2.i(fk2.q2.f230565a, "3", raVarR, kr2VarB0, 1, o2Var.f117789b, 0, null, 0, 0, 480, null);
            }
            o2.a(o2Var, 0);
        }
    }
}
