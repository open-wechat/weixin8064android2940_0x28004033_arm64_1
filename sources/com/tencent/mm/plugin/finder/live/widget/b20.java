package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import org.json.JSONException;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class b20 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ok1 f111302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k20 f111303e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b20(ok1 ok1Var, k20 k20Var) {
        super(2);
        this.f111302d = ok1Var;
        this.f111303e = k20Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String string = (String) obj2;
        k20 k20Var = this.f111303e;
        if (zBooleanValue) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            ok1 ok1Var = this.f111302d;
            yc2.p0.sd(p0Var, 22, 0, null, ok1Var != null ? yc2.q0.b(ok1Var) : null, 6, null);
            k20Var.C = -1;
            k20Var.p(ok1Var);
        } else {
            Context context = k20Var.f112262a.getContext();
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                string = k20Var.f112262a.getContext().getString(R.string.dgq);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            tw4.u7.g(context, string);
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
        if (v1Var != null) {
            v1Var.o();
        }
        return oh5.f0.f319900a;
    }
}
