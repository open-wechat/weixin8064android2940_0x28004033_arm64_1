package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.content.Context;
import com.tencent.mm.R;
import wd1.g1;

/* loaded from: classes8.dex */
public class e0 implements o0.a {

    /* renamed from: a */
    public final /* synthetic */ h0 f77369a;

    public e0(h0 h0Var) {
        this.f77369a = h0Var;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        Context context = (Context) obj;
        h0 h0Var = this.f77369a;
        h0Var.f77379g.getClass();
        ge.n nVar = h0Var.f77374b;
        Context contextU = nVar.U();
        if (contextU == null) {
            contextU = nVar.f70463d;
        }
        g1 g1Var = contextU == null ? null : new g1(contextU);
        g1Var.setTitle("");
        g1Var.setMessage(context.getString(R.string.it));
        return g1Var;
    }
}
